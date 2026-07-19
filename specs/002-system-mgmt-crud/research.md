# Research: System Management Module Enhancement

**Date**: 2026-07-19
**Feature**: [spec.md](./spec.md)

## Research Tasks

Since this feature enhances an already-built system, research focuses on gap analysis between the current implementation and the spec requirements.

### 1. Current Implementation Gap Analysis

**Decision**: Fill gaps rather than rewrite — the existing services, APIs, and models are sound; only delete operations, seed data, and edge-case guards are missing.

**Rationale**: The codebase already has:
- User list/create/update/unlock (missing: delete, password update in admin flow)
- Role list/create/update/delete (delete exists but needs in-use check verification)
- Organization tree/create/update/delete (delete exists but needs child-check and root-org seed)
- Menu tree read (already returns dicts, no create/update/delete endpoints)
- Auth/me with menu filtering (handles user_id==1 super admin, role-based menu union)
- Org filter for device scoping (hierarchy LIKE pattern in org_filter.py)

**Alternatives considered**: None — refactoring working code would violate the "simplicity first" principle.

### 2. User Deletion Guard Strategy

**Decision**: Implement three delete-prevention checks in the service layer:
1. Self-deletion: reject if `user_id == current_user.id`
2. Created-by reference: reject if `SELECT COUNT(*) FROM sa_user WHERE created_by = user_id` > 0
3. Otherwise: DELETE FROM sa_user_role WHERE user_id = ?; DELETE FROM sa_user_org WHERE user_id = ?; DELETE FROM sa_user WHERE id = ?

**Rationale**: Service-layer guards keep the API router thin and testable. Database-level cascading would work but hides business logic.

**Alternatives considered**: 
- ON DELETE CASCADE at DB level — rejected because it silently removes data and can't return specific error messages
- Soft delete (status flag) — rejected per user clarification (hard delete preferred)

### 3. Root Organization Seeding

**Decision**: Add a startup check in the organization service that ensures a root org with name="LOONGQI" and code="LOONGQI" exists. If missing, create it with parent_id=NULL and sort_order=0. Also add to seed-sa.sql for fresh installs.

**Rationale**: Application-level seeding covers both existing databases (retrofit) and new deployments (seed SQL). The check is idempotent — runs on every startup but only inserts if missing.

**Alternatives considered**:
- Migration-only (Alembic) — rejected because existing DBs may not use Alembic for this project
- Manual DBA insertion — rejected because automation is required by spec

### 4. Menu API Scope

**Decision**: Keep existing GET /menus endpoint (returns full tree for admin configuration view). Remove POST/PUT/DELETE menu endpoints if they exist, or confirm they don't exist. The frontend MenuList page already displays the tree read-only.

**Rationale**: FR-025 explicitly prohibits menu CRUD via API. The current code has a POST /menus endpoint — it should be removed or documented as deprecated.

**Alternatives considered**: None — spec is explicit.

### 5. Password Update in Admin User Edit

**Decision**: Add `password` as an optional field in `UserUpdate` schema. When provided, hash with bcrypt and store. When absent, leave password unchanged.

**Rationale**: The user chose option B (admin sets password directly without forcing change). This is simpler than a separate password-reset endpoint.

**Alternatives considered**:
- Separate PUT /users/{id}/reset-password endpoint — rejected as unnecessary indirection
- Force change on next login — rejected by user

### 6. Organization Hierarchy for Scoping

**Decision**: Continue using the existing `org_filter.py` mechanism. User's assigned orgs (from sa_user_org) are traversed to collect all descendant org IDs, then devices are filtered by `ne.hierarchy LIKE '%org_code%'`.

**Rationale**: The existing mechanism works and is tested. The legacy `ne` table's `hierarchy` column contains comma-separated ancestor org IDs. The new sa_organization uses parent_id tree. A traversal function bridges the two.

**Alternatives considered**: 
- Add hierarchy column to sa_organization — rejected as redundant (can be computed from parent_id tree)
- Use recursive CTE — rejected for MySQL 5.x compatibility
