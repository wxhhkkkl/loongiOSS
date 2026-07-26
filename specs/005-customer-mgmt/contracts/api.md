# API Contracts: Customer Management

**Feature**: [spec.md](../spec.md) | **Base URL**: `/api/v1`

## 1. GET /customers — 客户列表（新增）

**Query Parameters**:

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| `page` | int | 否 | 页码，默认 1 |
| `page_size` | int | 否 | 每页条数，默认 20 |
| `org_id` | int | 否 | 组织筛选（选中组织 ID，自动包含子组织） |
| `start_date` | str | 否 | 开始日期 (YYYY-MM-DD)，基于 latest_inspect_date |
| `end_date` | str | 否 | 结束日期 (YYYY-MM-DD) |

**Response** (200):
```json
{
  "code": 200,
  "data": {
    "records": [
      {
        "customer_id": 13790451,
        "name": "张*",
        "mobile": "138****5678",
        "age": 30,
        "sex": 1,
        "latest_inspect_date": "2025-06-15T10:30:00",
        "report_count": 12
      }
    ],
    "total": 1500,
    "page": 1,
    "page_size": 20
  }
}
```

**字段说明**:

| 字段 | 来源 | 说明 |
|------|------|------|
| `customer_id` | `customer.customer_id` | 客户 ID |
| `name` | `customer.name` → 脱敏 | 脱敏姓名 |
| `mobile` | `customer.mobile` → 脱敏 | 脱敏手机号 |
| `age` | `customer.age` | 年龄 |
| `sex` | `customer.sex` | 性别 |
| `latest_inspect_date` | `MAX(inspect_base.inspect_date)` | 最近检测日期 |
| `report_count` | `COUNT(*)` | 报告总数 |

**过滤逻辑**:
1. 全局: `inspect_base.dept_id = DEPT_ID` (225671)
2. RBAC: `device_id IN (SELECT device_id FROM sa_device_org WHERE org_id IN <授权 orgs>)`
3. 组织树: 选中 org + 子孙 → device 过滤
4. 时间范围: `latest_inspect_date BETWEEN start_date AND end_date`

**Errors**:
- `503` — `inspect_base` 或 `customer` 表不可用

---

## 2. GET /organizations/tree — 组织树（已有，直接复用）

无需修改，与 004-inspection-report-mgmt 使用相同的 API。

**Response** (200):
```json
{
  "code": 200,
  "data": [
    {
      "id": 1,
      "org_name": "LOONGQI",
      "org_code": "LOONGQI",
      "children": [...]
    }
  ]
}
```
