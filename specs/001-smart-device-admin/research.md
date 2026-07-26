# Research: 三语智能设备管理后台 (Python/Vue)

**Date**: 2026-07-18
**Purpose**: Resolve technical unknowns before Phase 1 design
**Update**: Revised for Python backend per user directive

## Decision Log

### R1: Backend Framework

**Decision**: FastAPI (Python 3.11+)
**Rationale**: User specified Python backend. FastAPI is the leading modern Python web framework: native async support, automatic OpenAPI/Swagger docs (constitution requirement), Pydantic v2 for validation, excellent performance (Starlette-based). Mature ecosystem with SQLAlchemy integration.
**Alternatives considered**:
- Django REST Framework: Rejected — heavier, opinionated ORM, admin panel not needed (we have our own frontend)
- Flask: Rejected — lacks native async, requires more boilerplate, no auto OpenAPI

### R2: ORM & Database Access

**Decision**: SQLAlchemy 2.x (async mode) + Alembic for migrations
**Rationale**: Most mature Python ORM. 2.x has native async support via `aiomysql` driver. Two model layers: write models for `sa_*` tables (full CRUD) and read-only reflected models for old tables (`ne`, `company`, `inspect_target`). Alembic manages `sa_*` table creation — old tables are never touched.
**Alternatives considered**:
- Tortoise ORM: Rejected — less mature, smaller community
- Raw SQL (aiomysql): Rejected — loses type safety, more boilerplate

### R3: Authentication & JWT

**Decision**: python-jose (JWT) + passlib (password hashing) + FastAPI dependency injection
**Rationale**: FastAPI's dependency injection system naturally models RBAC checks as dependencies. JWT stateless with server-side expiry validation. `passlib[bcrypt]` for password hashing. Custom `SecurityDep` checks user roles against DB on each request.
**Alternatives considered**:
- FastAPI-users library: Rejected — too opinionated, assumes its own user model which conflicts with our custom sa_user table
- OAuth2PasswordBearer built-in: Used for token extraction, but roles/permissions are custom

### R4: i18n Architecture

**Decision**: Vue I18n (frontend) + Babel/gettext (backend validation messages)
**Rationale**: Vue I18n handles all UI translations (zh-CN, en, es) with lazy-loaded JSON files. Backend returns error codes; frontend maps to translated messages. Menu names stored with trilingual columns (name_zh, name_en, name_es) in sa_menu and served per user's Accept-Language header.
**Alternatives considered**:
- Database-only i18n: Rejected — too many DB hits for UI strings
- Frontend-only: Rejected — server-side validation messages need locale awareness

### R5: Frontend Framework

**Decision**: Vue 3 + Element Plus + Vue Router + Pinia
**Rationale**: Vue 3 Composition API + TypeScript. Element Plus has full i18n support for zh/en/es. Pinia is the official state management. Vite as build tool for fast dev experience.
**Alternatives considered**:
- React + Ant Design: Rejected — Vue aligns with old platform frontend skills
- Nuxt 3: Rejected — SSR not needed for admin SPA

### R6: Database Table Conventions

**Decision**: New tables use `sa_` prefix, accessed via SQLAlchemy ORM; old tables via read-only reflected metadata
**Rationale**: Prevents naming collisions. Old tables (`ne`, `company`, `inspect_target`, `ne_reportver`, `ne_type`) are reflected from existing DB via SQLAlchemy `Table(..., autoload_with=engine)` — no DDL changes. New tables are defined as SQLAlchemy declarative models with Alembic migration scripts.
**Alternatives considered**:
- Separate database: Rejected — cross-DB joins complex for dashboard aggregation
- No prefix: Rejected — collision risk

### R7: Organization Data Isolation

**Decision**: SQLAlchemy query filter at service layer using `hierarchy` column pattern
**Rationale**: Old system uses `hierarchy LIKE 'xxx%'` for org-scoped queries. New system adopts the same pattern: every org-scoped query filters by `hierarchy.like(user_hierarchy + '%')`. Implemented as a reusable SQLAlchemy query mixin. Super admin bypasses the filter.
**Alternatives considered**:
- SQLAlchemy session events to auto-filter: Rejected — error-prone with joins
- Database views: Rejected — requires DBA-managed VIEWs; incompatible with MySQL 5.x RLS limitations

### R8: Existing Database Schema

**Decision**: Reverse-engineered from `boss2000/platform/` entity classes and mapper XMLs
**Key tables mapped**:
- `ne`: Device master (~70 columns) — `ne_id`, `ne_no`, `device_name`, `company_id`, `hierarchy`, `device_status`, `online_status`, `device_type_id`, `deviceReport`, inspection stats
- `company`: Organization tree — `company_id`, `p_company_id`, `hierarchy`, `company_name`, `neCount`, `totalNeCount`
- `inspect_target`: Detection items tree — `target_id`, `inspect_name`, `inspect_name_en`, `parent_id`, `normal_range_min/max`, `proportion`
- `ne_reportver`: Report versions — `reportver_id`, `report_name`
- `ne_type`: Device types — `netype_id`, `netype_name`
- Data scope pattern: `hierarchy` column (e.g., "1,5,12") with `LIKE 'xxx%'` filtering

### R9: Python Project Structure

**Decision**: Single `backend/` package with internal module separation
**Rationale**: The feature scope (~7 modules, ~30 endpoints) fits a monolithic API. Internal separation: `models/`, `schemas/`, `api/`, `services/`, `security/`. If the system grows, `api/` modules can be extracted into separate packages.
**Alternatives considered**:
- Microservices: Rejected — overkill for this scale; adds deployment complexity
- Django app-per-module: Rejected — FastAPI chosen over Django

### R10: Python Dependencies

| Package | Version | Purpose |
|---------|---------|---------|
| fastapi | 0.111+ | Web framework |
| uvicorn | 0.30+ | ASGI server |
| sqlalchemy | 2.0+ | ORM |
| alembic | 1.13+ | DB migrations |
| aiomysql | 0.2+ | Async MySQL driver |
| pydantic | 2.0+ | Data validation |
| pyjwt | 2.8+ | JWT encode/decode |
| passlib[bcrypt] | 1.7+ | Password hashing |
| babel | 2.14+ | i18n for backend messages |
| structlog | 24.1+ | Structured logging |
| pytest | 8.0+ | Testing |
| httpx | 0.27+ | Async HTTP test client |
| ruff | 0.5+ | Linting & formatting |
