# Data Model: 三语智能设备管理后台

**Date**: 2026-07-18
**Feature**: [spec.md](./spec.md)

## Overview

The data model consists of two layers:
1. **Old Tables** (read-only): Existing database tables from the KJBOSS2000 platform — accessed via SQLAlchemy reflected metadata (autoload)
2. **New Tables** (sa_* prefix): New tables created for this system — full CRUD via SQLAlchemy ORM models, created by Alembic migrations

## Entity-Relationship Diagram

```text
┌──────────┐     ┌──────────┐     ┌──────────────┐
│  sa_user │────→│ sa_role  │────→│ sa_role_menu  │←────│ sa_menu     │
└────┬─────┘     └──────────┘     └──────────────┘     └─────────────┘
     │                                                          │
     │  ┌──────────────────┐                                   │
     └─→│ sa_user_org      │←──── sa_organization              │
        └──────────────────┘                                   │
                                                               │
┌──────────┐ (old)     ┌──────────────────┐ (old)             │
│ ne       │←─────────│ inspection_report │                   │
│ (device) │          │ (read-only)       │                   │
└────┬─────┘          └────────┬─────────┘                   │
     │                         │                              │
     │  ┌──────────────────────┘                              │
     │  │  ┌─────────────────────┐ (old)                     │
     └──┼─→│ inspection_item     │                           │
        │  │ (检测项目, read-only)│                           │
        │  └─────────────────────┘                           │
        │  ┌─────────────────────┐ (old)                     │
        └─→│ inspection_result   │                           │
           │ (检测结果, read-only)│                           │
           └─────────────────────┘                           │
```

## New Tables (sa_* prefix — Full CRUD)

### sa_user

System user (completely new — does NOT reuse old user tables).

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT | User ID |
| username | VARCHAR(50) | NOT NULL, UNIQUE | Login account |
| password | VARCHAR(255) | NOT NULL | BCrypt-encoded password |
| real_name | VARCHAR(50) | NOT NULL | Display name |
| lang_pref | VARCHAR(10) | DEFAULT 'zh-CN' | Preferred language (zh-CN/en/es) |
| must_change_pwd | TINYINT | DEFAULT 1 | Force password change on first login |
| login_fail_count | INT | DEFAULT 0 | Consecutive failed attempts |
| locked_until | DATETIME | NULL | Lockout expiration timestamp |
| status | TINYINT | DEFAULT 1 | 1=enabled, 0=disabled |
| created_by | BIGINT | NOT NULL | Creator user ID |
| created_at | DATETIME | NOT NULL | Creation timestamp |
| updated_at | DATETIME | NULL | Last update timestamp |

### sa_role

RBAC role definition.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT | Role ID |
| role_name | VARCHAR(50) | NOT NULL | Role display name |
| role_code | VARCHAR(50) | NOT NULL, UNIQUE | Role code (e.g., INSPECTOR, VIEWER) |
| status | TINYINT | DEFAULT 1 | 1=enabled, 0=disabled |
| created_at | DATETIME | NOT NULL | |
| updated_at | DATETIME | NULL | |

### sa_menu

System menu tree (supports infinite nesting).

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT | Menu ID |
| parent_id | BIGINT | NULL, FK→sa_menu.id | Parent menu (NULL = top-level) |
| name_zh | VARCHAR(50) | NOT NULL | Chinese name |
| name_en | VARCHAR(50) | NOT NULL | English name |
| name_es | VARCHAR(50) | NOT NULL | Spanish name |
| icon | VARCHAR(50) | NULL | Icon class |
| route_path | VARCHAR(200) | NULL | Frontend route path |
| sort_order | INT | DEFAULT 0 | Sort weight |
| status | TINYINT | DEFAULT 1 | 1=enabled, 0=disabled |
| created_at | DATETIME | NOT NULL | |
| updated_at | DATETIME | NULL | |

### sa_role_menu

Many-to-many: role → menu permissions with action granularity.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT | |
| role_id | BIGINT | NOT NULL, FK→sa_role.id | Role reference |
| menu_id | BIGINT | NOT NULL, FK→sa_menu.id | Menu reference |
| actions | VARCHAR(100) | NOT NULL | Comma-separated: view,add,edit,delete,export,import |
| created_at | DATETIME | NOT NULL | |

**UNIQUE KEY**: (role_id, menu_id)

### sa_user_role

Many-to-many: user → role assignment.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT | |
| user_id | BIGINT | NOT NULL, FK→sa_user.id | |
| role_id | BIGINT | NOT NULL, FK→sa_role.id | |
| created_at | DATETIME | NOT NULL | |

**UNIQUE KEY**: (user_id, role_id)

### sa_organization

Organization tree (company/department/site hierarchy).

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT | |
| org_name | VARCHAR(100) | NOT NULL | Organization name |
| org_code | VARCHAR(50) | NOT NULL, UNIQUE | Organization code |
| parent_id | BIGINT | NULL, FK→sa_organization.id | Parent org (NULL = root) |
| sort_order | INT | DEFAULT 0 | Sort weight |
| created_at | DATETIME | NOT NULL | |
| updated_at | DATETIME | NULL | |

### sa_user_org

Many-to-many: user → organization membership.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT | |
| user_id | BIGINT | NOT NULL, FK→sa_user.id | |
| org_id | BIGINT | NOT NULL, FK→sa_organization.id | |
| created_at | DATETIME | NOT NULL | |

**UNIQUE KEY**: (user_id, org_id)

### sa_device_change_log

Audit log for device organization changes (FR-022).

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | BIGINT | PK, AUTO_INCREMENT | |
| device_id | VARCHAR(50) | NOT NULL | Device unique identifier (from ne table) |
| from_org | VARCHAR(100) | NULL | Previous organization |
| to_org | VARCHAR(100) | NOT NULL | New organization |
| changed_by | BIGINT | NOT NULL | Operator user ID |
| changed_at | DATETIME | NOT NULL | |

### sa_seed (SQL seed data)

Pre-seeded super admin account:

```sql
INSERT INTO sa_user (username, password, real_name, lang_pref, must_change_pwd, status, created_by, created_at)
VALUES ('admin', '<BCRYPT_HASH>', 'Super Admin', 'zh-CN', 1, 1, 0, NOW());
```

## Old Tables (Read-Only — Mapped from boss2000/platform/)

### ne (Device table — old system)

Mapped as read-only MyBatis-Plus entity. Key columns:

| Column | Type | Maps To | Description |
|--------|------|---------|-------------|
| ne_id | VARCHAR | Device.id | PK, device unique identifier |
| ne_no | VARCHAR | Device.serialNo | Device serial number (SN) |
| device_name | VARCHAR | Device.name | Device display name |
| device_type_id | VARCHAR | — | FK → ne_type.netype_id |
| company_id | VARCHAR | Device.orgId | Managing organization (→ company.company_id) |
| belong_company_id | VARCHAR | — | Attribution organization (distribution chain) |
| hierarchy | VARCHAR | — | Org ancestor path (e.g., "1,5,12"), used for org-scoped queries |
| belong_hierarchy | VARCHAR | — | Attribution hierarchy path |
| device_status | INT | — | 0=initial, 1=pending, 2=activated, 3=destroyed |
| online_status | INT | — | 0=offline, 1=online |
| deviceReport | VARCHAR | — | Report version ID (→ ne_reportver.reportver_id) |
| ne_model_id | VARCHAR | Device.model | Device model ID |
| ne_simcard_no | VARCHAR | — | 2G SIM card number |
| ne_imei | VARCHAR | — | 4G IMEI |
| device_imei | VARCHAR | — | Device IMEI |
| report_source | INT | — | Report source app code |
| inspected_count | INT | — | Total inspections used |
| total_inspect_count | INT | — | Lifetime inspection count |
| create_date | DATETIME | Device.createdAt | Registration timestamp |
| del_flag | INT | — | Soft delete: 1=normal, -1=deleted |

**Organization query pattern**: New system queries devices by `hierarchy LIKE '${userOrgHierarchy}%'` for org-scoped access, same pattern as old system.

### company (Organization table — old system)

Read-only reference for device-org relationship validation:

| Column | Type | Description |
|--------|------|-------------|
| company_id | VARCHAR | PK |
| p_company_id | VARCHAR | Parent company (tree structure) |
| hierarchy | VARCHAR | Ancestor path for data scope |
| company_name | VARCHAR | Organization name |
| neCount | INT | Device count (current org only) |
| totalNeCount | INT | Device count (including sub-orgs) |
| del_status | INT | Soft delete flag |

### inspect_target (Detection items — old system, read-only)

| Column | Type | Maps To | Description |
|--------|------|---------|-------------|
| target_id | VARCHAR | InspectionItem.id | PK |
| inspect_name | VARCHAR | InspectionItem.name | Chinese name |
| inspect_name_en | VARCHAR | InspectionItem.nameEn | English name |
| parent_id | VARCHAR | — | Parent indicator (tree hierarchy) |
| inspect_level | INT | — | Level in indicator tree |
| proportion | DECIMAL | — | Weight/score proportion |
| normal_range_min | DECIMAL | — | Standard lower bound |
| normal_range_max | DECIMAL | — | Standard upper bound |
| type | INT | — | Indicator type |
| target_index | INT | — | 1=normal, 2=key indicator |
| del_flag | INT | — | Soft delete |

### ne_reportver (Report versions — old system)

| Column | Type | Description |
|--------|------|-------------|
| reportver_id | VARCHAR | PK |
| report_name | VARCHAR | Report version name |
| order_no | INT | Sort order |

### ne_type (Device types — old system)

| Column | Type | Description |
|--------|------|-------------|
| netype_id | VARCHAR | PK |
| netype_name | VARCHAR | Type name |
| netype_group | INT | 0=pulse wave, 1=medical device |

### Inspection Data (v_car VIEW — old system)

The old platform queries inspection data through the `v_car` database VIEW (definition not in repo — maintained by DBA). This VIEW joins `ne` with organization, report, and detection result data. New system reads inspection results from this VIEW and/or underlying tables, depending on VIEW availability at deployment.

**Note**: The exact underlying detection result tables (storing per-inspection scores) are queried through the `v_car` VIEW in the old system. The new system will query the same VIEW for dashboard aggregation, or fall back to direct table queries if the VIEW definition is obtained during implementation.

## i18n Translation Keys

Frontend translation files are stored as JSON under `smart-admin-web/src/i18n/`:

```text
i18n/
├── zh-CN.json    # Chinese (Simplified)
├── en.json       # English
└── es.json       # Spanish
```

Each file contains key-value pairs organized by module. Example structure:

```json
{
  "common": {
    "save": "保存 / Save / Guardar",
    "cancel": "取消 / Cancel / Cancelar",
    "confirm": "确认 / Confirm / Confirmar"
  },
  "menu": {
    "dashboard": "数据看板 / Dashboard / Panel",
    "device_mgmt": "设备管理 / Device Management / Gestión de Dispositivos"
  }
}
```

Menu names are stored in the database with trilingual columns (sa_menu.name_zh/en/es).
