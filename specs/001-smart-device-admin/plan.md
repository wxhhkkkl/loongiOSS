# Implementation Plan: 三语智能设备管理后台

**Branch**: `001-smart-device-admin` | **Date**: 2026-07-18 | **Spec**: [spec.md](./spec.md)
**Input**: Feature specification from `/specs/001-smart-device-admin/spec.md`

## Summary

Build a trilingual (Chinese/English/Spanish) smart device management backend that coexists with the existing KJBOSS2000 platform. The new system reads device data, detection items, and reports from existing database tables (read-only via SQLAlchemy), while implementing a completely new user system with full RBAC (role + menu permissions), organization tree management, and a data statistics dashboard with organization-scoped visibility. Report generation is handled by external systems — this platform only displays reports and statistics.

**Tech Stack**: Python/FastAPI (backend) + Vue 3 (frontend).

## Technical Context

**Language/Version**: Python 3.11+ (backend), TypeScript/Vue 3 (frontend)
**Primary Dependencies**: FastAPI, SQLAlchemy 2.x, Alembic (migrations), PyJWT, Pydantic, Babel (i18n), structlog
**Storage**: MySQL 5.x (shared with old system — new tables coexist with old)
**Testing**: pytest + httpx (backend), Vitest (frontend)
**Target Platform**: Linux server (backend API), Modern browsers (frontend SPA)
**Project Type**: Web application (FastAPI REST API + Vue 3 SPA frontend)
**Performance Goals**: API p95 < 200ms (list queries), p95 < 500ms (dashboard aggregation)
**Constraints**: Must preserve old DB table structures; new user system (no reuse of old user tables); trilingual i18n from day one; share MySQL DB with old Java system
**Scale/Scope**: ~10,000 devices, ~100,000 detection records, ~7 core modules, 3 languages

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| Principle | Status | Evidence |
|-----------|--------|----------|
| I. TDD (NON-NEGOTIABLE) | ✅ PASS | pytest-first for all modules; test phases explicitly included in task structure |
| II. Code Readability | ✅ PASS | PEP 8, type hints, max 30-line functions, max 3-level nesting enforced via ruff |
| III. Key Comments | ✅ PASS | Docstrings on all public functions/classes; business logic annotated with Chinese rationale |

**Technical Standards Compliance**:

| Standard | Status | Notes |
|----------|--------|-------|
| Python 3.11+ / FastAPI | ✅ PASS | Backend framework matches constitution |
| Vue 3 / TypeScript | ✅ PASS | Frontend framework matches constitution |
| SQLAlchemy 2.x + Alembic | ✅ PASS | ORM and migration tooling |
| MySQL 5.x / Oracle 11g | ✅ PASS | Shared DB with old system |
| structlog | ✅ PASS | JSON-formatted structured logging |
| Swagger API docs | ✅ PASS | FastAPI auto-generates OpenAPI/Swagger |

**Gate Result**: ✅ ALL PASS — no violations. All 3 core principles fully compliant.

## Project Structure

### Documentation (this feature)

```text
specs/001-smart-device-admin/
├── plan.md              # This file
├── research.md          # Phase 0 output
├── data-model.md        # Phase 1 output
├── quickstart.md        # Phase 1 output
├── contracts/           # Phase 1 output
│   └── api-contracts.md # REST API endpoint definitions
└── tasks.md             # Phase 2 output (/speckit-tasks)
```

### Source Code (repository root)

```text
boss2000/
└── platform/                    # OLD SYSTEM — read-only reference, DO NOT MODIFY
    ├── pom.xml                  # Parent POM (Spring Boot 2.1.3)
    └── ...                      # Existing Java modules

smart-admin/                     # NEW SYSTEM
├── backend/                     # Python FastAPI backend
│   ├── pyproject.toml           # Python project config + dependencies
│   ├── alembic.ini              # DB migration config
│   ├── alembic/                 # Migration scripts
│   ├── app/
│   │   ├── main.py              # FastAPI app entry point
│   │   ├── config.py            # Settings (DB, JWT, i18n)
│   │   ├── database.py          # SQLAlchemy engine + session
│   │   ├── models/              # SQLAlchemy ORM models
│   │   │   ├── new/             # sa_* tables (full CRUD)
│   │   │   └── old/             # Old tables (read-only mappers)
│   │   ├── schemas/             # Pydantic request/response schemas
│   │   ├── api/                 # API route handlers
│   │   │   ├── auth.py
│   │   │   ├── users.py
│   │   │   ├── roles.py
│   │   │   ├── menus.py
│   │   │   ├── organizations.py
│   │   │   ├── devices.py
│   │   │   ├── reports.py
│   │   │   └── dashboard.py
│   │   ├── services/            # Business logic layer
│   │   ├── security/            # JWT, RBAC middleware, org filter
│   │   └── i18n/                # Babel translations (server messages)
│   └── tests/
│       ├── unit/
│       └── integration/
├── frontend/                    # Vue 3 SPA frontend
│   ├── package.json
│   ├── vite.config.ts
│   ├── src/
│   │   ├── views/               # Page components per module
│   │   ├── components/          # Shared UI components
│   │   ├── router/              # Vue Router (with permission guards)
│   │   ├── stores/              # Pinia state
│   │   ├── i18n/                # zh-CN/en/es translation files
│   │   └── api/                 # Axios API client
│   └── tests/
└── README.md
```

**Structure Decision**: Web application with frontend/backend separation. Python backend (`smart-admin/backend/`) lives alongside the existing Java modules (`boss2000/platform/`), sharing the same MySQL database but never modifying old source code. New tables use `sa_` prefix. Frontend (`smart-admin/frontend/`) is a standalone Vue 3 SPA.

## Complexity Tracking

> No constitution violations — this section intentionally left empty.
