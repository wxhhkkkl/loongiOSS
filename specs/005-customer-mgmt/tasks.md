# Tasks: Customer Management

**Input**: Design documents from `specs/005-customer-mgmt/`
**Prerequisites**: plan.md (required), spec.md (required), research.md, data-model.md, contracts/api.md, quickstart.md

**Tests**: Tests are MANDATORY per the TDD principle in the project constitution. Every user story MUST include test tasks that are written FIRST and verified to FAIL before implementation begins (Red-Green-Refactor cycle).

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3)
- Include exact file paths in descriptions

## Path Conventions

- **Backend**: `smart-admin/backend/app/`, `smart-admin/backend/tests/`
- **Frontend**: `smart-admin/frontend/src/`

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Scaffolding new files — no existing behavior changed. DEPT_ID already configured in 004.

- [x] T001 Create customer table reflection model (import-time reflection from sync_engine, None fallback on NoSuchTableError) in `smart-admin/backend/app/models/old/customer.py`
- [x] T002 [P] Create customer response schema CustomerListResponse (customer_id, name, mobile, age, sex, latest_inspect_date, report_count) in `smart-admin/backend/app/schemas/customer.py`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure shared by all user stories

**⚠️ CRITICAL**: No user story work can begin until this phase is complete

- [x] T003 Create frontend API module with typed functions (getCustomers with CustomerListParams) and TypeScript interfaces (CustomerRecord, CustomerListParams) in `smart-admin/frontend/src/api/customers.ts`
- [x] T004 [P] Add i18n keys for customer module: customerMgmt (menu), customerId, customerName, mobile, age, sex, latestInspectDate, reportCount, customerPageTitle, noCustomers, startDate, endDate, noAuthOrg, customerUnavailable in `smart-admin/frontend/src/i18n/zh-CN.json`, `smart-admin/frontend/src/i18n/en.json`, `smart-admin/frontend/src/i18n/es.json`
- [x] T005 Add /customer/list route and "客户管理" menu route in `smart-admin/frontend/src/router/index.ts`

**Checkpoint**: Foundation ready — user story implementation can now begin

---

## Phase 3: User Story 1 - View customers with data scope enforcement (Priority: P1) 🎯 MVP

**Goal**: Customer list page with left-side org tree + right-side customer table; customers deduplicated; each row shows aggregated report count and latest inspection date; only customers from devices within user's RBAC scope shown

**Independent Test**: Login as admin → see all customers with reports (dept_id=225671) → login as limited user → see only customers from authorized org devices

### Tests for User Story 1 (MANDATORY per TDD) ⚠️

- [x] T006 [P] [US1] Write unit tests for list_customers() service: inspect_base dept_id filter, customer dedup (GROUP BY), RBAC bridging (device_id → sa_device_org → authorized orgs), admin sees all within dept_id, limited user sees subset, empty scope → empty, pagination in `smart-admin/backend/tests/unit/test_customer_service.py`
- [x] T007 [P] [US1] Write integration tests for GET /customers: auth required → 401; admin returns paginated customers with expected fields; limited user → authorized subset; inspect_base unavailable → 503 in `smart-admin/backend/tests/api/test_customers.py`

### Implementation for User Story 1

- [x] T008 [US1] Implement list_customers() service: Subquery inspect_base with dept_id filter + RBAC org filter → GROUP BY customer_id → aggregate MAX(inspect_date) AS latest_inspect_date + COUNT(*) AS report_count → JOIN customer table → paginate + sort by latest_inspect_date DESC in `smart-admin/backend/app/services/customer_service.py`
- [x] T009 [US1] Create GET /customers endpoint: Wire list_customers() with page/page_size; add check_permission dependency; map rows to CustomerListResponse; verify T006/T007 tests pass in `smart-admin/backend/app/api/customers.py`
- [x] T010 [P] [US1] Create CustomerList.vue: Two-column layout (el-aside 240px + el-main); OrgTreePanel on left; el-table on right with columns (customer_id, name, mobile, age, sex, latest_inspect_date, report_count); el-pagination; loading/empty states in `smart-admin/frontend/src/views/customer/CustomerList.vue`
- [x] T011 [US1] Wire org tree → customer list: On OrgTreePanel node-click → set selected org_id → call getCustomers({org_id, page:1}) → refresh table; fetch org tree on mount; initial load with no org → all in user scope in `smart-admin/frontend/src/views/customer/CustomerList.vue`
- [x] T012 [US1] Add empty/error states: inspect_base/customer unavailable → error alert with retry; no customers in scope → empty state message; loading skeleton in both backend (`customer_service.py`) and frontend (`CustomerList.vue`)
- [x] T013 [US1] Register customers router in main FastAPI app in `smart-admin/backend/app/main.py`

**Checkpoint**: Customer list with org tree and RBAC data scope working

---

## Phase 4: User Story 2 - Filter by organization tree and time range (Priority: P2)

**Goal**: Org tree click filters customers by org (downward cascade); date range picker filters by latest_inspect_date; AND logic combined

**Independent Test**: Click org → list filters; select date range → list filters; combine both → AND applied; clear → returns to default scope

### Tests for User Story 2 (MANDATORY per TDD) ⚠️

- [x] T014 [P] [US2] Write unit tests for filter logic: org_id → expands to descendants → filters inspect_base device_ids; start_date/end_date applied to latest_inspect_date; combined AND; null params → no filter applied in `smart-admin/backend/tests/unit/test_customer_service.py`
- [x] T015 [P] [US2] Write integration tests: GET /customers?org_id=X → org-filtered customers; ?start_date=A&end_date=B → date-filtered; combined → AND logic; filter + pagination → correct page in `smart-admin/backend/tests/api/test_customers.py`

### Implementation for User Story 2

- [x] T016 [US2] Add filter logic to list_customers(): org_id → get_org_descendants → filter inspect_base.device_id via sa_device_org; start_date/end_date → HAVING latest_inspect_date BETWEEN; verify T014/T015 tests pass in `smart-admin/backend/app/services/customer_service.py`
- [x] T017 [US2] Update GET /customers: Accept org_id, start_date, end_date query params; validate date format YYYY-MM-DD in `smart-admin/backend/app/api/customers.py`
- [x] T018 [US2] Add filter toolbar to CustomerList.vue: Date range picker (el-date-picker type="daterange"), "查询" + "重置" buttons; org badge showing selected org name; all filters emit to fetchList in `smart-admin/frontend/src/views/customer/CustomerList.vue`
- [x] T019 [US2] Validate US2: Org filter works; date filter works; combined AND; reset clears all; verify quickstart steps 4-5

**Checkpoint**: Full customer list with org + date filters

---

## Phase 5: User Story 3 - Data privacy protection (Priority: P3)

**Goal**: Mobile masked as "138****5678", name masked as "张*" in all API responses; reuse existing utils/pii.py

**Independent Test**: Query API → verify mobile/show pattern, name/show first-char pattern; null/empty handled; no raw PII in response

### Tests for User Story 3 (MANDATORY per TDD) ⚠️

- [x] T020 [P] [US3] Write integration tests for PII masking in customer API: GET /customers → all records have masked mobile (pattern /^\d{3}\*{4}\d{4}$/ or null) and masked name (first char, rest *); verify no raw DB values in response in `smart-admin/backend/tests/api/test_customers.py`

### Implementation for User Story 3

- [x] T021 [US3] Integrate PII masking into customer_service.py: Import mask_phone/mask_name from utils.pii; apply in _row_to_dict() to mobile and name fields; verify T020 test passes in `smart-admin/backend/app/services/customer_service.py`
- [x] T022 [US3] Validate US3: Known phone → "138****5678"; known name → "张*"; null → null; all endpoints masked; verify quickstart steps 6-7 + 11

**Checkpoint**: All three user stories working — customer list with filters and PII masking

---

## Phase 6: Polish & Cross-Cutting Concerns

- [x] T023 Code cleanup: Verify service methods ≤30 lines; Chinese comments on RBAC bridging, customer dedup, PII masking; verify DEPT_ID from settings; no hardcoded values in `smart-admin/backend/app/services/customer_service.py`
- [x] T024 Security hardening: Verify data scope cannot be bypassed (non-admin cannot see customers outside authorized orgs); DEPT_ID always applied; wire check_permission on API endpoints in `smart-admin/backend/app/api/customers.py`
- [x] T025 Run backend test suite: `pytest smart-admin/backend/tests/ -v` → all tests pass
- [x] T026 [P] Run quickstart.md validation: Execute all 11 verification steps end-to-end

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies
- **Foundational (Phase 2)**: Depends on Setup — BLOCKS all user stories
- **User Stories (Phases 3-5)**: All depend on Foundational
  - US1: Independent. MVP deliverable.
  - US2: Depends on US1 backend (extends customer_service.py and CustomerList.vue)
  - US3: Can start after Foundational — PII masking reuses existing utils, independent of US1
- **Polish (Phase 6)**: Depends on all stories complete

### Parallel Opportunities

- T001 ∥ T002 (Phase 1)
- T003 ∥ T004 (Phase 2)
- T006 ∥ T007, T014 ∥ T015 (test pairs within stories)
- T010 ∥ T012 (frontend components can run together)
- US3 can start in parallel with US1 backend work

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Phase 1: Setup (T001-T002)
2. Phase 2: Foundational (T003-T005)
3. Phase 3: US1 (T006-T013)
4. **STOP and VALIDATE** — customer list with org tree and RBAC working

### Incremental Delivery

1. MVP: US1 → org-filtered customer list
2. US2 → add date/time filters
3. US3 → PII masking on all responses
4. Polish → security hardening + tests pass

---

## Notes

- [P] tasks = different files, no dependencies
- `customer` and `inspect_base` tables STRICTLY READ-ONLY
- PII masking reuses `smart-admin/backend/app/utils/pii.py` (already created in 004)
- DEPT_ID config reuses `smart-admin/backend/app/config.py` (already set in 004)
- OrgTreePanel component reused from `smart-admin/frontend/src/components/OrgTreePanel.vue`
- `getOrganizationsTree()` reused from `smart-admin/frontend/src/api/devices.ts`
