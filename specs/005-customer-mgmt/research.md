# Research: Customer Management

**Created**: 2026-07-26 | **Feature**: [spec.md](./spec.md)

## 1. `customer` 表定位与结构

**Decision**: `customer` 表与 `inspect_base`、`ne` 同在 `platform` 数据库中，通过现有 `sync_engine` 进行运行时反射。表中有 `customer_id`（PK）、`mobile`、`userName`/`name`、`age`、`sex` 等 ~27 个字段。

**Rationale**: 004-inspection-report-mgmt 的研究已确认 `inspect_base.customer_id` 与 `customer.customer_id` 直接关联（Report.xml 中 `ins.customer_id = ct.customer_id`）。Java `Customer.java` 模型有 `mobile` 字段（手机号）。所有表在同一个 `platform` 数据库中，无需新引擎。

**Implementation**:
```python
# models/old/customer.py（新建）
from app.database import sync_engine
try:
    customer_table = Table("customer", MetaData(), autoload_with=sync_engine)
except NoSuchTableError:
    customer_table = None
```

## 2. 客户去重与聚合查询

**Decision**: 使用子查询从 `inspect_base` 中获取去重的 `customer_id` 列表，再 JOIN `customer` 表获取详情。对每个客户聚合 `latest_inspect_date`（MAX）和 `report_count`（COUNT）。

**Rationale**: `inspect_base` 中同一 `customer_id` 可能对应多条报告记录。客户端需要每人一行，附带聚合统计。使用 `GROUP BY customer_id` + 聚合函数是标准做法。

**Implementation**:
```sql
SELECT c.*, agg.latest_inspect_date, agg.report_count
FROM customer c
JOIN (
    SELECT customer_id,
           MAX(inspect_date) AS latest_inspect_date,
           COUNT(*) AS report_count
    FROM inspect_base
    WHERE dept_id = :dept_id
      AND device_id IN (SELECT device_id FROM sa_device_org WHERE org_id IN :authorized_orgs)
    GROUP BY customer_id
) agg ON c.customer_id = agg.customer_id
ORDER BY agg.latest_inspect_date DESC
```

## 3. RBAC 数据范围桥接

**Decision**: 复用 004 的 RBAC 桥接模式。路径：`inspect_base.device_id` → `ne` → `sa_device_org.org_id` → 与用户 `sa_role_org` 授权 org 列表求交集。在子查询中先过滤 `inspect_base`，再 JOIN `customer`。

**Rationale**: 与 004 完全相同的权限模型。客户数据的安全边界由报告所属设备决定。`org_filter.py` 中的 `get_user_authorized_orgs()` 和 `get_org_descendants()` 直接复用。

## 4. PII 脱敏

**Decision**: 复用 `app.utils.pii` 中的 `mask_phone()` 和 `mask_name()` 函数。在 `customer_service.py` 的 `_row_to_dict()` 中调用，对 `mobile` 和 `name` 字段脱敏。

**Rationale**: 004 已实现并测试的脱敏函数。规则完全一致：手机号前3后4、姓名首字保留。

## 5. 前端页面架构

**Decision**: 新建 `views/customer/CustomerList.vue`，采用与 `DeviceList.vue`/`ReportList.vue` 相同的双栏布局（OrgTreePanel + 表格 + 时间筛选 + 分页）。不需要详情页（客户数据直接在列表中展示）。

**Rationale**: OrgTreePanel 组件已验证可复用。路由已存在 `/customer/list` 或需要新增。页面结构比 ReportList 更简单（无 SN 搜索、无"查看"按钮）。

## 6. 配置与权限

**Decision**: 复用 `config.py` 中的 `DEPT_ID` 设置（已在 004 中添加）。新增菜单权限"客户管理"。复用 `check_permission` 依赖注入。

**Rationale**: DEPT_ID 是全局过滤常量，不同模块共用同一值。权限粒度按菜单项控制。

## Summary

| 未知项 | 决策 | 风险 |
|--------|------|------|
| customer 表位置 | platform 库，sync_engine 反射 | 低 — Java 代码已确认 |
| 客户去重 | GROUP BY customer_id + 聚合 | 低 — 标准 SQL |
| RBAC 桥接 | 复用 004 模式（device → org） | 低 — 已验证 |
| PII 脱敏 | 复用 mask_phone/mask_name | 低 — 已实现+测试 |
| 前端 | 新建 CustomerList.vue，复用 OrgTreePanel | 低 — 组件已验证 |
| 配置 | 复用 DEPT_ID，新增菜单权限 | 低 — 与 004 一致 |
