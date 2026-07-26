# Research: Dashboard Statistics

**Created**: 2026-07-26 | **Feature**: [spec.md](./spec.md)

## 1. KPI 统计查询策略

**Decision**: 三个 KPI 卡片各用一个独立聚合查询，各自容错。设备数从 `sa_device_org` 统计，报告数从 `inspect_base` COUNT，客户数从 `inspect_base` COUNT(DISTINCT customer_id)。

**Rationale**: 每个 KPI 独立查询意味着一个数据源故障不影响其他卡片（FR-009）。复用已有的 RBAC 过滤链路（004/005），dept_id 全局过滤 + sa_role_org 数据范围。

**Implementation**:
```python
# 设备数：通过 sa_device_org 过滤用户授权组织
SELECT COUNT(*) FROM sa_device_org WHERE org_id IN (:authorized_orgs)

# 报告数：inspect_base 直接 COUNT
SELECT COUNT(*) FROM inspect_base
WHERE dept_id = :dept_id AND device_id IN (SELECT ...)

# 客户数：inspect_base 去重
SELECT COUNT(DISTINCT customer_id) FROM inspect_base
WHERE dept_id = :dept_id AND customer_id IS NOT NULL AND device_id IN (SELECT ...)
```

## 2. 趋势图时间聚合

**Decision**: 使用 `inspect_base.inspect_date` 进行 GROUP BY 时间粒度。根据范围自动切换粒度：≤30 天 → 按日，>30 天 → 按周，>365 天 → 按月。

**Rationale**: MySQL 的 `DATE_FORMAT()` 可以实现日/周/月聚合。客户端参数控制粒度选择。

**Implementation**:
```sql
-- 按日 (≤30天)
SELECT DATE(inspect_date) AS label, COUNT(*) AS report_count,
       COUNT(DISTINCT customer_id) AS customer_count
FROM inspect_base WHERE ... GROUP BY DATE(inspect_date)

-- 按周 (>30天)
SELECT YEARWEEK(inspect_date) AS label, COUNT(*) AS report_count, ...
FROM inspect_base WHERE ... GROUP BY YEARWEEK(inspect_date)

-- 按月 (>365天)
SELECT DATE_FORMAT(inspect_date, '%Y-%m') AS label, COUNT(*) AS report_count, ...
FROM inspect_base WHERE ... GROUP BY DATE_FORMAT(inspect_date, '%Y-%m')
```

## 3. 前端图表方案

**Decision**: 增强现有 `DashboardPage.vue`。KPI 卡片使用 Element Plus `el-statistic` 或卡片样式。趋势图使用 ECharts（通过 vue-echarts 或直接 CDN）。

**Rationale**: 如果项目已有 chart 依赖则复用；否则 Element Plus 无原生图表组件，需引入轻量方案。检查现有 dashboard 代码确定。

## 4. RBAC 过滤复用

**Decision**: 完全复用 `org_filter.py` 的 `get_user_authorized_orgs()`。所有统计查询统一走 dept_id + sa_role_org 过滤链路。

**Rationale**: 与 004/005 保持一致，无需新增过滤逻辑。

## Summary

| 未知项 | 决策 | 风险 |
|--------|------|------|
| KPI 查询 | 三个独立聚合查询，各自容错 | 低 |
| 时间粒度 | 按范围自动切换日/周/月 | 低 |
| 前端图表 | ECharts 或项目已有方案 | 低 — 需确认现有依赖 |
| RBAC | 复用 org_filter | 低 — 已验证 |
