# API Contracts: Device Management

**Feature**: [spec.md](../spec.md) | **Base URL**: `/api/v1`

## 1. GET /devices — 设备列表（增强）

**Query Parameters**:

| 参数 | 类型 | 必填 | 说明 |
|------|------|------|------|
| `page` | int | 否 | 页码，默认 1 |
| `page_size` | int | 否 | 每页条数，默认 10 |
| `keyword` | str | 否 | 搜索关键词（匹配 ne_no / device_name / ne_id） |
| `org_id` | str | 否 | 组织筛选（选中组织 ID，自动包含子组织） |

不同于旧版 `org_id`（单一 org 筛选），新版 `org_id` 传入的是树节点 ID，后端自动计算该节点及其所有子孙节点的 org_id 列表，映射为 `company_id` 集合进行过滤。同时叠加当前用户数据范围。

**Response** (200):
```json
{
  "code": 200,
  "data": {
    "records": [
      {
        "ne_id": "12345",
        "ne_no": "SN-001",
        "device_name": "检测仪-A",
        "company_id": "225671",
        "hierarchy": "总公司/华东区",
        "device_status": 1,
        "online_status": 1,
        "create_date": "2025-01-01T00:00:00"
      }
    ],
    "total": 9776,
    "page": 1,
    "page_size": 10
  }
}
```

**Errors**:
- `503` — 旧 ne 表不可用

---

## 2. PUT /devices/{device_id} — 编辑设备（增强）

**Request Body**:
```json
{
  "device_name": "新设备名称",
  "company_id": "225671",
  "report_language": "en"
}
```

| 字段 | 类型 | 必填 | 说明 |
|------|------|------|------|
| `device_name` | str | 否 | 新设备名称 |
| `company_id` | str | 否 | 新组织 ID（变更时记录日志） |
| `report_language` | str | 否 | 报告语言: zh-CN / en / es（写入 sa_device_config） |

**Response** (200):
```json
{
  "code": 200,
  "message": "ok"
}
```

**Errors**:
- `404` — 设备不存在
- `503` — ne 表不可用

---

## 3. GET /devices/{device_id}/change-logs — 变更日志（不变）

**Response** (200):
```json
{
  "code": 200,
  "data": [
    {
      "id": 1,
      "device_id": "12345",
      "from_org": "old_org_id",
      "to_org": "new_org_id",
      "changed_by": 1,
      "changed_at": "2026-07-20T10:00:00"
    }
  ]
}
```

---

## 4. GET /devices/{device_id}/config — 设备配置信息（新增）

从 `fast_plus` 配置库查询设备的二维码 URL 和硬件配置信息。

**Response** (200):
```json
{
  "code": 200,
  "data": {
    "ne_id": "12345",
    "qr_url": "https://example.com/qr/12345.png",
    "upload_info": {
      "key1": "value1"
    },
    "device_upload": {
      "key2": "value2"
    }
  }
}
```

**Response** (200 — 无配置数据):
```json
{
  "code": 200,
  "data": {
    "ne_id": "12345",
    "qr_url": null,
    "upload_info": null,
    "device_upload": null
  }
}
```

**Errors**:
- `404` — 设备不存在
- `503` — 配置数据库连接失败

---

## 5. GET /organizations/tree — 组织树（已有，直接复用）

返回用户数据范围内的组织树结构。用于设备页面左侧面板。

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
