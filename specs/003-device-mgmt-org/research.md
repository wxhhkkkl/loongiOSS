# Research: Device Management with Organization Tree & Data Scope

**Created**: 2026-07-20 | **Feature**: [spec.md](./spec.md)

## 1. 多数据库引擎配置

**Decision**: 在 `database.py` 中新增 `config_engine`（异步）和 `config_sync_engine`（同步用于反射），均指向 `CONFIG_DATABASE_URL`。采用与现有主库完全相同的模式。

**Rationale**: 现有代码已证明双引擎模式（async 用于请求、sync 用于反射）运作良好。配置库 `fast_plus` 与主库 `platform` 在不同 RDS 实例上，必须使用独立连接。

**Alternatives considered**:
- ~~动态切换 schema~~ — 不同 RDS 实例，不可行
- ~~单引擎 + 跨库查询~~ — MySQL 跨实例查询需要 FEDERATED 引擎，配置复杂且性能差
- ~~ORM 映射配置库表~~ — 表结构未知，运行时反射更灵活

**Implementation**:
```python
# database.py 新增
if settings.CONFIG_DATABASE_URL:
    config_engine = create_async_engine(settings.CONFIG_DATABASE_URL, echo=False)
    config_sync_engine = create_engine(
        settings.CONFIG_DATABASE_URL.replace("+aiomysql", "+pymysql"), echo=False
    )
else:
    config_engine = None
    config_sync_engine = None
```

## 2. 配置库表反射策略

**Decision**: 在 `models/config_db/` 下为每张表创建反射模块，导入时自动从 `config_sync_engine` 反射。若引擎为 None 或表不存在，模块变量设为 None 并记录 warning。与 `models/old/ne.py` 模式完全一致。

**Rationale**: 保持代码风格一致性；反射失败时优雅降级不影响主功能；不需要预先知道完整列结构。

**Alternatives considered**:
- ~~预先定义 ORM 模型~~ — 表结构来自旧系统且可能变化，反射更稳妥
- ~~动态查询时反射~~ — 每次请求都反射性能差

**Implementation**:
```python
# models/config_db/tb_device_qr.py
from ..database import config_sync_engine
try:
    tb_device_qr = Table("tb_device_qr", MetaData(), autoload_with=config_sync_engine)
except NoSuchTableError:
    tb_device_qr = None
```

**Confirmed table relationships**:
- `tb_device_qr`: 通过 `device_id` (= ne.ne_id) + `qr_dept_id` (= ne.company_id) 关联设备
- `tb_device_upload`: 通过 `device_id` 直接关联 ne 表
- `tb_upload_info`: 通过 `u_id` 与 `tb_device_upload` 关联，需 JOIN 查询获取完整配置数据

## 3. 数据权限与组织树过滤

**Decision**: 重写 `org_filter.py`，基于 `sa_role_org` 和 `sa_user_role` 查询用户授权组织 ID 列表，替代当前简化的 `user_id=1` 判断。

对于设备查询：
1. 获取用户角色 → 查询 `sa_role_org` 得到授权 org_id 列表
2. 获取组织树中选中节点及其所有子孙节点 org_id
3. 取两者交集（授权范围 ∩ 选中范围）
4. 将交集 org_id 映射为 `company_id` 过滤条件

**Rationale**: 当前 `org_filter.py` 只判断 `user_id==1` 就跳过过滤，其他用户仅通过 hierarchy LIKE 过滤，未真正利用 `sa_role_org` 表。需要实现真正的 RBAC 数据范围。

**Alternatives considered**:
- ~~继续用 hierarchy LIKE~~ — 不可靠，organization 变更时 hierarchy 会断裂
- ~~新建 sa_user_org 过滤~~ — sa_user_org 是用户-组织关联，但数据权限应由角色决定

**Confirmed mapping**: `company_id` 在旧 `ne` 表中是组织标识。`sa_role_org.org_id` 对应 `sa_organization.id`。映射链路：`sa_organization.id` → 旧 `company` 表（PK = `company_id`）→ `ne.company_id`。由于旧 company 表主键即为 company_id，且 ne.company_id 直接引用该值，过滤时可直接将授权 org_id 列表映射为 company_id 列表进行 WHERE IN 过滤。

## 4. 报告语言存储

**Decision**: 新建 `sa_device_config` 表，`report_language` 字段直接存储语言代码（zh-CN / en / es）。不依赖旧 `ne_reportver` 表。

**Rationale**: 用户明确要求用新 `sa_` 开头的表，不依赖旧表。直接存储语言代码比通过 `reportver_id` 间接引用更简洁，且避免了旧表数据可能变化的耦合风险。

**Implementation**:
- DDL: `CREATE TABLE sa_device_config (id BIGINT PK, device_id VARCHAR(50) UNIQUE, report_language VARCHAR(10) DEFAULT 'zh-CN', created_at, updated_at)`
- ORM 模型: `SADeviceConfig` 使用 Mapped 语法
- 编辑设备时 upsert: `INSERT ... ON DUPLICATE KEY UPDATE` 或先查后插/改

## 5. 前端组织树面板

**Decision**: 提取角色管理中已有的组织树逻辑（`check-strictly` + `@check` 单向级联）为独立组件 `OrgTreePanel.vue`。设备管理页面和角色管理弹窗共用该组件。

**Rationale**: 两者需求完全一致——单向级联（选父自动选子，选子不自动选父）。提取为组件避免重复代码。

**API 设计**:
- Props: `orgTree` (树数据), `checkedKeys` (初始选中), `disabled` (是否禁用)
- Emits: `update:checkedKeys`, `node-click`
- 内部维护 `check-strictly` + 级联逻辑

## 6. 设备编辑写入 ne 表

**Decision**: 扩展 `update_device` service 函数，通过 `AsyncSession` 执行 raw SQL `UPDATE ne SET ... WHERE ne_id = :id` 来修改设备名称和 `company_id`。因为 `ne` 表是 Core `Table` 对象（非 ORM），使用 `update()` 语句执行。报告语言写入 `sa_device_config` 表（ORM upsert）。

**Rationale**: 旧 `ne` 表是反射的 Core Table，不能通过 ORM `session.merge()` 更新。`Table.update().where().values()` 是最直接的方式。同时保留现有 `sa_device_change_log` 日志记录逻辑。

**Security**: SQLAlchemy Core 的 `update().values()` 使用参数绑定，不存在 SQL 注入风险。

## 7. COMPANY_ID 环境变量

**Decision**: 在 `config.py` Settings 类中新增 `COMPANY_ID: str = "225671"`。在 `device_service.list_devices()` 中，始终追加 `WHERE ne.company_id = settings.COMPANY_ID` 条件（admin 也不跳过此过滤）。

**Rationale**: 用户明确要求全局过滤，不是可选功能。admin 也受此限制。

## Summary

| 未知项 | 决策 | 风险 |
|--------|------|------|
| 多数据库连接 | 独立 async + sync engine 对 | 低 — 与现有模式一致 |
| 配置库表反射 | 导入时反射，None fallback；tb_device_upload 通过 device_id 关联 ne；tb_upload_info 通过 u_id JOIN tb_device_upload | 低 — 关联键已确认 |
| 数据权限过滤 | sa_role_org 查 org_id → 旧 company 表（PK=company_id）→ 映射 ne.company_id | 低 — 映射链路已确认 |
| 报告语言存储 | 新建 sa_device_config 表，直接存语言代码 | 低 — 独立的 sa_ 表，与旧表解耦 |
| 前端组织树 | 提取共用 OrgTreePanel 组件 | 低 — 逻辑已验证 |
| ne 表写入 | SQLAlchemy Core update() | 低 — 标准操作 |
| COMPANY_ID | .env 配置，全局过滤 | 低 — 简单常量过滤 |
