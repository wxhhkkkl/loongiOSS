# Data Model: Customer Management

**Created**: 2026-07-26 | **Feature**: [spec.md](./spec.md)

## Entity Overview

```text
┌──────────────────────────────────────────────────────────────────┐
│ Platform DB (platform) — 只读                                     │
│                                                                  │
│  ┌──────────────────┐     ┌──────────────────┐                   │
│  │ inspect_base     │     │ customer (新建反射) │                   │
│  │ customer_id ─────┼──→  │ customer_id (PK)   │                   │
│  │ device_id ───────┼──┐  │ mobile (PII)       │                   │
│  │ dept_id          │  │  │ name (PII)         │                   │
│  │ inspect_date     │  │  │ age                │                   │
│  └──────────────────┘  │  │ sex                │                   │
│                         │  │ ... (其他字段)      │                   │
│  ┌──────────┐          │  └──────────────────┘                   │
│  │ ne (已有) │←─────────┘                                         │
│  │ ne_id    │                                                     │
│  └────┬─────┘                                                     │
│       │                                                           │
│  ┌────┴─────────────┐     ┌──────────────────┐                   │
│  │ sa_device_org     │     │ sa_organization  │                   │
│  │ device_id ────────┼──→  │ id               │                   │
│  │ org_id            │     │ org_name         │                   │
│  └──────────────────┘     │ parent_id        │                   │
│                            └──────────────────┘                   │
│  ┌──────────────────┐                                             │
│  │ sa_role_org (已有) │                                             │
│  │ role_id → org_id  │                                             │
│  └──────────────────┘                                             │
└──────────────────────────────────────────────────────────────────┘
```

## Entity Details

### 1. customer (客户表) — 新增反射，只读

**数据库**: `platform`（与 `inspect_base`、`ne` 同库）  
**反射方式**: SQLAlchemy Core `Table` 反射，通过 `sync_engine`  
**操作权限**: 只读 SELECT，严禁 INSERT/UPDATE/DELETE

| 列名 | 逻辑类型 | 用途 |
|------|----------|------|
| `customer_id` | BIGINT PK | 客户主键（列表显示） |
| `mobile` | VARCHAR | 手机号（PII，脱敏后显示） |
| `name` | VARCHAR | 姓名（PII，脱敏后显示） |
| `age` | INTEGER | 年龄（列表显示） |
| `sex` | INTEGER | 性别（列表显示） |
| ... | | 其他旧系统字段（按需使用） |

### 2. inspect_base (检测报告表) — 已有反射，用于关联查询

| 列名 | 用途 |
|------|------|
| `customer_id` | 关联 `customer.customer_id` |
| `device_id` | 关联 `ne.ne_id`（RBAC 桥接） |
| `dept_id` | 全局过滤（= 225671） |
| `inspect_date` | 聚合 `MAX()` 和筛选 |

### 3. ne (设备表) — 已有，RBAC 桥接

### 4. sa_device_org — 已有，设备 → 组织映射

### 5. sa_role_org — 已有，用户数据范围

## 查询逻辑

```text
1. 子查询 A: inspect_base 过滤
   ├── dept_id = 225671（全局）
   ├── device_id IN (用户授权 org 下的设备)（RBAC）
   ├── org_id 筛选 + 子孙级联（可选）
   └── inspect_date BETWEEN start AND end（可选）

2. 子查询 B: GROUP BY customer_id 去重 + 聚合
   ├── MAX(inspect_date) AS latest_inspect_date
   └── COUNT(*) AS report_count

3. 主查询: JOIN customer 表获取客户详情
   ├── mask_phone(c.mobile) → mobile
   └── mask_name(c.name) → name

4. 排序 + 分页
```

## 无需新建表

本功能为纯只读数据展示，所有数据来自已有表。不需要创建任何新表。
