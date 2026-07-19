# Quickstart: System Management Module Enhancement

**Date**: 2026-07-19

This feature enhances the existing Smart Admin platform. No new infrastructure setup is needed — the platform already runs.

## Prerequisites

- Existing Smart Admin backend running (`smart-admin/backend/`)
- Existing Smart Admin frontend running (`smart-admin/frontend/`)
- MySQL database with `sa_*` tables created (see platform quickstart)

## Feature-Specific Setup

### 1. Seed LOONGQI Root Organization

Apply the seed SQL if not already present:

```bash
cd smart-admin/backend
mysql -u <user> -p <database> < sql/seed-sa.sql
```

Or let the application auto-seed on startup (idempotent check in organization service).

### 2. Backend Changes Overview

| File | Change |
|------|--------|
| `app/api/users.py` | Add `DELETE /users/{id}` endpoint |
| `app/api/organizations.py` | Add `DELETE /organizations/{id}` endpoint |
| `app/api/menus.py` | Remove POST/PUT/toggle endpoints (read-only) |
| `app/services/user_service.py` | Add `delete_user()` with self-deletion + created_by guards |
| `app/services/organization_service.py` | Add root org seed, root deletion guard |
| `app/services/auth_service.py` | Verify menu filtering RBAC logic |
| `app/schemas/user.py` | Add optional `password` field to `UserUpdate` |
| `sql/seed-sa.sql` | Add LOONGQI org INSERT |

### 3. Frontend Changes Overview

| File | Change |
|------|--------|
| `src/views/system/UserList.vue` | Add delete button, password field in edit form |
| `src/views/system/RoleList.vue` | Verify delete button works |
| `src/views/system/OrganizationList.vue` | Verify delete button with error handling |
| `src/views/system/MenuList.vue` | Remove add/edit buttons (read-only view) |

### 4. Verify Changes

```bash
# Backend tests
cd smart-admin/backend
pytest tests/ -v -k "user or role or org or menu"

# Manual smoke test
# 1. Login as admin
# 2. Create a new user with role + org → verify login as that user
# 3. Delete the user → verify gone
# 4. Try to delete yourself → verify rejected
# 5. Try to delete admin (who created other users) → verify rejected
# 6. Try to delete LOONGQI org → verify rejected
# 7. Try to delete org with children → verify rejected
# 8. Delete a leaf org → verify success
# 9. Create a role, assign to user, try to delete → verify rejected
# 10. Delete unused role → verify success
```

### 5. Key Commands

```bash
cd smart-admin/backend
.venv\Scripts\activate    # Windows
uvicorn app.main:app --reload --host 0.0.0.0 --port 8000
pytest -v
ruff check .
```
