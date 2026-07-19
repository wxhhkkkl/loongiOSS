# Tasks: System Management Module Enhancement

**Input**: Design documents from `/specs/002-system-mgmt-crud/`
**Prerequisites**: plan.md, spec.md, research.md, data-model.md, contracts/

**Tests**: Tests are MANDATORY per the TDD principle in the project constitution. Every user story MUST include test tasks that are written FIRST and verified to FAIL before implementation begins (Red-Green-Refactor cycle).

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

---

## Phase 1: Setup (Seed Data & Cleanup)

**Purpose**: Ensure the LOONGQI root organization exists and remove disallowed menu API endpoints before other work begins.

- [x] T001 Add LOONGQI root organization INSERT to `smart-admin/backend/sql/seed-sa.sql` with idempotent `WHERE NOT EXISTS` guard
- [x] T002 [P] Remove POST /menus endpoint from `smart-admin/backend/app/api/menus.py` (keep GET only, per FR-025)
- [x] T003 [P] Remove PUT /menus/{id} and PUT /menus/{id}/toggle endpoints from `smart-admin/backend/app/api/menus.py`

---

## Phase 2: Foundational (LOONGQI Seed & Schema Update)

**Purpose**: Core infrastructure changes that MUST be complete before user story work. Includes runtime seeding and the UserUpdate schema change needed by US1.

**⚠️ CRITICAL**: No user story work can begin until this phase is complete

- [x] T004 Implement idempotent LOONGQI root org seed
- [x] T005 [P] Add optional `password` field to `UserUpdate` schema
- [x] T006 [P] Add `root_org_seeded` initialization call

**Checkpoint**: Foundation ready — LOONGQI org guaranteed to exist, UserUpdate supports password, menu API is read-only

---

## Phase 3: User Story 1 - Admin manages users with role & org assignment (Priority: P1) 🎯 MVP

**Goal**: Complete user CRUD — add delete endpoint with self-deletion and created-by guards, add admin password reset to update flow.

**Independent Test**: Create a user → update their password → delete them; verify self-deletion and created-by deletion guards reject correctly.

### Tests for User Story 1 (MANDATORY per TDD) ⚠️

> **NOTE: Write these tests FIRST, ensure they FAIL before implementation (Red-Green-Refactor)**

- [ ] T007 [P] [US1] Unit test for `delete_user()` success path in `smart-admin/backend/tests/unit/test_user_service.py`
- [ ] T008 [P] [US1] Unit test for `delete_user()` self-deletion guard (rejects when target == caller) in `smart-admin/backend/tests/unit/test_user_service.py`
- [ ] T009 [P] [US1] Unit test for `delete_user()` created-by guard (rejects when target has created other users) in `smart-admin/backend/tests/unit/test_user_service.py`
- [ ] T010 [P] [US1] Unit test for `update_user()` with password field in `smart-admin/backend/tests/unit/test_user_service.py`
- [ ] T011 [P] [US1] Regression test for account unlock endpoint (PUT /users/{id}/unlock still works after delete changes) in `smart-admin/backend/tests/integration/test_users.py`
- [ ] T012 [P] [US1] Regression test for user creation validation (empty role list or empty org list rejected with error) in `smart-admin/backend/tests/integration/test_users.py`
- [ ] T013 [P] [US1] Integration test for DELETE /users/{id} endpoint success in `smart-admin/backend/tests/integration/test_users.py`
- [ ] T014 [P] [US1] Integration test for DELETE /users/{id} self-deletion rejection in `smart-admin/backend/tests/integration/test_users.py`
- [ ] T015 [P] [US1] Integration test for DELETE /users/{id} created-by guard rejection in `smart-admin/backend/tests/integration/test_users.py`

### Implementation for User Story 1

- [ ] T016 [US1] Implement `delete_user()` with self-deletion guard (raise ValueError if user_id == current_user.id) in `smart-admin/backend/app/services/user_service.py`
- [ ] T017 [US1] Add created-by guard to `delete_user()` (SELECT COUNT(*) FROM sa_user WHERE created_by = user_id; reject if > 0) in `smart-admin/backend/app/services/user_service.py`
- [ ] T018 [US1] Cascade delete sa_user_role and sa_user_org records in `delete_user()` before removing sa_user row in `smart-admin/backend/app/services/user_service.py`
- [ ] T019 [US1] Add password hashing in `update_user()` when password is provided in `smart-admin/backend/app/services/user_service.py`
- [ ] T020 [US1] Add DELETE /users/{id} endpoint in `smart-admin/backend/app/api/users.py` with proper error responses (400 for guards, 404 for not found)
- [ ] T021 [US1] Add delete button and confirm dialog to UserList page in `smart-admin/frontend/src/views/system/UserList.vue`
- [ ] T022 [US1] Add password field (optional) to user edit form in `smart-admin/frontend/src/views/system/UserList.vue`

**Checkpoint**: User CRUD complete — create, read, update (with password), delete (with guards), unlock all working

---

## Phase 4: User Story 2 - Admin manages roles with menu permissions (Priority: P1)

**Goal**: Verify and harden role delete with in-use check; ensure role list returns assigned menu permissions.

**Independent Test**: Create a role → assign to user → attempt delete (rejected) → unassign user → delete (success).

### Tests for User Story 2 (MANDATORY per TDD) ⚠️

- [ ] T023 [P] [US2] Unit test for `delete_role()` in-use guard (rejects when users are assigned) in `smart-admin/backend/tests/unit/test_role_service.py`
- [ ] T024 [P] [US2] Unit test for `delete_role()` success path (no users assigned) in `smart-admin/backend/tests/unit/test_role_service.py`
- [ ] T025 [P] [US2] Integration test for DELETE /roles/{id} in-use rejection (409) in `smart-admin/backend/tests/integration/test_roles.py`
- [ ] T026 [P] [US2] Integration test for DELETE /roles/{id} success in `smart-admin/backend/tests/integration/test_roles.py`
- [ ] T027 [P] [US2] Unit test for `delete_role()` last-admin guard (rejects when deletion would leave system with no admin-capable role) in `smart-admin/backend/tests/unit/test_role_service.py`

### Implementation for User Story 2

- [ ] T028 [US2] Verify `delete_role()` returns proper ValueError("role.has_users") when sa_user_role entries exist in `smart-admin/backend/app/services/role_service.py`
- [ ] T029 [US2] Verify DELETE /roles/{id} endpoint returns 409 on in-use error in `smart-admin/backend/app/api/roles.py`
- [ ] T030 [US2] Add last-admin guard to `delete_role()` (count admin-capable roles before delete; reject if this is the last one) in `smart-admin/backend/app/services/role_service.py`
- [ ] T031 [US2] Verify `list_roles()` returns menu_permissions for each role (already should per FR-016) in `smart-admin/backend/app/services/role_service.py`
- [ ] T032 [US2] Verify delete button and error handling in RoleList page in `smart-admin/frontend/src/views/system/RoleList.vue`

**Checkpoint**: Role CRUD complete — create, read, update, delete (with in-use guard), menu permission assignment all working

---

## Phase 5: User Story 4 - RBAC menu visibility & org-scoped data access (Priority: P1)

**Goal**: Verify that users see only role-permitted menus and org-scoped data. Hardens the `get_me()` RBAC filtering and `org_filter.py` scoping.

**Independent Test**: Create user A with role "Viewer" assigned to org "Shanghai"; create user B with role "Admin" assigned to org "Beijing". Log in as each — verify different menus and different device lists.

### Tests for User Story 4 (MANDATORY per TDD) ⚠️

- [ ] T033 [P] [US4] Unit test for `get_me()` menu filtering (role-permitted menus only, union for multi-role) in `smart-admin/backend/tests/unit/test_auth_service.py`
- [ ] T034 [P] [US4] Unit test for `get_me()` disabled menu exclusion (status=0) in `smart-admin/backend/tests/unit/test_auth_service.py`
- [ ] T035 [P] [US4] Unit test for `get_me()` super admin sees all menus (user_id=1) in `smart-admin/backend/tests/unit/test_auth_service.py`
- [ ] T036 [P] [US4] Unit test for `get_user_hierarchy()` organization traversal in `smart-admin/backend/tests/unit/test_org_filter.py`
- [ ] T037 [P] [US4] Integration test for GET /auth/me returning correct menu tree per role in `smart-admin/backend/tests/integration/test_auth.py`
- [ ] T038 [P] [US4] Integration test for GET /devices org-scoped filtering in `smart-admin/backend/tests/integration/test_devices.py`

### Implementation for User Story 4

- [ ] T039 [US4] Verify `get_me()` in `smart-admin/backend/app/services/auth_service.py` filters menus by role permissions (sa_role_menu join) and excludes disabled menus (status=0)
- [ ] T040 [US4] Verify super admin bypass (user_id=1 sees all active menus) in `smart-admin/backend/app/services/auth_service.py`
- [ ] T041 [US4] Verify `get_user_hierarchy()` in `smart-admin/backend/app/security/org_filter.py` correctly traverses sa_user_org → sa_organization to build hierarchy for device scoping
- [ ] T042 [US4] Verify `list_devices()` and `list_reports()` apply org hierarchy filter via `hierarchy LIKE` pattern in `smart-admin/backend/app/services/device_service.py` and `smart-admin/backend/app/services/report_service.py`
- [ ] T043 [US4] Add frontend route guard to redirect unauthorized routes to 403 page in `smart-admin/frontend/src/router/index.ts`

**Checkpoint**: RBAC menu visibility and org-scoped data access verified — users see only what their roles and orgs permit

---

## Phase 6: User Story 3 - Admin manages organization hierarchy (Priority: P2)

**Goal**: Complete organization CRUD — add delete endpoint with child-check and root-org guards. LOONGQI seed already done in Phase 2.

**Independent Test**: View org tree starting from LOONGQI → create child → delete leaf → attempt delete non-leaf (rejected) → attempt delete LOONGQI (rejected).

### Tests for User Story 3 (MANDATORY per TDD) ⚠️

- [ ] T044 [P] [US3] Unit test for `delete_org()` child-check guard (rejects when children exist) in `smart-admin/backend/tests/unit/test_organization_service.py`
- [ ] T045 [P] [US3] Unit test for `delete_org()` root-org guard (rejects LOONGQI deletion) in `smart-admin/backend/tests/unit/test_organization_service.py`
- [ ] T046 [P] [US3] Unit test for `delete_org()` success path (leaf org, not root) in `smart-admin/backend/tests/unit/test_organization_service.py`
- [ ] T047 [P] [US3] Integration test for DELETE /organizations/{id} child rejection (409) in `smart-admin/backend/tests/integration/test_organizations.py`
- [ ] T048 [P] [US3] Integration test for DELETE /organizations/{id} root rejection (409) in `smart-admin/backend/tests/integration/test_organizations.py`
- [ ] T049 [P] [US3] Integration test for DELETE /organizations/{id} success in `smart-admin/backend/tests/integration/test_organizations.py`

### Implementation for User Story 3

- [ ] T050 [US3] Verify `delete_org()` child-check in `smart-admin/backend/app/services/organization_service.py` (SELECT COUNT(*) WHERE parent_id = org_id; reject if > 0)
- [ ] T051 [US3] Add root-org guard to `delete_org()` (reject if org_code == "LOONGQI") in `smart-admin/backend/app/services/organization_service.py`
- [ ] T052 [US3] Add DELETE /organizations/{id} endpoint in `smart-admin/backend/app/api/organizations.py` with proper error responses (409 for children/root, 404 for not found)
- [ ] T053 [US3] Add delete button with confirm dialog to OrganizationList page in `smart-admin/frontend/src/views/system/OrganizationList.vue`

**Checkpoint**: Organization CRUD complete — tree display, create, update, delete (leaf only), LOONGQI root protected

---

## Phase 7: User Story 5 - Menu management via direct database operations (Priority: P3)

**Goal**: Confirm menu management is read-only via API. POST/PUT endpoints already removed in Phase 1. Verify the admin menu view is read-only.

**Independent Test**: Verify GET /menus returns tree; verify no POST/PUT/DELETE endpoints exist on /api/v1/menus.

### Tests for User Story 5 (MANDATORY per TDD) ⚠️

- [ ] T054 [P] [US5] Integration test confirming GET /menus returns full tree (including disabled) in `smart-admin/backend/tests/integration/test_menus.py`
- [ ] T055 [P] [US5] Integration test confirming POST /menus returns 405 Method Not Allowed in `smart-admin/backend/tests/integration/test_menus.py`
- [ ] T056 [P] [US5] Integration test confirming PUT /menus/{id} returns 405 Method Not Allowed in `smart-admin/backend/tests/integration/test_menus.py`

### Implementation for User Story 5

- [ ] T057 [US5] Verify GET /menus returns all menus including disabled ones (for admin config view) in `smart-admin/backend/app/api/menus.py`
- [ ] T058 [US5] Remove add/edit buttons from MenuList page (make read-only display) in `smart-admin/frontend/src/views/system/MenuList.vue`

**Checkpoint**: Menu management read-only — API returns tree for display, no CRUD endpoints, frontend shows tree without edit UI

---

## Phase 8: Polish & Cross-Cutting Concerns

**Purpose**: Final verification, documentation, and hardening.

- [ ] T059 [P] Run full test suite: `cd smart-admin/backend && pytest -v` — all tests pass
- [ ] T060 [P] Run ruff lint: `cd smart-admin/backend && ruff check .` — no issues
- [ ] T061 [P] Verify frontend build: `cd smart-admin/frontend && npm run build` — no errors
- [ ] T062 Smoke test: login as admin → create user with role+org → login as new user → verify menus/data isolation → delete user → delete role → delete org per quickstart.md
- [ ] T063 [P] Update `smart-admin/README.md` if any command or setup step changed

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies — can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion — BLOCKS all user stories
- **User Story 1 (Phase 3)**: Depends on Foundational (needs UserUpdate schema from T005)
- **User Story 2 (Phase 4)**: Depends on Foundational — independent from US1
- **User Story 4 (Phase 5)**: Depends on Foundational — independent from US1/US2
- **User Story 3 (Phase 6)**: Depends on Foundational (needs LOONGQI seed from T004) — independent from US1/US2/US4
- **User Story 5 (Phase 7)**: Depends on Setup (needs menu endpoints removed in T002/T003)
- **Polish (Phase 8)**: Depends on all desired user stories being complete

### User Story Dependencies

- **US1 (P1)**: Can start after Phase 2 — No dependencies on other stories
- **US2 (P1)**: Can start after Phase 2 — No dependencies on other stories
- **US4 (P1)**: Can start after Phase 2 — No dependencies on other stories
- **US3 (P2)**: Can start after Phase 2 — No dependencies on other stories
- **US5 (P3)**: Can start after Phase 1 — No dependencies on other stories

### Within Each User Story

- Tests MUST be written FIRST and confirmed to FAIL before implementation (TDD Red-Green-Refactor)
- Service-layer logic before API endpoint wiring
- Backend endpoints before frontend UI changes
- Core implementation before integration
- Story complete before moving to next priority

### Parallel Opportunities

- All tasks marked [P] within Setup and Foundational can run in parallel
- Once Phase 2 completes, US1, US2, US4, US3 can all start in parallel
- All test tasks within a user story marked [P] can run in parallel
- Different user stories can be worked on in parallel by different developers

---

## Parallel Example: User Story 1

```bash
# Phase 1: Launch all US1 tests together (TDD: write first, verify FAIL):
Task: "T007 Unit test for delete_user() success path"
Task: "T008 Unit test for delete_user() self-deletion guard"
Task: "T009 Unit test for delete_user() created-by guard"
Task: "T010 Unit test for update_user() with password"
Task: "T011 Regression test for account unlock"
Task: "T012 Regression test for user creation validation"
Task: "T013 Integration test for DELETE /users/{id} success"
Task: "T014 Integration test for DELETE /users/{id} self-deletion rejection"
Task: "T015 Integration test for DELETE /users/{id} created-by guard rejection"

# Phase 2: Implement (tests now PASS):
Task: "T016 Implement delete_user() with self-deletion guard"
Task: "T017 Add created-by guard to delete_user()"
# These two above are sequential (same file), T018-T019 after
```

---

## Implementation Strategy

### MVP First (Phase 1 + 2 + US1)

1. Complete Phase 1: Setup (seed data, menu cleanup)
2. Complete Phase 2: Foundational (LOONGQI seed, schema update)
3. Complete Phase 3: User Story 1 (user delete + password)
4. **STOP and VALIDATE**: Test user CRUD independently
5. This delivers the core missing functionality

### Incremental Delivery

1. Setup + Foundational → Foundation ready
2. Add US1 (User CRUD) → Test → Demo (MVP!)
3. Add US2 (Role delete hardening) → Test → Demo
4. Add US4 (RBAC/org scoping verify) → Test → Demo
5. Add US3 (Org hierarchy) → Test → Demo
6. Add US5 (Menu read-only) → Test → Demo
7. Each story adds value without breaking previous stories

### Parallel Team Strategy

With multiple developers:

1. Team completes Setup + Foundational together
2. Once Foundational is done:
   - Developer A: User Story 1 (user delete)
   - Developer B: User Story 2 + 4 (role delete + RBAC verify)
   - Developer C: User Story 3 + 5 (org hierarchy + menu cleanup)
3. Stories complete and integrate independently

---

## Notes

- [P] tasks = different files, no dependencies
- [Story] label maps task to specific user story for traceability
- Each user story should be independently completable and testable
- Verify tests fail before implementing
- Commit after each task or logical group
- Stop at any checkpoint to validate story independently
- Most service code already exists — tasks focus on adding delete endpoints, guard logic, and verification
- Menu POST/PUT endpoints (T002/T003) are removed early to prevent accidental use
- LOONGQI seed (T004) is idempotent — safe to run on existing databases
