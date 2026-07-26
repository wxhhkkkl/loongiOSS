# Data Model: Device Management with Organization Tree

**Created**: 2026-07-20 | **Feature**: [spec.md](./spec.md)

## Entity Overview

```text
┌──────────────────────────────────────────────────────────────────┐
│ Platform DB (platform)                                           │
│                                                                  │
│  ┌──────────┐     ┌──────────────────┐     ┌──────────────────┐ │
│  │ sa_role  │────→│ sa_role_org      │     │ sa_organization  │ │
│  │          │     │ (role_id, org_id)│     │ (id, parent_id)  │ │
│  │ sa_user  │     └──────────────────┘     └──────────────────┘ │
│  │          │                                                     │
│  │ sa_menu  │     ┌──────────────────┐   ┌──────────────────┐   │
│  └──────────┘     │ sa_device_change │   │ sa_device_config │   │
│                    │ _log             │   │ (device_id,      │   │
│  ┌──────────┐     │ (device_id,      │   │  report_language)│   │
│  │ ne (OLD) │     │  from_org→to_org)│   └──────────────────┘   │
│  │ *device  │     └──────────────────┘                           │
│  │  _name   │                                                     │
│  │ *company │                                                     │
│  │  _id     │                                                     │
│  └──────────┘                                                     │
└──────────────────────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────────────────────┐
│ Config DB (fast_plus) — 只读                                     │
│                                                                  │
│  ┌──────────────┐   ┌──────────────┐   ┌──────────────┐         │
│  │ tb_device_qr │   │tb_device_    │   │tb_upload_info│         │
│  │ device_id ───┼───│upload        │   │u_id ─────────┼──┐      │
│  │ qr_dept_id   │   │device_id ────┼───│              │  │      │
│  │ qr_url       │   │u_id          │   └──────────────┘  │      │
│  └──────────────┘   └──────────────┘                      │      │
│                       (device_id→ne)  (u_id→tb_device_upload)    │
└──────────────────────────────────────────────────────────────────┘
```

## Entity Details

### 1. ne (旧设备表) — 已有，读 + 部分写

| 字段 | 类型 | 约束 | 说明 |
|------|------|------|------|
| `ne_id` | VARCHAR(50) | PK | 设备唯一标识 |
| `ne_no` | VARCHAR | | 设备序列号 |
| `device_name` | VARCHAR | | 设备名称（可编辑） |
| `company_id` | VARCHAR | | 所属组织 ID（可编辑） |
| `hierarchy` | VARCHAR | | 组织层级路径 |
| `ne_model_id` | VARCHAR | | 设备型号 |
| `device_status` | INT | | 设备状态 |
| `online_status` | INT | | 在线状态 |
| ... | | | 其他字段（旧系统遗留） |

**操作权限**:
- 读取: 全部字段（受数据范围过滤）
- 写入: `device_name`, `company_id`（通过 Core `update()`）
- 禁止: 删除、新增

### 2. sa_device_config (设备配置表) — 新建

| 字段 | 类型 | 约束 | 说明 |
|------|------|------|------|
| `id` | BIGINT | PK AUTO | 自增主键 |
| `device_id` | VARCHAR(50) | UNIQUE | 设备 ID (= ne.ne_id) |
| `report_language` | VARCHAR(10) | DEFAULT 'zh-CN' | 报告语言: zh-CN / en / es |
| `created_at` | DATETIME | DEFAULT NOW() | 创建时间 |
| `updated_at` | DATETIME | NULL | 更新时间 |

**DDL**:
```sql
CREATE TABLE IF NOT EXISTS sa_device_config (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    device_id       VARCHAR(50) NOT NULL UNIQUE COMMENT '设备ID (ne.ne_id)',
    report_language VARCHAR(10) DEFAULT 'zh-CN' COMMENT '报告语言: zh-CN/en/es',
    created_at      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at      DATETIME NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备配置';
```

### 3. sa_organization (组织表) — 已有

| 字段 | 类型 | 说明 |
|------|------|------|
| `id` | BIGINT PK | 自增主键 |
| `org_name` | VARCHAR(100) | 组织名称 |
| `org_code` | VARCHAR(50) UNIQUE | 组织编码 |
| `parent_id` | BIGINT NULL | 父组织（自引用） |

**设备过滤映射**: `sa_organization` 通过 `org_code` 或关联表 → 旧 `company` 表 → `ne.company_id`

### 4. sa_role_org (角色-组织权限) — 已有

| 字段 | 类型 | 说明 |
|------|------|------|
| `role_id` | BIGINT FK | 角色 ID |
| `org_id` | BIGINT FK | 组织 ID |

用于确定用户数据范围：用户角色 → sa_role_org → 授权 org_id 列表

### 5. sa_device_change_log (设备变更日志) — 已有

| 字段 | 类型 | 说明 |
|------|------|------|
| `id` | BIGINT PK | 自增 |
| `device_id` | VARCHAR(50) | 设备 ID (ne.ne_id) |
| `from_org` | VARCHAR(100) NULL | 原组织 |
| `to_org` | VARCHAR(100) | 新组织 |
| `changed_by` | BIGINT | 操作人 ID |
| `changed_at` | DATETIME | 变更时间 |

### 6. tb_device_qr (配置库·二维码) — 新增反射

| 字段 | 类型 | 说明 |
|------|------|------|
| `device_id` | VARCHAR | 设备 ID (= ne.ne_id) |
| `qr_dept_id` | VARCHAR | 组织 ID (= ne.company_id) |
| `qr_url` | VARCHAR | 二维码图片 URL |

**查询方式**: `WHERE device_id = :ne_id AND qr_dept_id = :company_id`

### 7. tb_device_upload (配置库·设备上传) — 新增反射

| 字段 | 类型 | 说明 |
|------|------|------|
| `device_id` | VARCHAR | 设备 ID (= ne.ne_id) |
| `u_id` | VARCHAR | 关联键，用于 JOIN tb_upload_info |
| ... | | 其他字段运行时反射确定 |

**查询方式**: `WHERE device_id = :ne_id`

### 8. tb_upload_info (配置库·上传信息) — 新增反射

| 字段 | 类型 | 说明 |
|------|------|------|
| `u_id` | VARCHAR | 关联键，与 tb_device_upload.u_id 对应 |
| ... | | 其他字段运行时反射确定 |

**查询方式**: `JOIN tb_device_upload ON tb_upload_info.u_id = tb_device_upload.u_id WHERE tb_device_upload.device_id = :ne_id`

## 关系图

```text
User ──sa_user_role──→ Role ──sa_role_org──→ Organization
  │                                                │
  │                                          company 表 (PK=company_id)
  │                                                │
  │                                                ↓
  └──────────── 数据范围过滤 ────────────→ ne.company_id ←── tb_device_qr.qr_dept_id

ne.ne_id ────→ sa_device_config.device_id (1:1, 报告语言)
ne.ne_id ────→ tb_device_upload.device_id ──(u_id)──→ tb_upload_info
```

## 状态流转

设备在系统中无显式状态流转（设备本身无"草稿/审核/发布"等生命周期）。唯一的状态变更是组织归属：

```
Device under Org A
    │
    │ admin edits company_id
    │ → UPDATE ne SET company_id = 'new_org'
    │ → INSERT sa_device_change_log (from_org='A', to_org='new_org')
    │
    ↓
Device under Org B
```

报告语言配置的生命周期：

```
Device created (in ne table)
    │
    │ admin opens edit dialog, selects report language
    │ → INSERT INTO sa_device_config (device_id, report_language)  [首次]
    │    or UPDATE sa_device_config SET report_language = 'en'      [修改]
    │
    ↓
sa_device_config.report_language = 'en'
```
