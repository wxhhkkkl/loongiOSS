# API Contracts: Inspection Report Management

**Feature**: [spec.md](../spec.md) | **Base URL**: `/api/v1`

## 1. GET /reports — 检测报告列表（重写）

替换当前占位的 `/reports` 端点，增加完整的筛选和 RBAC 过滤逻辑。

**Query Parameters**:

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| `page` | int | 否 | 页码，默认 1 |
| `page_size` | int | 否 | 每页条数，默认 20 |
| `org_id` | int | 否 | 组织筛选（选中组织 ID，自动包含子组织） |
| `start_date` | str | 否 | 开始日期 (YYYY-MM-DD) |
| `end_date` | str | 否 | 结束日期 (YYYY-MM-DD) |
| `sn` | str | 否 | 设备 SN 模糊搜索 |

**Response** (200):
```json
{
  "code": 200,
  "data": {
    "records": [
      {
        "report_id": 123456,
        "report_code": "KJ104NS0046271323111309530308550",
        "customer_id": 13790451,
        "device_sn": "SN-001",
        "device_name": "检测仪-A",
        "inspect_date": "2025-06-15T10:30:00",
        "total_score": 95,
        "status": 1,
        "status_text": "有效",
        "mobile": "138****5678",
        "name": "张*",
        "report_url": "https://kj101.jiankangzhan.com/common.html?reportId=KJ104NS0046271323111309530308550&customerId=13790451&middlePage=false&realName=1"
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
| `report_id` | `inspect_base.inspect_base_id` | 报告 ID |
| `report_code` | `inspect_base.report_code` | 报告编码 |
| `customer_id` | `inspect_base.customer_id` | 客户 ID |
| `device_sn` | `inspect_base.sn_num` | 设备序列号 |
| `device_name` | `ne.device_name` (JOIN) | 设备名称 |
| `inspect_date` | `inspect_base.inspect_date` | 检测日期 |
| `total_score` | `inspect_base.total_score` | 综合得分 |
| `status` | `inspect_base.status` | 报告状态码 |
| `status_text` | 映射: 0→"无效", 1→"有效" | 状态文本 |
| `mobile` | `inspect_base.mobile` → 脱敏 | 脱敏手机号 |
| `name` | `inspect_base.name` → 脱敏 | 脱敏姓名 |
| `report_url` | 构造: `{base}?reportId={code}&customerId={cid}&middlePage=false&realName=1` | 查看链接 |

**过滤逻辑**:
1. 全局过滤: `dept_id = DEPT_ID` (225671)
2. RBAC 过滤: `device_id IN (SELECT device_id FROM sa_device_org WHERE org_id IN <用户授权org列表>)`
3. 组织树过滤: 选中 org + 所有子孙 org → 映射为 device_id 列表
4. 时间范围: `inspect_date BETWEEN start_date AND end_date`
5. SN 筛选: `sn_num LIKE '%{sn}%'`
6. 所有过滤器 AND 组合

**Errors**:
- `503` — `inspect_base` 表不可用或数据库连接失败

---

## 2. GET /reports/{report_id} — 报告详情

保留现有端点，改为从 `inspect_base` 查询。

**Path Parameters**:

| 参数 | 类型 | 说明 |
|------|------|------|
| `report_id` | int | 报告 ID (inspect_base_id) |

**Response** (200):
```json
{
  "code": 200,
  "data": {
    "report": {
      "report_id": 123456,
      "report_code": "KJ104NS0046271323111309530308550",
      "customer_id": 13790451,
      "device_sn": "SN-001",
      "device_name": "检测仪-A",
      "inspect_date": "2025-06-15T10:30:00",
      "total_score": 95,
      "status": 1,
      "status_text": "有效",
      "mobile": "138****5678",
      "name": "张*",
      "report_url": "https://kj101.jiankangzhan.com/common.html?reportId=..."
    }
  }
}
```

**Errors**:
- `404` — 报告不存在或用户无权访问（不在授权组织范围）
- `503` — `inspect_base` 表不可用

---

## 3. GET /organizations/tree — 组织树（已有，直接复用）

无需修改。`OrgTreePanel` 组件和 API 端点已在设备管理模块实现。

**Response** (200):
```json
{
  "code": 200,
  "data": [
    {
      "id": 1,
      "org_name": "LOONGQI",
      "org_code": "LOONGQI",
      "children": [
        {
          "id": 2,
          "org_name": "华东区",
          "org_code": "EAST",
          "children": []
        }
      ]
    }
  ]
}
```
