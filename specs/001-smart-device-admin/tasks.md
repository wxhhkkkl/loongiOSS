# Tasks: 三语智能设备管理后台

**Input**: Design documents from `/specs/001-smart-device-admin/`
**Prerequisites**: plan.md (required), spec.md (required), research.md, data-model.md, contracts/

**Tests**: Tests are MANDATORY per the TDD principle in the project constitution. Every user story MUST include test tasks that are written FIRST and verified to FAIL before implementation begins (Red-Green-Refactor cycle).

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- **Backend**: `smart-admin/backend/app/`
- **Frontend**: `smart-admin/frontend/src/`
- Paths below reflect the Python/Vue structure from plan.md

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Project initialization, tooling, and empty project scaffolding

- [ ] T001 Create project directory structure per plan.md: `smart-admin/backend/`, `smart-admin/frontend/`
- [ ] T002 [P] Initialize Python backend with `pyproject.toml` in `smart-admin/backend/pyproject.toml` — configure FastAPI, SQLAlchemy, Alembic, pytest, ruff dependencies
- [ ] T003 [P] Initialize Vue 3 frontend with `package.json` and Vite config in `smart-admin/frontend/package.json` — configure Vue 3, Element Plus, Pinia, Vue Router, Vue I18n, Vitest
- [ ] T004 [P] Configure ruff (linting/formatting) in `smart-admin/backend/pyproject.toml`
- [ ] T005 [P] Configure ESLint + Prettier in `smart-admin/frontend/.eslintrc.cjs`
- [ ] T006 Create backend app entry point in `smart-admin/backend/app/main.py` — FastAPI app factory, CORS middleware, health check endpoint
- [ ] T007 Create backend configuration in `smart-admin/backend/app/config.py` — Pydantic Settings for DATABASE_URL, JWT_SECRET_KEY, JWT_EXPIRATION_SECONDS, i18n settings
- [ ] T008 Initialize Alembic in `smart-admin/backend/alembic/` — `alembic init`, configure env.py with SQLAlchemy models

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure that MUST be complete before ANY user story can be implemented

**⚠️ CRITICAL**: No user story work can begin until this phase is complete

- [ ] T009 Create SQLAlchemy base and async engine in `smart-admin/backend/app/database.py`
- [ ] T010 [P] Create old-table read-only reflected models in `smart-admin/backend/app/models/old/ne.py` — reflect `ne` table (ne_id, ne_no, device_name, company_id, hierarchy)
- [ ] T011 [P] Create old-table read-only reflected models in `smart-admin/backend/app/models/old/company.py` — reflect `company` table
- [ ] T012 [P] Create old-table read-only reflected models in `smart-admin/backend/app/models/old/inspect_target.py` — reflect `inspect_target` table
- [ ] T013 [P] Create old-table read-only reflected models in `smart-admin/backend/app/models/old/ne_reportver.py` — reflect `ne_reportver`, `ne_type` tables
- [ ] T014 Create Alembic migration for all `sa_*` new tables in `smart-admin/backend/alembic/versions/001_sa_tables.py` — sa_user, sa_role, sa_menu, sa_role_menu, sa_user_role, sa_organization, sa_user_org, sa_device_change_log
- [ ] T015 [P] Create SQLAlchemy ORM model for sa_user in `smart-admin/backend/app/models/new/sa_user.py`
- [ ] T016 [P] Create SQLAlchemy ORM model for sa_role in `smart-admin/backend/app/models/new/sa_role.py`
- [ ] T017 [P] Create SQLAlchemy ORM model for sa_menu in `smart-admin/backend/app/models/new/sa_menu.py`
- [ ] T018 [P] Create SQLAlchemy ORM models for junction tables in `smart-admin/backend/app/models/new/sa_junctions.py` — sa_role_menu, sa_user_role, sa_user_org
- [ ] T019 [P] Create SQLAlchemy ORM model for sa_organization in `smart-admin/backend/app/models/new/sa_organization.py`
- [ ] T020 [P] Create SQLAlchemy ORM model for sa_device_change_log in `smart-admin/backend/app/models/new/sa_device_change_log.py`
- [ ] T021 Create seed data SQL script in `smart-admin/backend/sql/seed-sa.sql` — super admin account (admin / bcrypt-hashed password), default menus (dashboard, device, report, system management)
- [ ] T022 Create JWT utility in `smart-admin/backend/app/security/jwt.py` — encode/decode tokens, expiry validation
- [ ] T023 Create password hashing utility in `smart-admin/backend/app/security/password.py` — bcrypt hash/verify via passlib, password complexity validator (min 8 chars, letters+numbers)
- [ ] T024 Create RBAC dependency in `smart-admin/backend/app/security/rbac.py` — FastAPI dependency that extracts JWT, loads user+roles, checks menu+action permission
- [ ] T025 Create organization data isolation filter in `smart-admin/backend/app/security/org_filter.py` — SQLAlchemy query mixin that appends `hierarchy LIKE 'user_hierarchy%'` for org-scoped queries
- [ ] T026 Create unified API response envelope in `smart-admin/backend/app/schemas/response.py` — Pydantic model `{code, message, data, timestamp}`
- [ ] T027 Create error handler middleware in `smart-admin/backend/app/main.py` — 401/403/404/409/423/500 handlers with i18n messages
- [ ] T028 [P] Configure structlog in `smart-admin/backend/app/config.py` — JSON-formatted structured logging, log levels (DEBUG/INFO/WARN/ERROR)
- [ ] T029 [P] Create i18n backend setup in `smart-admin/backend/app/i18n/__init__.py` — Babel locale loader for zh-CN, en, es
- [ ] T030 [P] Create frontend i18n structure in `smart-admin/frontend/src/i18n/` — zh-CN.json, en.json, es.json with common keys (login, save, cancel, confirm)
- [ ] T031 Setup Vue Router with permission guard skeleton in `smart-admin/frontend/src/router/index.ts`
- [ ] T032 Setup Pinia store skeleton in `smart-admin/frontend/src/stores/` — auth store, app store (language, sidebar)
- [ ] T034 Setup Axios API client in `smart-admin/frontend/src/api/client.ts` — base URL, JWT interceptor, 401 redirect, language header

**Checkpoint**: Foundation ready - user story implementation can now begin in parallel

---

## Phase 3: User Story 1 - 用户登录与多语言切换 (Priority: P1) 🎯 MVP

**Goal**: Users can log in with credentials, system displays in zh/en/es, users can switch language at any time

**Independent Test**: Create test user → log in with each of 3 languages → verify all UI elements translate correctly → switch language mid-session without data loss

### Tests for User Story 1 ⚠️

> **NOTE: Write these tests FIRST, ensure they FAIL before implementation (Red-Green-Refactor)**

- [ ] T034 [P] [US1] Unit test for JWT encode/decode in `smart-admin/backend/tests/unit/test_jwt.py`
- [ ] T035 [P] [US1] Unit test for password hashing in `smart-admin/backend/tests/unit/test_password.py`
- [ ] T036 [P] [US1] Integration test for POST /auth/login (success, bad password, locked account) in `smart-admin/backend/tests/integration/test_auth.py`
- [ ] T037 [P] [US1] Integration test for GET /auth/me (returns user+roles+menus) in `smart-admin/backend/tests/integration/test_auth.py`
- [ ] T038 [P] [US1] Integration test for PUT /auth/change-password (success, weak password, wrong old) in `smart-admin/backend/tests/integration/test_auth.py`
- [ ] T039 [P] [US1] Frontend component test for Login page (language switch, form validation) in `smart-admin/frontend/tests/Login.spec.ts`

### Implementation for User Story 1

- [ ] T040 [P] [US1] Create Pydantic schemas for auth in `smart-admin/backend/app/schemas/auth.py` — LoginRequest, LoginResponse, MeResponse, ChangePasswordRequest
- [ ] T041 [US1] Implement AuthService in `smart-admin/backend/app/services/auth_service.py` — login (verify password, check lockout, return JWT), get_current_user, change_password
- [ ] T042 [US1] Create auth API routes in `smart-admin/backend/app/api/auth.py` — POST /auth/login, POST /auth/logout, GET /auth/me, PUT /auth/change-password
- [ ] T043 [P] [US1] Create Vue I18n translation files for login page in `smart-admin/frontend/src/i18n/zh-CN.json`, `en.json`, `es.json` — login, username, password, language labels
- [ ] T044 [US1] Create Login page component in `smart-admin/frontend/src/views/login/LoginPage.vue` — username/password form, language selector dropdown, login button, error display
- [ ] T045 [US1] Implement language switch in app header in `smart-admin/frontend/src/components/LangSwitcher.vue` — zh-CN / English / Español dropdown, persists to Pinia + localStorage
- [ ] T046 [US1] Implement forced password change page in `smart-admin/frontend/src/views/login/ChangePasswordPage.vue` — shown when must_change_pwd=1, validates complexity
- [ ] T047 [US1] Wire auth store in `smart-admin/frontend/src/stores/auth.ts` — login/logout actions, token storage, user state, mustChangePwd flag

**Checkpoint**: User Story 1 fully functional — login + language switch works independently

---

## Phase 4: User Story 2 - 角色与权限管理 (Priority: P1)

**Goal**: Super admin can create/edit/delete roles, assign menu+action permissions to roles, assign roles to users; RBAC enforced on every request

**Independent Test**: Create "Inspector" role with device view+edit permissions → assign to test user → login as test user → verify only authorized menus/buttons visible

### Tests for User Story 2 ⚠️

- [ ] T048 [P] [US2] Unit test for RBAC dependency permission check in `smart-admin/backend/tests/unit/test_rbac.py`
- [ ] T049 [P] [US2] Integration test for CRUD /roles (create, list, update, delete with users check) in `smart-admin/backend/tests/integration/test_roles.py`
- [ ] T050 [P] [US2] Integration test for POST /users (create user, assign roles) in `smart-admin/backend/tests/integration/test_users.py`
- [ ] T051 [P] [US2] Integration test for 403 permission denied on unauthorized endpoint in `smart-admin/backend/tests/integration/test_rbac.py`
- [ ] T052 [P] [US2] Frontend test for role management page in `smart-admin/frontend/tests/Roles.spec.ts`

### Implementation for User Story 2

- [ ] T053 [P] [US2] Create Pydantic schemas for roles in `smart-admin/backend/app/schemas/role.py` — RoleCreate, RoleUpdate, RoleResponse, RoleListResponse
- [ ] T054 [US2] Implement RoleService in `smart-admin/backend/app/services/role_service.py` — create, update, delete (check users), list, assign menu permissions
- [ ] T055 [US2] Create role API routes in `smart-admin/backend/app/api/roles.py` — GET/POST /roles, PUT/DELETE /roles/{id}, PUT /roles/{id}/permissions
- [ ] T056 [P] [US2] Create Pydantic schemas for users in `smart-admin/backend/app/schemas/user.py` — UserCreate, UserUpdate, UserResponse, UserListResponse, UserUnlock
- [ ] T057 [US2] Implement UserService in `smart-admin/backend/app/services/user_service.py` — create user (with orgs+roles), list users (paginated, filter by org), edit, unlock
- [ ] T058 [US2] Create user API routes in `smart-admin/backend/app/api/users.py` — GET/POST /users, PUT /users/{id}, PUT /users/{id}/unlock
- [ ] T059 [US2] Create Role management page in `smart-admin/frontend/src/views/system/RoleList.vue` — table with search, create/edit dialog, delete with user-count warning
- [ ] T060 [US2] Create Role permission assignment component in `smart-admin/frontend/src/views/system/RolePermissions.vue` — menu tree with action checkboxes per menu node
- [ ] T061 [US2] Create User management page in `smart-admin/frontend/src/views/system/UserList.vue` — table with search/filter, create/edit dialog (org multi-select, role multi-select)

**Checkpoint**: RBAC fully functional — roles, users, permission enforcement all working

---

## Phase 5: User Story 3 - 菜单管理 (Priority: P1)

**Goal**: Super admin can manage menu tree (add/edit/delete nodes), configure trilingual names, icons, routes; menu changes instantly reflect in role permissions

**Independent Test**: Add "Report Management" menu in 3 languages → verify appears in role permission config → verify appears in user sidebar after role assignment

### Tests for User Story 3 ⚠️

- [ ] T062 [P] [US3] Integration test for CRUD /menus (create, update nested, delete, tree structure) in `smart-admin/backend/tests/integration/test_menus.py`
- [ ] T063 [P] [US3] Integration test for menu toggle (disable parent → children hidden) in `smart-admin/backend/tests/integration/test_menus.py`
- [ ] T064 [P] [US3] Frontend test for menu management tree page in `smart-admin/frontend/tests/Menus.spec.ts`

### Implementation for User Story 3

- [ ] T065 [P] [US3] Create Pydantic schemas for menus in `smart-admin/backend/app/schemas/menu.py` — MenuCreate, MenuUpdate, MenuResponse (tree), MenuToggleRequest
- [ ] T066 [US3] Implement MenuService in `smart-admin/backend/app/services/menu_service.py` — create, update, delete, build tree, toggle (recursive children), get user menus
- [ ] T067 [US3] Create menu API routes in `smart-admin/backend/app/api/menus.py` — GET /menus (tree), POST /menus, PUT /menus/{id}, PUT /menus/{id}/toggle
- [ ] T068 [US3] Create Menu management page in `smart-admin/frontend/src/views/system/MenuList.vue` — tree table, add/edit dialog with trilingual name fields, icon picker, route path, sort
- [ ] T069 [US3] Implement dynamic sidebar menu in `smart-admin/frontend/src/components/SidebarMenu.vue` — renders tree from user's menu permissions, highlights active route, respects language

**Checkpoint**: Menu management complete — tree CRUD, trilingual, dynamic sidebar rendering all working

---

## Phase 6: User Story 4 - 组织架构管理 (Priority: P1)

**Goal**: Admin can manage organization tree (add/edit/delete), devices and users belong to orgs; org-scoped data visibility enforced

**Independent Test**: Create 3-level org tree → assign devices to different orgs → verify org admin only sees their org's data

### Tests for User Story 4 ⚠️

- [ ] T070 [P] [US4] Integration test for CRUD /organizations (create, tree query, delete with children check) in `smart-admin/backend/tests/integration/test_organizations.py`
- [ ] T071 [P] [US4] Integration test for org data isolation (org admin can only see own org data) in `smart-admin/backend/tests/integration/test_org_isolation.py`
- [ ] T072 [P] [US4] Frontend test for organization tree page in `smart-admin/frontend/tests/Organizations.spec.ts`

### Implementation for User Story 4

- [ ] T073 [P] [US4] Create Pydantic schemas for organizations in `smart-admin/backend/app/schemas/organization.py` — OrgCreate, OrgUpdate, OrgResponse (tree node), OrgTreeResponse
- [ ] T074 [US4] Implement OrganizationService in `smart-admin/backend/app/services/organization_service.py` — create, update, delete (validate no children/devices), build tree, get by user
- [ ] T075 [US4] Create organization API routes in `smart-admin/backend/app/api/organizations.py` — GET /organizations (tree), POST /organizations, PUT /organizations/{id}, DELETE /organizations/{id}
- [ ] T076 [US4] Create Organization tree page in `smart-admin/frontend/src/views/system/OrganizationList.vue` — tree view, add/edit dialog (parent selector, name, code), delete with validation

**Checkpoint**: Organization management complete — tree CRUD, data isolation, delete validation

---

## Phase 7: User Story 5 - 设备管理 (Priority: P2)

**Goal**: Users can view and edit devices from the old `ne` table, filter by organization and keyword, track organization change history

**Independent Test**: View device list filtered by org → edit device name/model → verify change reflected → check change log

### Tests for User Story 5 ⚠️

- [ ] T077 [P] [US5] Integration test for GET /devices (list, filter by org, filter by keyword, pagination) in `smart-admin/backend/tests/integration/test_devices.py`
- [ ] T078 [P] [US5] Integration test for PUT /devices/{id} (update fields, org change logs) in `smart-admin/backend/tests/integration/test_devices.py`
- [ ] T079 [P] [US5] Frontend test for device list/editor page in `smart-admin/frontend/tests/Devices.spec.ts`

### Implementation for User Story 5

- [ ] T080 [P] [US5] Create Pydantic schemas for devices in `smart-admin/backend/app/schemas/device.py` — DeviceResponse, DeviceUpdateRequest, DeviceListResponse, ChangeLogResponse
- [ ] T081 [US5] Implement DeviceService in `smart-admin/backend/app/services/device_service.py` — list (org-scoped via hierarchy filter, keyword search), get by id, update (log org change to sa_device_change_log), get change logs
- [ ] T082 [US5] Implement read-only mapper for `ne` table queries in `smart-admin/backend/app/services/device_service.py` — SQLAlchemy select with hierarchy LIKE filter
- [ ] T083 [US5] Create device API routes in `smart-admin/backend/app/api/devices.py` — GET /devices, PUT /devices/{id}, GET /devices/{id}/change-logs
- [ ] T084 [US5] Create Device list page in `smart-admin/frontend/src/views/device/DeviceList.vue` — table with org tree filter, keyword search, pagination
- [ ] T085 [US5] Create Device edit dialog in `smart-admin/frontend/src/views/device/DeviceEdit.vue` — edit name, model, organization assignment
- [ ] T086 [US5] Create Device change log component in `smart-admin/frontend/src/views/device/DeviceChangeLog.vue` — timeline of organization assignment changes

**Checkpoint**: Device management complete — list with org-scoped filtering, editing, change log

---

## Phase 8: User Story 6 - 检测报告查看 (Priority: P2)

**Goal**: Users can view inspection reports from old system tables, filter by device/org/time range, view report details with item scores

**Independent Test**: Navigate to report list → filter by org and time range → click report → verify detail page shows all items with values and scores

### Tests for User Story 6 ⚠️

- [ ] T087 [P] [US6] Integration test for GET /reports (list, filter by device/org/date) in `smart-admin/backend/tests/integration/test_reports.py`
- [ ] T088 [P] [US6] Integration test for GET /reports/{id} (detail with items and scores) in `smart-admin/backend/tests/integration/test_reports.py`
- [ ] T089 [P] [US6] Integration test for org-scoped report isolation in `smart-admin/backend/tests/integration/test_reports.py`
- [ ] T090 [P] [US6] Frontend test for report list/detail page in `smart-admin/frontend/tests/Reports.spec.ts`

### Implementation for User Story 6

- [ ] T091 [P] [US6] Create Pydantic schemas for reports in `smart-admin/backend/app/schemas/report.py` — ReportListResponse, ReportDetailResponse, ReportItemResponse
- [ ] T092 [US6] Implement ReportService in `smart-admin/backend/app/services/report_service.py` — list (org-scoped, filter by device/date), get detail with inspection items and scores, query old tables (ne_reportver, inspect_target, v_car or underlying tables)
- [ ] T093 [US6] Create report API routes in `smart-admin/backend/app/api/reports.py` — GET /reports, GET /reports/{id}
- [ ] T094 [US6] Create Report list page in `smart-admin/frontend/src/views/report/ReportList.vue` — table with device filter, org filter, date range picker, score column
- [ ] T095 [US6] Create Report detail page in `smart-admin/frontend/src/views/report/ReportDetail.vue` — report header info, inspection items table (name, value, score), total score display

**Checkpoint**: Report viewing complete — org-scoped list, detail with scores

---

## Phase 9: User Story 7 - 数据统计看板 (Priority: P3)

**Goal**: Dashboard shows device count and detection statistics, org-scoped visibility, time range filtering, click-through to detail pages

**Independent Test**: Login as org admin → verify dashboard shows only that org's data → switch time range → verify charts update → click device count card → verify navigates to device list

### Tests for User Story 7 ⚠️

- [ ] T096 [P] [US7] Integration test for GET /dashboard/device-summary (org-scoped, period filtering) in `smart-admin/backend/tests/integration/test_dashboard.py`
- [ ] T097 [P] [US7] Integration test for GET /dashboard/detection-summary (avg score, trend, org isolation) in `smart-admin/backend/tests/integration/test_dashboard.py`
- [ ] T098 [P] [US7] Frontend test for dashboard page in `smart-admin/frontend/tests/Dashboard.spec.ts`

### Implementation for User Story 7

- [ ] T099 [P] [US7] Create Pydantic schemas for dashboard in `smart-admin/backend/app/schemas/dashboard.py` — DeviceSummaryResponse, DetectionSummaryResponse
- [ ] T100 [US7] Implement DashboardService in `smart-admin/backend/app/services/dashboard_service.py` — aggregate device counts by org, aggregate detection stats (total, avg score, trend), org-scoped filtering, period grouping (daily/weekly/monthly)
- [ ] T101 [US7] Create dashboard API routes in `smart-admin/backend/app/api/dashboard.py` — GET /dashboard/device-summary, GET /dashboard/detection-summary
- [ ] T102 [US7] Create Dashboard page in `smart-admin/frontend/src/views/dashboard/DashboardPage.vue` — stat cards (device count, inspection count, avg score), trend chart (line/bar), org selector, period selector
- [ ] T103 [US7] Implement click-through from dashboard cards in `smart-admin/frontend/src/views/dashboard/DashboardPage.vue` — device count card → DeviceList with org filter, inspection count card → ReportList with date filter

**Checkpoint**: Dashboard complete — org-scoped stats, time range filtering, click-through navigation

---

## Phase 10: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories

- [ ] T104 [P] Add frontend i18n keys for all pages (login errors, form labels, empty states) in `smart-admin/frontend/src/i18n/zh-CN.json`, `en.json`, `es.json`
- [ ] T105 [P] Add backend validation i18n messages in `smart-admin/backend/app/i18n/messages.po` — zh-CN, en, es error messages
- [ ] T106 Implement seed data menu tree (all default menus with trilingual names) in `smart-admin/backend/sql/seed-sa.sql`
- [ ] T107 [P] Add loading/empty/error states to all list pages in `smart-admin/frontend/src/components/` — LoadingSpinner, EmptyState, ErrorAlert shared components
- [ ] T108 Code review pass: verify PEP 8 compliance, docstrings on all public functions, max 30-line functions
- [ ] T109 Run full integration test suite (`pytest -v smart-admin/backend/tests/`) — all 15+ integration tests pass
- [ ] T110 Run frontend test suite (`npm run test`) — all component tests pass
- [ ] T111 Run quickstart.md smoke test — create admin, login, switch language, create role, assign permission, view devices, view reports, view dashboard
- [ ] T112 [P] Run performance benchmarks: device list 10k rows <2s (SC-004), report detail 50 items <2s (SC-005), dashboard 100k records <3s (SC-006) — document results in `smart-admin/backend/tests/benchmarks/`

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies - can start immediately
- **Foundational (Phase 2)**: Depends on Phase 1 — BLOCKS all user stories
- **US1 - Login & i18n (Phase 3)**: Depends on Phase 2 — P1 stories (US1-US4) can proceed in parallel after Phase 2
- **US2 - RBAC (Phase 4)**: Depends on Phase 2 — independent of US1 (can run in parallel)
- **US3 - Menus (Phase 5)**: Depends on Phase 2 — independent of US1/US2 (can run in parallel)
- **US4 - Organizations (Phase 6)**: Depends on Phase 2 — independent of US1-US3 (can run in parallel)
- **US5 - Devices (Phase 7)**: Depends on US4 (org model needed for hierarchy filtering)
- **US6 - Reports (Phase 8)**: Depends on US4, US5 (org + device data needed)
- **US7 - Dashboard (Phase 9)**: Depends on US5, US6 (device + report data needed for aggregation)
- **Polish (Phase 10)**: Depends on all desired user stories being complete

### User Story Dependencies

```
Phase 2 (Foundational)
    ├── US1 (Login/i18n) ─────────── independent ───┐
    ├── US2 (RBAC) ────────────────── independent ───┤
    ├── US3 (Menus) ───────────────── independent ───┤
    ├── US4 (Orgs) ────────────────── independent ───┤  P1 stories: all parallel
    │                                                  │
    ├── US5 (Devices) ─── requires US4 ───────────────┤
    │   └── US6 (Reports) ─── requires US4, US5 ──────┤  P2 stories: sequential on orgs
    │       └── US7 (Dashboard) ─── requires US5, US6 ─┘  P3: last
    │
    └── Polish (Phase 10)
```

### Within Each User Story

- Tests MUST be written FIRST and confirmed to FAIL before implementation (TDD Red-Green-Refactor)
- Schemas before services
- Services before API routes
- API routes before frontend pages
- Core implementation before edge cases

### Parallel Opportunities

- All Setup tasks marked [P] can run in parallel (T002-T005)
- All Foundational model tasks marked [P] can run in parallel (T010-T013, T015-T020)
- All test tasks within a story marked [P] can run in parallel
- P1 user stories (US1-US4) can all start in parallel after Phase 2
- Different team members can work on different user stories simultaneously

---

## Parallel Example: Phase 2 Foundational

```bash
# Launch all old-table read-only models together:
Task: "Create read-only model for ne table in smart-admin/backend/app/models/old/ne.py"
Task: "Create read-only model for company table in smart-admin/backend/app/models/old/company.py"
Task: "Create read-only model for inspect_target in .../models/old/inspect_target.py"
Task: "Create read-only model for ne_reportver/ne_type in .../models/old/ne_reportver.py"

# Launch all new-table ORM models together:
Task: "Create ORM model for sa_user in .../models/new/sa_user.py"
Task: "Create ORM model for sa_role in .../models/new/sa_role.py"
Task: "Create ORM model for sa_menu in .../models/new/sa_menu.py"
Task: "Create ORM models for junction tables in .../models/new/sa_junctions.py"
Task: "Create ORM model for sa_organization in .../models/new/sa_organization.py"
Task: "Create ORM model for sa_device_change_log in .../models/new/sa_device_change_log.py"
```

---

## Implementation Strategy

### MVP First (US1 Only)

1. Complete Phase 1: Setup
2. Complete Phase 2: Foundational (CRITICAL - blocks all stories)
3. Complete Phase 3: User Story 1 (Login + i18n)
4. **STOP and VALIDATE**: Test login with all 3 languages independently
5. Deploy/demo if ready

### Incremental Delivery

1. Setup + Foundational → Foundation ready
2. Add US1 (Login/i18n) → Test independently → Demo (login works!)
3. Add US2 (RBAC) → Test independently → Demo (permissions work!)
4. Add US3 (Menus) → Test independently → Demo (menu mgmt works!)
5. Add US4 (Orgs) → Test independently → Demo (org tree works!)
6. Add US5 (Devices) → Test independently → Demo (device mgmt works!)
7. Add US6 (Reports) → Test independently → Demo (report viewing works!)
8. Add US7 (Dashboard) → Test independently → Demo (dashboard complete!)
9. Polish → Full system integration test

### Parallel Team Strategy

With 3 developers after Phase 2 completion:
- Developer A: US1 (Login/i18n) + US5 (Devices)
- Developer B: US2 (RBAC) + US3 (Menus)
- Developer C: US4 (Orgs) + US6 (Reports)
- All converge on US7 (Dashboard) + Polish

---

## Notes

- [P] tasks = different files, no dependencies
- [Story] label maps task to specific user story for traceability
- Each user story should be independently completable and testable
- Verify tests FAIL before implementing (TDD Red-Green-Refactor)
- Commit after each task or logical group
- Stop at any checkpoint to validate story independently
- Old tables (`ne`, `company`, `inspect_target`, etc.) are read-only — never generate DDL changes for them
