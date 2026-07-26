# Data Model: Dashboard Statistics

**Created**: 2026-07-26 | **Feature**: [spec.md](./spec.md)

所有数据均为**实时计算**，不创建新表。

## 数据来源

| 统计项 | 数据源 | 聚合方式 | RBAC 桥接 |
|--------|--------|----------|-----------|
| 设备数 | `sa_device_org` | `COUNT(*)` | org_id IN (授权 orgs) |
| 报告数 | `inspect_base` | `COUNT(*)` | dept_id=225671 + device_id IN (sa_device_org) |
| 客户数 | `inspect_base` | `COUNT(DISTINCT customer_id)` | dept_id=225671 + device_id IN (sa_device_org) |
| 趋势-报告 | `inspect_base` | `COUNT(*) GROUP BY time_grain` | 同上 |
| 趋势-客户 | `inspect_base` | `COUNT(DISTINCT customer_id) GROUP BY time_grain` | 同上 |

## API 响应模型

```text
GET /dashboard
{
  "stats": {
    "device_count": 150,
    "report_count": 12500,
    "customer_count": 3200
  },
  "trend": {
    "granularity": "daily",       // daily | weekly | monthly
    "points": [
      { "label": "2025-06-01", "report_count": 42, "customer_count": 15 },
      ...
    ]
  }
}
```

## 无新建表

本功能为纯聚合查询，不创建任何新表，不修改任何已有表。
