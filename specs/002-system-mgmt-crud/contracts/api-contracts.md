# API Contracts: System Management Module Enhancement

**Date**: 2026-07-19
**Base URL**: `/api/v1`

Documents API changes for this feature. Unchanged endpoints from the [base platform](../001-smart-device-admin/contracts/api-contracts.md) are noted but not re-documented. All endpoints use the standard `ApiResponse` envelope.

---

## 1. User Management — Changes

### DELETE /users/{id} *(NEW)*

Delete a user. Super admin only.

```yaml
path:
  id: int (user ID to delete)
response (200):
  code: 200
  message: "success"
  data: null
errors:
  400: "Cannot delete yourself"
  400: "Cannot delete user who has created other users"
  404: User not found
```

**Guards**:
- Self-deletion rejected
- Deletion rejected if `sa_user.created_by` references this user

**Cascade behavior**:
- DELETE FROM sa_user_role WHERE user_id = ?
- DELETE FROM sa_user_org WHERE user_id = ?
- DELETE FROM sa_user WHERE id = ?

### PUT /users/{id} — Schema Change

Add optional `password` field to existing `UserUpdate`:

```yaml
request (updated):
  realName: string (optional)
  password: string (optional, NEW — admin sets new password directly)
  orgIds: [int] (optional)
  roleIds: [int] (optional)
  status: int (optional)
  langPref: string (optional)
```

When `password` is provided, it is bcrypt-hashed and stored. User is NOT forced to change on next login (`must_change_pwd` unchanged).

---

## 2. Role Management — Unchanged

Existing endpoints already cover spec requirements:
- `GET /roles` — list with pagination ✅
- `POST /roles` — create with menu permissions ✅
- `PUT /roles/{id}` — update with menu permission replacement ✅
- `DELETE /roles/{id}` — delete with in-use check ✅

**Verification needed**: Confirm `DELETE /roles/{id}` returns 409 when users are assigned.

---

## 3. Organization Management — Changes

### DELETE /organizations/{id} *(NEW — add to existing)*

```yaml
path:
  id: int (org ID to delete)
response (200):
  code: 200
  message: "success"
errors:
  409: "Organization has children" (cannot delete non-leaf)
  409: "Cannot delete root organization" (LOONGQI protection)
  404: Organization not found
```

**Guards**:
- Root org (org_code = "LOONGQI") cannot be deleted
- Organizations with children cannot be deleted

### POST /organizations — Verify

Existing endpoint creates orgs with org_name, org_code, parent_id, sort_order.

### GET /organizations — Verify

Existing endpoint returns tree with "LOONGQI" as root.

---

## 4. Menu Management — API Scope Confirmed

- `GET /menus` — read-only tree for admin display ✅ (keep)
- `POST /menus` — **REMOVE** (FR-025: no create via API)
- `PUT /menus/{id}` — **REMOVE** (FR-025: no update via API)
- `PUT /menus/{id}/toggle` — **REMOVE** (FR-025: manage via DB directly)

The menu tree returned by `GET /auth/me` (user's permitted menus) and `GET /menus` (admin full tree) must be read-only.

---

## 5. Auth — Verify RBAC

### GET /auth/me

No schema change. Verify:
- Menus returned respect RBAC (role→menu permissions, union for multi-role users)
- Disabled menus (status=0) excluded except for super admin
- Super admin (user_id=1) sees all active menus
- Permissions object includes per-menu action strings

---

## 6. Seed Data — LOONGQI Org

Startup check (idempotent) ensures root org exists. Also added to `sql/seed-sa.sql`:

```sql
-- Ensure LOONGQI root organization exists
INSERT INTO sa_organization (org_name, org_code, parent_id, sort_order, created_at)
SELECT 'LOONGQI', 'LOONGQI', NULL, 0, NOW()
FROM DUAL
WHERE NOT EXISTS (SELECT 1 FROM sa_organization WHERE org_code = 'LOONGQI');
```

---

## Status Codes

| Code | Meaning | Usage |
|------|---------|-------|
| 200 | Success | Standard response |
| 400 | Bad request | Self-deletion, created-by guard, validation |
| 401 | Unauthorized | Missing/invalid JWT |
| 404 | Not found | User/role/org not found |
| 409 | Conflict | Role in use, org has children, duplicate name/code |
