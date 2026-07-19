# Implementation Plan: System Management Module Enhancement

**Branch**: `002-system-mgmt-crud` | **Date**: 2026-07-19 | **Spec**: [spec.md](./spec.md)
**Input**: Feature specification from `/specs/002-system-mgmt-crud/spec.md`

## Summary

Enhance the existing system management module to achieve full CRUD coverage across users, roles, and organizations using exclusively the new `sa_*` tables. The work fills gaps in the current partial implementation: adding user deletion with guard rules (self-deletion prevention, created-by referential integrity), seeding the LOONGQI root organization, completing role delete with in-use checks, and hardening RBAC menu visibility and org-scoped data isolation. Menu management remains database-direct (read-only API). All associations (User↔Role, User↔Organization, Role↔Menu) are already implemented and require only verification and edge-case hardening.

**Tech Stack**: Python 3.11+/FastAPI (backend) + Vue 3/TypeScript (frontend) — unchanged from the existing platform.

## Technical Context

**Language/Version**: Python 3.11+ (backend), TypeScript/Vue 3 (frontend)
**Primary Dependencies**: FastAPI, SQLAlchemy 2.x (async), Alembic, PyJWT, Pydantic, passlib (bcrypt 4.2.1), structlog, aiomysql
**Storage**: MySQL 5.6+ (shared with KJBOSS2000 platform; new tables `sa_*` coexist with legacy tables)
**Testing**: pytest + pytest-asyncio + httpx (backend), Vitest (frontend)
**Target Platform**: Linux server (backend API), Modern browsers (frontend SPA)
**Project Type**: Web application — FastAPI REST API + Vue 3 SPA (existing structure under `smart-admin/`)
**Performance Goals**: API p95 < 200ms (list queries), p95 < 500ms (dashboard aggregation) — unchanged
**Constraints**: Must use `sa_*` tables only for all CRUD; legacy tables (ne, company, plat_user) remain read-only; menu CRUD via database only (no API); `bcrypt==4.2.1` pinned
**Scale/Scope**: ~10,000 devices, ~7 core modules, 3 languages, user count within sa_user capacity (BIGINT PK)

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Principle | Status | Evidence |
|-----------|--------|----------|
| I. TDD (NON-NEGOTIABLE) | ✅ PASS | Tests written first for new delete endpoints and guard rules; pytest-asyncio for async service tests |
| II. Code Readability | ✅ PASS | Follows existing patterns in user_service/role_service/org_service; functions ≤30 lines; ruff linting configured |
| III. Key Comments | ✅ PASS | Business logic guards (self-deletion, created_by check, root org protection) annotated with rationale |

**Technical Standards Compliance**:

| Standard | Status | Notes |
|----------|--------|-------|
| Python 3.11+ / FastAPI | ✅ PASS | Existing backend stack |
| Vue 3 / TypeScript | ✅ PASS | Existing frontend stack |
| SQLAlchemy 2.x + Alembic | ✅ PASS | ORM models already defined for all sa_* tables |
| MySQL 5.x | ✅ PASS | Shared database, sa_* prefix isolation |
| structlog | ✅ PASS | JSON logging already configured |
| Swagger API docs | ✅ PASS | FastAPI auto-generates OpenAPI |

**Gate Result**: ✅ ALL PASS — no violations.

## Project Structure

### Documentation (this feature)

```text
specs/002-system-mgmt-crud/
├── plan.md              # This file
├── research.md          # Phase 0 output
├── data-model.md        # Phase 1 output
├── quickstart.md        # Phase 1 output
├── contracts/           # Phase 1 output
│   └── api-contracts.md
└── tasks.md             # Phase 2 output (/speckit-tasks)
```

### Source Code (repository root)

```text
smart-admin/                     # Existing project (feature enhances, not creates)
├── backend/
│   ├── app/
│   │   ├── main.py              # No changes expected
│   │   ├── config.py            # No changes expected
│   │   ├── database.py          # No changes expected
│   │   ├── models/new/          # sa_* ORM models (no schema changes needed)
│   │   │   ├── sa_user.py
│   │   │   ├── sa_role.py
│   │   │   ├── sa_menu.py
│   │   │   ├── sa_organization.py
│   │   │   └── sa_junctions.py  # sa_user_role, sa_user_org, sa_role_menu
│   │   ├── api/                 # Route handlers (add DELETE endpoints)
│   │   │   ├── users.py         # + DELETE /users/{id}
│   │   │   ├── roles.py         # Verify DELETE /roles/{id}
│   │   │   ├── organizations.py # Verify DELETE /organizations/{id}
│   │   │   └── menus.py         # Read-only (no create/update/delete)
│   │   ├── services/            # Business logic (add delete + guards)
│   │   │   ├── user_service.py  # + delete_user(), + created_by guard
│   │   │   ├── role_service.py  # + in-use check hardening
│   │   │   ├── organization_service.py  # + root org seed, delete
│   │   │   └── auth_service.py  # Verify menu filtering RBAC
│   │   ├── security/            # JWT, RBAC, org_filter (verify)
│   │   │   ├── jwt.py
│   │   │   ├── rbac.py
│   │   │   └── org_filter.py
│   │   └── schemas/             # Pydantic schemas (add password to UserUpdate)
│   ├── sql/
│   │   ├── schema-sa.sql        # May add LOONGQI seed
│   │   └── seed-sa.sql          # Add INSERT for LOONGQI org
│   └── tests/
│       └── test_user_service.py # New: delete, guard tests
├── frontend/
│   └── src/
│       └── views/system/        # UserList, RoleList, OrgList (verify delete UI)
└── README.md
```

**Structure Decision**: This is an enhancement to the existing `smart-admin/` project. No new directories or modules are created. Changes are limited to: adding delete endpoints to existing API routers, adding guard logic to existing services, seeding root org data, and adding corresponding tests.

## Complexity Tracking

> No constitution violations — this section intentionally left empty.
