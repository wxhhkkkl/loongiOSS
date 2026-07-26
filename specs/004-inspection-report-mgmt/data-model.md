# Data Model: Inspection Report Management

**Created**: 2026-07-26 | **Feature**: [spec.md](./spec.md)

## Entity Overview

```text
┌──────────────────────────────────────────────────────────────────┐
│ Platform DB (platform) — 只读                                     │
│                                                                  │
│  ┌──────────────────┐                                            │
│  │ inspect_base     │  ← 本次新增反射                              │
│  │ (inspect_base_id)│                                            │
│  │  device_id ──────┼──→ ne.ne_id                                │
│  │  dept_id         │  ← 全局过滤 dept_id = 225671               │
│  │  report_code     │  ← URL 中的 reportId                       │
│  │  customer_id     │  ← URL 中的 customerId                     │
│  │  sn_num          │  ← 设备 SN 筛选                            │
│  │  mobile          │  ← PII 脱敏 (138****5678)                  │
│  │  name            │  ← PII 脱敏 (张*)                          │
│  │  inspect_date    │  ← 时间范围筛选                             │
│  │  total_score     │  ← 列表显示                                │
│  │  status          │  ← 列表显示                                │
│  └──────────────────┘                                            │
│                                                                  │
│  ┌──────────┐     ┌──────────────────┐     ┌──────────────────┐  │
│  │ ne (已有) │     │ sa_device_org     │     │ sa_organization  │  │
│  │ ne_id    │────→│ (已有)            │     │ (已有)            │  │
│  │ ne_no    │     │ device_id ────────┼──→  │ id               │  │
│  │ device_  │     │ org_id            │     │ org_name         │  │
│  │  name    │     └──────────────────┘     │ parent_id        │  │
│  │ company_ │                              └──────────────────┘  │
│  │  id      │                                   │                │
│  └──────────┘                              ┌──────────────────┐  │
│                                            │ sa_role_org (已有) │  │
│  ┌──────────┐                              │ role_id ──────────┼──→ sa_role
│  │ sa_user  │                              │ org_id            │  │
│  │ (已有)   │                              └──────────────────┘  │
│  └──────────┘                                                     │
└──────────────────────────────────────────────────────────────────┘
```

## Entity Details

### 1. inspect_base (检测报告表) — 新增反射，只读

**数据库**: `platform`（与 `ne` 同库）  
**反射方式**: SQLAlchemy Core `Table` 反射，通过 `sync_engine`  
**操作权限**: 只读 SELECT，严禁 INSERT/UPDATE/DELETE

| 列名 | 逻辑类型 | 用途 |
|------|----------|------|
| `inspect_base_id` | BIGINT PK | 报告主键 ID（列表显示） |
| `report_code` | VARCHAR | 报告编码（URL 中 reportId 参数） |
| `customer_id` | BIGINT | 客户 ID（URL 中 customerId 参数） |
| `device_id` | INTEGER | 设备 ID（→ ne.ne_id，RBAC 桥接） |
| `dept_id` | BIGINT | 部门/组织 ID（全局过滤: = 225671） |
| `sn_num` | VARCHAR | 设备序列号（SN 筛选 + 列表显示） |
| `mobile` | VARCHAR | 用户手机号（明文存储，API 返回时脱敏为 138****5678） |
| `name` | VARCHAR | 用户姓名（API 返回时脱敏为 张*） |
| `inspect_date` | DATETIME | 检测日期（时间范围筛选 + 列表显示） |
| `total_score` | INTEGER | 综合得分（列表显示） |
| `status` | INTEGER | 报告状态: 0=无效, 1=有效（列表显示） |
| `hierarchy` | VARCHAR | 组织层级路径（旧系统预留，本次不依赖） |
| `report_date` | DATETIME | 报告生成时间 |
| `inspect_type` | INTEGER | 检测类型: 1=实名, 2=昵称 |
| `report_type` | INTEGER | 报告类型: 1=常规, 2=简易, 3=大设备, 4=桌面 |
| `device_type` | INTEGER | 设备类型: 1=大设备, 2=桌面 |
| ... | | 其他旧系统字段（按需使用） |

**查询关键 JOIN**:
```sql
SELECT ins.*, ne.device_name
FROM inspect_base ins
JOIN ne ON ins.device_id = ne.ne_id
WHERE ins.dept_id = :dept_id
  AND ins.device_id IN (SELECT device_id FROM sa_device_org WHERE org_id IN :authorized_orgs)
  AND ins.sn_num LIKE :sn_filter        -- 可选 SN 筛选
  AND ins.inspect_date BETWEEN :start AND :end  -- 可选时间筛选
ORDER BY ins.inspect_date DESC
LIMIT :offset, :limit
```

### 2. ne (设备表) — 已有，用于 JOIN

| 列名 | 用途 |
|------|------|
| `ne_id` | 设备 ID（与 `inspect_base.device_id` 关联） |
| `ne_no` | 设备序列号（与 `inspect_base.sn_num` 对应） |
| `device_name` | 设备名称（列表显示） |
| `company_id` | 组织 ID（RBAC fallback） |

**操作权限**: 只读（本功能不写入 ne 表）

### 3. sa_device_org (设备-组织关联) — 已有，RBAC 桥接

| 列名 | 用途 |
|------|------|
| `device_id` | 设备 ID (= ne.ne_id) |
| `org_id` | 组织 ID (= sa_organization.id) |

**RBAC 桥接路径**: `inspect_base.device_id` → `sa_device_org.device_id` → `org_id` → 与用户 `sa_role_org` 授权的 org 列表求交集

### 4. sa_organization (组织表) — 已有，组织树数据源

| 列名 | 用途 |
|------|------|
| `id` | 组织 ID |
| `org_name` | 组织名称（树节点显示） |
| `org_code` | 组织编码 |
| `parent_id` | 父组织 ID（树结构） |

**组织树 API**: `GET /organizations/tree`（已有，直接复用）

### 5. sa_role_org (角色-组织权限) — 已有，数据范围来源

| 列名 | 用途 |
|------|------|
| `role_id` | 角色 ID |
| `org_id` | 授权组织 ID |

**数据范围**: 用户 → `sa_user_role` → `sa_role` → `sa_role_org` → org_id 列表

## 关系图

```text
┌─────────┐     ┌──────────────┐     ┌─────────┐     ┌────────────────┐
│  User   │────→│ sa_user_role │────→│ sa_role │────→│  sa_role_org   │
└─────────┘     └──────────────┘     └─────────┘     │  (role_id,     │
                                                      │   org_id)      │
                                                      └───────┬────────┘
                                                              │
                                              ┌───────────────┘
                                              ↓
┌────────────────┐     ┌─────────┐     ┌──────────────────┐
│  inspect_base  │     │   ne    │     │ sa_device_org    │
│  device_id ────┼──→  │ ne_id   │←────│ device_id        │
│  dept_id       │     │ ne_no   │     │ org_id ──────────┼──→ sa_organization.id
│  sn_num        │     │ device_ │     └──────────────────┘
│  mobile (PII)  │     │  name   │
│  name (PII)    │     └─────────┘
│  inspect_date  │
│  total_score   │
│  status        │
│  report_code   │──→ URL 构造: {base}?reportId={code}&customerId={cid}
│  customer_id   │──→ URL 构造
└────────────────┘
```

## 无需新建表

本功能为纯只读数据展示，所有数据来自已有的 `platform` 数据库。不需要创建任何新表或修改任何已有表结构。

- `inspect_base` — 反射读取（只读）
- `ne` — 已有，只读 JOIN
- `sa_device_org` — 已有，RBAC 桥接
- `sa_organization` — 已有，组织树
- `sa_role_org` — 已有，数据范围

## 状态说明

`inspect_base.status` 的取值:
- `0` — 无效报告
- `1` — 有效报告（列表默认只显示有效报告）

本次不引入新的状态流转逻辑（只读功能）。
