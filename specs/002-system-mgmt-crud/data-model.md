# Data Model: System Management Module Enhancement

**Date**: 2026-07-19
**Feature**: [spec.md](./spec.md)

## Overview

This feature uses the existing `sa_*` data model from the platform. No schema changes are required. The data model below documents the entities and relationships relevant to this feature, derived from the existing [001-smart-device-admin data model](../001-smart-device-admin/data-model.md).

## Entities (sa_* tables — already exist)

### sa_user

| Column | Type | Constraints | Feature Relevance |
|--------|------|-------------|-------------------|
| id | BIGINT | PK, AUTO_INCREMENT | Target for delete; self-deletion check |
| username | VARCHAR(50) | NOT NULL, UNIQUE | FR-002 duplicate check |
| password | VARCHAR(255) | NOT NULL | FR-003 bcrypt hash; FR-004 admin password update |
| real_name | VARCHAR(50) | NOT NULL | FR-004 updatable |
| lang_pref | VARCHAR(10) | DEFAULT 'zh-CN' | FR-004 updatable |
| must_change_pwd | TINYINT | DEFAULT 1 | Not forced on admin reset |
| login_fail_count | INT | DEFAULT 0 | FR-010 unlock |
| locked_until | DATETIME | NULL | FR-010 unlock |
| status | TINYINT | DEFAULT 1 | FR-004 updatable (enable/disable) |
| created_by | BIGINT | NOT NULL | **FR-007 guard**: prevent delete if this user created others |
| created_at | DATETIME | NOT NULL | |
| updated_at | DATETIME | NULL | |

### sa_role

| Column | Type | Constraints | Feature Relevance |
|--------|------|-------------|-------------------|
| id | BIGINT | PK | FR-014 delete target |
| role_name | VARCHAR(50) | NOT NULL | FR-013 updatable |
| role_code | VARCHAR(50) | NOT NULL, UNIQUE | FR-012 unique check |
| status | TINYINT | DEFAULT 1 | **Unused** — per Q3 clarification, roles cannot be disabled |
| created_at | DATETIME | NOT NULL | |
| updated_at | DATETIME | NULL | |

### sa_menu

| Column | Type | Constraints | Feature Relevance |
|--------|------|-------------|-------------------|
| id | BIGINT | PK | FR-024 read-only tree |
| parent_id | BIGINT | NULL, FK→sa_menu.id | FR-026 tree hierarchy |
| name_zh/en/es | VARCHAR(50) | NOT NULL | FR-026 trilingual names |
| icon | VARCHAR(50) | NULL | FR-026 |
| route_path | VARCHAR(200) | NULL | FR-026 |
| sort_order | INT | DEFAULT 0 | FR-026 ordering |
| status | TINYINT | DEFAULT 1 | FR-028 disabled menus excluded from user view |

### sa_organization

| Column | Type | Constraints | Feature Relevance |
|--------|------|-------------|-------------------|
| id | BIGINT | PK | FR-020 delete target |
| org_name | VARCHAR(100) | NOT NULL | FR-019 updatable |
| org_code | VARCHAR(50) | NOT NULL, UNIQUE | FR-018 unique check; FR-017 root = "LOONGQI" |
| parent_id | BIGINT | NULL, FK→sa_organization.id | FR-021 child check; FR-022 root check (parent_id IS NULL + code="LOONGQI") |
| sort_order | INT | DEFAULT 0 | FR-019 updatable |
| created_at | DATETIME | NOT NULL | |
| updated_at | DATETIME | NULL | |

### Junction Tables

**sa_user_role** (user_id, role_id) — FR-005 replace on update, FR-007 cascade on delete
**sa_user_org** (user_id, org_id) — FR-006 replace on update, FR-007 cascade on delete
**sa_role_menu** (role_id, menu_id, actions) — FR-013 replace on update, FR-014 cascade on delete

## Seed Data Requirement

Per FR-017, the system must ensure a root organization exists:

```sql
INSERT INTO sa_organization (org_name, org_code, parent_id, sort_order, created_at)
SELECT 'LOONGQI', 'LOONGQI', NULL, 0, NOW()
WHERE NOT EXISTS (SELECT 1 FROM sa_organization WHERE org_code = 'LOONGQI');
```

This is executed both as a startup check (Python) and in seed-sa.sql (for fresh installs).

## State Transitions

### User Lifecycle
```
[Created] → [Active] → [Locked (temporary)] → [Active (unlock)]
                   ↘ [Disabled (status=0)]
                   ↘ [Deleted (record removed)]
```

### Role Lifecycle
```
[Created (active)] → [Deleted (only if no users assigned)]
```
Note: No disable state. Roles are either active or deleted (Q3 clarification).

### Organization Lifecycle
```
[LOONGQI root (undeletable)]
  └── [Child Org] → [Updated] → [Deleted (only if leaf)]
```
