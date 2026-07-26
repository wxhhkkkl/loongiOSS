# Research: Inspection Report Management

**Created**: 2026-07-26 | **Feature**: [spec.md](./spec.md)

## 1. `inspect_base` 数据库定位

**Decision**: `inspect_base` 是 `platform` 数据库中的一张表（与 `ne`、`customer`、`company` 同库），位于已有 `DATABASE_URL` 指向的 RDS 实例 `rm-2zes2oiph34p51sz94o`。通过现有的 `sync_engine` 进行表反射，无需新增数据库引擎。

**Rationale**: 现有 `.env` 中只有一个主库连接 `DATABASE_URL`（platform 库）和一个配置库 `CONFIG_DATABASE_URL`（kj_fastplus 库）。Java 旧系统代码中 `inspect_base` 与 `ne`、`customer` 在同一 MyBatis mapper 中 JOIN 查询，证明它们在同一数据库实例中。

**Alternatives considered**:
- ~~新建独立数据库引擎~~ — 不需要，`inspect_base` 与 `ne` 同库，现有 `sync_engine` 可直接反射
- ~~通过 `CONFIG_DATABASE_URL` 连接~~ — 该连接已用于 `kj_fastplus` 配置库，不应复用

**Implementation**:
```python
# models/old/inspect_base.py（新建）
from app.database import sync_engine
try:
    inspect_base_table = Table("inspect_base", MetaData(), autoload_with=sync_engine)
except NoSuchTableError:
    inspect_base_table = None
```

## 2. `inspect_base` 表结构

**Decision**: 通过 SQLAlchemy Core 运行时反射读取完整列结构。根据 Java 模型 `PlatInspectBase.java` 和用户确认，核心列如下（反射后按需使用）：

| 列名 | 逻辑用途 |
|------|----------|
| `inspect_base_id` | 报告主键 ID |
| `report_code` | 报告编码（URL 中的 reportId） |
| `customer_id` | 客户 ID（URL 中的 customerId） |
| `device_id` | 设备 ID（→ ne.ne_id，用于 RBAC 桥接） |
| `dept_id` | 部门/组织 ID（全局过滤 dept_id = 225671） |
| `sn_num` | 设备序列号（SN 筛选） |
| `mobile` | 用户手机号（明文存储，API 返回时脱敏） |
| `name` | 用户姓名（API 返回时脱敏） |
| `inspect_date` | 检测日期（时间范围筛选） |
| `total_score` | 综合得分 |
| `status` | 报告状态 |
| `hierarchy` | 组织层级路径 |
| ... | 其他字段（旧系统遗留，按需使用） |

**Rationale**: 反射方式与现有 `ne`、`ne_reportver` 表一致，保持代码风格统一。反射失败时返回空列表，不影响其他页面。

**Alternatives considered**:
- ~~预先定义 ORM 模型~~ — 表结构来自旧系统，字段可能变化，反射更灵活
- ~~直接用 async engine 查询~~ — 反射只需要在导入时执行一次，sync engine 足够

## 3. 报告 → 组织桥接 (RBAC 数据范围)

**Decision**: 通过以下路径将报告关联到组织：
```
inspect_base.device_id → ne (ne_id) → sa_device_org.org_id → 与用户 sa_role_org 授权 org 列表求交集
```

如果 `sa_device_org` 中无记录，fallback 使用 `ne.company_id`。

**Rationale**: 用户确认选择 "Join via device" 方案。`sa_device_org` 是设备-组织关联的权威数据源，由设备管理模块维护。`ne.company_id` 作为 fallback。

**Implementation**:
```python
# 1. 获取用户授权组织
authorized_orgs = get_user_authorized_orgs(user_id, db)

# 2. 构建子查询
device_org_subq = (
    select(sa_device_org.c.device_id)
    .where(sa_device_org.c.org_id.in_(authorized_orgs))
)

# 3. 主查询
query = (
    select(inspect_base_table, ne_table.c.device_name)
    .join(ne_table, inspect_base_table.c.device_id == ne_table.c.ne_id)
    .where(inspect_base_table.c.dept_id == settings.DEPT_ID)
    .where(inspect_base_table.c.device_id.in_(device_org_subq))
)
```

**Confirmed mapping**: `inspect_base.device_id` ↔ `ne.ne_id` ↔ `sa_device_org.device_id`

## 4. 报告展示 URL 构建

**Decision**: 使用可配置的基础 URL 模板拼接 `report_code` 和 `customer_id`：
```
{REPORT_BASE_URL}?reportId={report_code}&customerId={customer_id}&middlePage=false&realName=1
```

`REPORT_BASE_URL` 通过环境变量配置，默认值待定。`report_code` 和 `customer_id` 直接从 `inspect_base` 表读取。

**Rationale**: 用户明确提供了 URL 格式。使用环境变量配置基础 URL 便于不同环境（开发/测试/生产）切换。

**Implementation**:
```python
# config.py
REPORT_BASE_URL: str = "https://kj101.jiankangzhan.com/common.html"

# report_service.py
def build_report_url(report_code: str, customer_id: str) -> str:
    base = settings.REPORT_BASE_URL
    return f"{base}?reportId={report_code}&customerId={customer_id}&middlePage=false&realName=1"
```

## 5. PII 数据脱敏

**Decision**: 在服务层实现脱敏函数，所有 API 响应在序列化前对 `mobile` 和 `name` 字段进行掩码处理：

- 手机号: 保留前3后4位，中间替换为 `****`（如 "138****5678"）
- 姓名: 保留首字符，其余替换为 `*`（如 "张*"、"L*********"）

脱敏在服务层（`report_service.py`）完成，前端永远不会收到原始值。

**Rationale**: 用户要求 "接口返回的时候加密（脱敏处理）"。服务层脱敏是最后一道防线，即使后续代码变更也不会泄漏原始数据。

**Alternatives considered**:
- ~~前端脱敏~~ — 不安全，原始数据通过网络传输可能被截获
- ~~数据库视图脱敏~~ — `inspect_base` 是只读的旧表，不能创建视图

**Implementation**:
```python
def mask_phone(phone: str | None) -> str | None:
    if not phone:
        return phone
    if len(phone) >= 7:
        return phone[:3] + "****" + phone[-4:]
    return phone[0] + "****"

def mask_name(name: str | None) -> str | None:
    if not name:
        return name
    return name[0] + "*" * (len(name) - 1)
```

## 6. 前端页面架构

**Decision**: 重写现有占位的 `views/report/ReportList.vue`，采用与 `DeviceList.vue` 完全一致的双栏布局：
- 左侧 240px `el-aside`：复用 `OrgTreePanel` 组件
- 右侧 `el-main`：筛选工具栏 + 表格 + 分页

报告详情页 `ReportDetail.vue` 不需要改动（当前跳转到外部 URL，不是内部详情页）。

**Rationale**: `DeviceList.vue` 的布局模式已验证成熟。`OrgTreePanel` 组件已支持 `node-click` 事件，可直接复用。前端路由 `/report/list` 已存在，只需替换组件实现。

**Implementation**:
- 新建 `api/reports.ts`（API 函数 + 类型定义，遵循 `api/devices.ts` 模式）
- 重写 `views/report/ReportList.vue`（双栏布局 + 筛选 + 表格 + 分页）
- 新增 i18n keys（`report.sn`, `report.mobile`, `report.view`, `report.status` 等）
- `views/report/ReportDetail.vue` 保持不变（用户直接跳转到外部 URL，不走此路由）

## 7. 配置项管理

**Decision**: 在 `config.py` Settings 类中新增：
- `DEPT_ID: str = "225671"` — 全局部门过滤
- `REPORT_BASE_URL: str = "https://kj101.jiankangzhan.com/common.html"` — 报告展示基础 URL

`DEPT_ID` 与现有 `COMPANY_ID` 模式一致（全局常量过滤）。
`REPORT_BASE_URL` 遵循 12-factor app 配置原则。

**Rationale**: 与现有 `COMPANY_ID` 配置模式一致，环境变量可覆盖默认值。

## Summary

| 未知项 | 决策 | 风险 |
|--------|------|------|
| inspect_base 数据库位置 | platform 库中的表，sync_engine 反射 | 低 — Java 代码已证实同库 |
| 报告→组织桥接 | device_id → ne → sa_device_org | 低 — 桥接链路已确认 |
| 报告 URL 构建 | 环境变量基础 URL + report_code + customer_id | 低 — 用户明确指定格式 |
| PII 脱敏 | 服务层掩码函数 | 低 — 标准字符串处理 |
| 前端架构 | 复用 OrgTreePanel + DeviceList 布局模式 | 低 — 已有成熟组件 |
| 配置项 | DEPT_ID + REPORT_BASE_URL 环境变量 | 低 — 与现有模式一致 |
