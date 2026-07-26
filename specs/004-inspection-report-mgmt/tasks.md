# Tasks: Inspection Report Management

**Input**: Design documents from `specs/004-inspection-report-mgmt/`
**Prerequisites**: plan.md (required), spec.md (required), research.md, data-model.md, contracts/api.md, quickstart.md

**Tests**: Tests are MANDATORY per the TDD principle in the project constitution. Every user story MUST include test tasks that are written FIRST and verified to FAIL before implementation begins (Red-Green-Refactor cycle).

**Organization**: Tasks are grouped by user story to enable independent implementation and testing of each story.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files, no dependencies)
- **[Story]**: Which user story this task belongs to (e.g., US1, US2, US3, US4)
- Include exact file paths in descriptions

## Path Conventions

- **Backend**: `smart-admin/backend/app/`, `smart-admin/backend/tests/`
- **Frontend**: `smart-admin/frontend/src/`

---

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: Environment configuration and new file scaffolding — no existing behavior changed

- [x] T001 Add DEPT_ID (default "225671") and REPORT_BASE_URL (default "https://kj101.jiankangzhan.com/common.html") to Settings class in `smart-admin/backend/app/config.py`
- [x] T002 [P] Create inspect_base table reflection model (import-time reflection from sync_engine, None fallback on NoSuchTableError) in `smart-admin/backend/app/models/old/inspect_base.py`
- [x] T003 [P] Create PII masking utility functions mask_phone() and mask_name() in `smart-admin/backend/app/utils/pii.py` (also create the utils package with `smart-admin/backend/app/utils/__init__.py`)

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure that MUST be complete before ANY user story can be implemented

**⚠️ CRITICAL**: No user story work can begin until this phase is complete

- [x] T004 Rewrite report schemas: ReportListResponse (report_id, report_code, customer_id, device_sn, device_name, inspect_date, total_score, status, status_text, mobile, name, report_url), ReportDetailResponse (same + empty items list) in `smart-admin/backend/app/schemas/report.py`
- [x] T005 [P] Create frontend API module with typed functions (getReports with ReportListParams, getReportDetail) and TypeScript interfaces (ReportRecord, ReportListParams, ReportListResponse) in `smart-admin/frontend/src/api/reports.ts`
- [x] T006 [P] Add i18n keys for report module: inspectionReport (menu), reportId, deviceSn, deviceName, inspectDate, totalScore, reportStatus, mobile, name, view, valid, invalid, noAuthOrg, reportUnavailable, reportPageTitle, snPlaceholder, startDate, endDate, allOrgs in `smart-admin/frontend/src/i18n/zh-CN.json`, `smart-admin/frontend/src/i18n/en.json`, `smart-admin/frontend/src/i18n/es.json`

**Checkpoint**: Foundation ready — user story implementation can now begin in parallel

---

## Phase 3: User Story 1 - View inspection reports with data scope enforcement (Priority: P1) 🎯 MVP

**Goal**: Report list page with left-side org tree + right-side report table; users see only reports from devices within their role's authorized org scope; global dept_id=225671 filter always applied

**Independent Test**: Login as user with limited org scope → navigate to report page → verify report list shows only reports from devices in authorized orgs → login as admin → verify all reports (filtered by dept_id) are visible → user with no authorized orgs → empty list with message

### Tests for User Story 1 (MANDATORY per TDD) ⚠️

> **NOTE: Write these tests FIRST, ensure they FAIL before implementation (Red-Green-Refactor)**

- [x] T007 [P] [US1] Write unit tests for list_reports() service: dept_id filter always applied, RBAC bridging (inspect_base.device_id → ne → sa_device_org.org_id → intersect with user authorized orgs), admin (user_id=1) sees all reports within dept_id, user with limited org scope sees only authorized reports, empty org scope → empty results, pagination in `smart-admin/backend/tests/unit/test_report_service.py`
- [x] T008 [P] [US1] Write integration tests for GET /reports: with valid auth → returns paginated reports with all expected fields; admin → all reports within dept_id; limited user → only authorized org reports; unauthenticated → 401; inspect_base table unavailable → 503 in `smart-admin/backend/tests/api/test_reports.py`

### Implementation for User Story 1

- [x] T009 [US1] Rewrite list_reports() service: Query inspect_base_table JOIN ne ON inspect_base.device_id = ne.ne_id; apply global dept_id = settings.DEPT_ID filter; get user authorized orgs via org_filter → build device_org subquery (SELECT device_id FROM sa_device_org WHERE org_id IN authorized_orgs) → apply RBAC filter; apply pagination; return records with total count in `smart-admin/backend/app/services/report_service.py`
- [x] T010 [US1] Rewrite GET /reports endpoint: Wire list_reports() service with page/page_size parameters; add get_current_user dependency for RBAC; map raw dict rows to ReportListResponse schema; verify T007/T008 tests pass in `smart-admin/backend/app/api/reports.py`
- [x] T011 [P] [US1] Rewrite ReportList.vue: Two-column layout (el-aside 240px left + el-main right); left panel renders OrgTreePanel with @node-click; right panel renders page title, filter toolbar placeholder (for US2), el-table with columns (report_id, device_sn, device_name, inspect_date, total_score, status_text, mobile, name, actions placeholder for US4), el-pagination (layout="prev, pager, next", background); loading state via v-loading; empty state when no data in `smart-admin/frontend/src/views/report/ReportList.vue`
- [x] T012 [US1] Wire org tree → report list: On OrgTreePanel node-click event → set selected org_id → call getReports({org_id, page:1}) → refresh table; initial load with no org selected shows all reports in user scope; fetch org tree on mount via existing getOrganizationsTree() in `smart-admin/frontend/src/views/report/ReportList.vue`
- [x] T013a [P] [US1] Add backend empty/error states: inspect_base table unavailable → 503 with "检测报告数据暂不可用" message; no reports match data scope → empty list with total=0; null device_id or missing ne join → skip row gracefully in `smart-admin/backend/app/services/report_service.py`
- [x] T013b [P] [US1] Add frontend empty/error states: Empty org tree → "暂无可用组织" message; inspect_base unavailable → "检测报告数据暂不可用" with retry button; no reports in scope → "暂无检测报告数据" empty table state; loading skeleton during API calls in `smart-admin/frontend/src/views/report/ReportList.vue`
- [ ] T014 [US1] Run quickstart validation steps 1-3 + 10-11: Verify org tree displays, report list shows with data scope, admin sees all, limited user sees subset, no-org user sees empty state

**Checkpoint**: User Story 1 fully functional — report list with org tree and correct data scope enforcement

---

## Phase 4: User Story 2 - Filter reports by organization tree, time range, and device SN (Priority: P2)

**Goal**: Filter controls on report page — clicking org tree node filters by org (downward cascade), date range picker filters by inspect_date, SN input filters by partial/full SN match; all filters combine with AND logic

**Independent Test**: Click org node → report list filters by that org + descendants; select date range → list filters by date; type partial SN → list filters by SN match; combine all three → AND logic applied; clear filters → returns to default scope

### Tests for User Story 2 (MANDATORY per TDD) ⚠️

- [x] T015 [P] [US2] Write unit tests for filter logic in list_reports(): org_id filter expands to org + all descendants; start_date/end_date applied as BETWEEN on inspect_date; sn filter applied as LIKE '%sn%' on sn_num; combined filters use AND; no filters → all within data scope; invalid org_id → empty results; null/empty sn → no SN filter applied in `smart-admin/backend/tests/unit/test_report_service.py`
- [x] T016 [P] [US2] Write integration tests for GET /reports with filters: ?org_id=X → returns only reports for devices under org X + descendants; ?start_date=A&end_date=B → date range filter; ?sn=ABC → reports with matching SN; combined params → AND logic; filter + pagination → correct page within filtered set in `smart-admin/backend/tests/api/test_reports.py`

### Implementation for User Story 2

- [x] T017 [US2] Add filter parameter handling to list_reports(): Accept org_id → load org tree → collect org_id + all descendant org_ids → map to device_ids via sa_device_org → add WHERE device_id IN filter; accept start_date/end_date → add WHERE inspect_date BETWEEN filter; accept sn → add WHERE sn_num LIKE filter; all filters AND-combined; verify T015/T016 tests pass in `smart-admin/backend/app/services/report_service.py`
- [x] T018 [US2] Update GET /reports endpoint: Pass org_id, start_date, end_date, sn query params to enhanced service; add parameter validation (date format YYYY-MM-DD, sn max 100 chars) in `smart-admin/backend/app/api/reports.py`
- [x] T019 [US2] Add filter toolbar to ReportList.vue: Date range picker (el-date-picker type="daterange" with start_date/end_date), SN search input (el-input with @change or debounced @input), filter action bar with "查询" (search) and "重置" (reset) buttons; all filters emit to fetchList with combined params in `smart-admin/frontend/src/views/report/ReportList.vue`
- [x] T020 [US2] Wire org tree selection to filter: On org node click → update selectedOrgId + selectedOrgName → display org name badge in toolbar → pass org_id to API call; on reset → clear org selection + date range + SN input → refetch all in scope in `smart-admin/frontend/src/views/report/ReportList.vue`
- [x] T021 [US2] Validate US2 independently per spec: Single org filter works; date range filter works; SN filter works; combined AND logic verified; clear filters returns to default scope; verify quickstart steps 4-6

**Checkpoint**: User Stories 1 AND 2 both work — full report list with all filters

---

## Phase 5: User Story 3 - Data privacy protection for personal information (Priority: P3)

**Goal**: Mobile phone numbers masked as "138****5678" (first 3 + last 4, middle masked) and names masked as "张*" (first char only) in ALL API responses; masking applied at server/data layer — frontend never receives raw values

**Independent Test**: Query API directly → verify mobile field shows "138****5678" format → verify name field shows "张*" format → check null/empty values handled gracefully → verify no raw PII in any API response

### Tests for User Story 3 (MANDATORY per TDD) ⚠️

- [x] T022 [P] [US3] Write unit tests for PII masking functions: mask_phone("13812345678") → "138****5678"; mask_phone("1381234") → "1****" (short); mask_phone(None) → None; mask_phone("") → ""; mask_name("张三") → "张*"; mask_name("Li Xiaoming") → "L*********"; mask_name("A") → "A"; mask_name(None) → None; mask_name("") → "" in `smart-admin/backend/tests/unit/test_pii.py`
- [x] T023 [P] [US3] Write integration tests for PII masking in API: GET /reports → all records have masked mobile (matches pattern /^\d{3}\*{4}\d{4}$/ or null) and masked name (first char visible, rest *); GET /reports/{id} → detail also masked; verify raw DB values never appear in response body in `smart-admin/backend/tests/api/test_reports.py`

### Implementation for User Story 3

- [x] T024 [US3] Integrate PII masking into report_service.py: Apply mask_phone() to mobile field and mask_name() to name field when building response dicts in list_reports() and get_report_detail(); ensure masking runs before data leaves service layer; verify T022/T023 tests pass in `smart-admin/backend/app/services/report_service.py`
- [x] T025 [US3] Validate US3 independently per spec: Test with known phone/name in inspect_base → verify masked in API; null phone → null returned; empty name → empty returned; all endpoints (list + detail) include masking; direct DB query shows raw values (confirming masking is API-layer); verify quickstart steps 7-8 + 12

**Checkpoint**: User Stories 1, 2, AND 3 work — filtered report list with PII masking

---

## Phase 6: User Story 4 - Navigate to report display page (Priority: P4)

**Goal**: Each report row has a "查看" (View) action button that opens the report display URL in a new browser tab; URL constructed server-side from REPORT_BASE_URL + report_code + customer_id; missing report_code/customer_id → user-friendly "报告地址不可用" notification

**Independent Test**: Click "查看" on report with valid data → new tab opens with correct URL; click "查看" on report with missing report_code → notification "报告地址不可用" shown; verify URL pattern matches specification

### Tests for User Story 4 (MANDATORY per TDD) ⚠️

- [x] T026 [P] [US4] Write unit tests for URL construction: build_report_url("KJ104NS...", "13790451") → full URL with all params; build_report_url(None, "123") → None; build_report_url("code", None) → None; build_report_url(None, None) → None; verify middlePage=false and realName=1 always present in `smart-admin/backend/tests/unit/test_report_service.py`
- [x] T027 [P] [US4] Write integration tests for report_url in API response: GET /reports → each record has report_url field matching pattern; record with null report_code → report_url is null; record with null customer_id → report_url is null in `smart-admin/backend/tests/api/test_reports.py`

### Implementation for User Story 4

- [x] T028 [US4] Implement build_report_url() in report_service.py: Accept report_code and customer_id → if either is None/empty return None → construct `f"{settings.REPORT_BASE_URL}?reportId={report_code}&customerId={customer_id}&middlePage=false&realName=1"`; call during response dict construction; verify T026/T027 tests pass in `smart-admin/backend/app/services/report_service.py`
- [x] T029 [US4] Add "查看" action column to ReportList.vue table: Render as clickable el-button (type="primary", size="small", link style) or `<a>` tag; when report_url is non-null → `window.open(report_url, '_blank')`; when report_url is null → `ElMessage.warning('报告地址不可用')` in `smart-admin/frontend/src/views/report/ReportList.vue`
- [x] T030 [US4] Validate US4 independently per spec: Click "查看" on valid report → new tab opens with correct URL params; click "查看" on report with missing code/customer_id → "报告地址不可用" notification; verify button renders as clearly identifiable clickable element; verify quickstart step 9

**Checkpoint**: All four user stories independently functional — complete inspection report management feature

---

## Phase 7: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories

- [x] T031 [P] Run full quickstart.md validation: Execute all 12 verification steps end-to-end; document any deviations
- [x] T032 [P] Fix report detail endpoint: Rewrite GET /reports/{report_id} to query inspect_base instead of ne_reportver; apply same PII masking and URL construction as list endpoint; add RBAC check (user must have access to the report's device org) in `smart-admin/backend/app/api/reports.py` and `smart-admin/backend/app/services/report_service.py`
- [x] T033 Cross-user-story integration testing: US1 (data scope) + US2 (filters) → filter respects data scope; US1 + US3 → PII masked in all filtered views; US2 + US4 → "查看" works with filtered results; US2 filter reset → returns to US1 default scope; user switches org → previous filters reset
- [x] T034 [P] Code cleanup: Verify all service methods ≤30 lines; remove ne_reportver references from report_service.py (completely replace with inspect_base); ensure key business logic has Chinese comments (RBAC bridging, PII masking, URL construction, dept_id filtering); verify no hardcoded values (use settings.DEPT_ID, settings.REPORT_BASE_URL); remove dead code from old stub implementation
- [x] T035 Security hardening: Verify data scope cannot be bypassed (test non-admin user cannot see reports outside authorized orgs via direct API call with manipulated org_id); DEPT_ID filter always applied even for admin; SQL injection check on LIKE query for SN filter; wire `check_permission` dependency into report API endpoints to enforce "检测报告" menu permission per FR-017 in `smart-admin/backend/app/api/reports.py`
- [x] T036 Performance benchmark: Populate test DB with 50k inspect_base records; verify list_reports() with org filter <3s (SC-002); verify combined filter query (org + date + SN) response <3s; verify first page load (GET /reports with page_size=20) <5s (SC-007); document results; if targets not met, add database indexes (index on dept_id, device_id, inspect_date, sn_num) and re-test
- [x] T037 Run backend test suite: `pytest smart-admin/backend/tests/ -v` → all tests pass; verify test coverage on report_service.py, pii.py, reports API

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies — can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion — BLOCKS all user stories
- **User Stories (Phases 3-6)**: All depend on Foundational phase completion
  - US1 (P1): Independent — no dependency on other stories. MVP deliverable.
  - US2 (P2): Depends on US1 (extends US1's report list UI and backend)
  - US3 (P3): Depends on US1 (applies masking to US1's backend responses)
  - US4 (P4): Depends on US1 (adds button to US1's table)
- **Polish (Phase 7)**: Depends on all desired user stories being complete

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational — No dependencies on other stories. **MVP deliverable.**
- **User Story 2 (P2)**: Depends on US1 backend — Extends the same report_service.py and ReportList.vue, so US1's list_reports() service and API must be complete first
- **User Story 3 (P3)**: Can start after Foundational — PII masking functions are standalone; integration into report_service.py can follow US1 backend completion
- **User Story 4 (P4)**: Can start after Foundational — URL construction is standalone; integration into report_service.py and frontend button can follow US1 backend completion

### Within Each User Story

- Tests MUST be written FIRST and confirmed to FAIL before implementation (TDD Red-Green-Refactor)
- Backend service → Backend endpoint → Frontend component → Frontend integration → Validation
- Core implementation before error handling
- Story complete and validated before moving to next priority

### Parallel Opportunities

- All Setup tasks marked [P] can run in parallel (T002, T003)
- All Foundational tasks marked [P] can run in parallel (T005, T006)
- All test tasks within a story marked [P] can run in parallel
- Within a story, tests can be written in parallel (T007 ∥ T008, T015 ∥ T016, T022 ∥ T023, T026 ∥ T027)
- Frontend and backend error state tasks within a story can run in parallel (T013a ∥ T013b)
- US3 and US4 test tasks can start immediately after US1 backend is done (they test masking/URL on top of US1)

---

## Parallel Example: User Story 1

```bash
# Step 1: Launch all tests for User Story 1 together:
Task: "Write unit tests for list_reports() in tests/unit/test_report_service.py"
Task: "Write integration tests for GET /reports in tests/api/test_reports.py"

# Step 2: After tests fail (Red), implement backend:
Task: "Rewrite list_reports() service in services/report_service.py"
Task: "Rewrite GET /reports endpoint in api/reports.py"

# Step 3: Frontend components in parallel:
Task: "Rewrite ReportList.vue with two-column layout"
Task: "Add backend empty/error states"
Task: "Add frontend empty/error states"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup (T001-T003)
2. Complete Phase 2: Foundational (T004-T006)
3. Complete Phase 3: User Story 1 (T007-T014)
4. **STOP and VALIDATE**: Test US1 independently — org tree shows, report list with data scope works
5. Deploy/demo if ready — users can now browse inspection reports by org

### Incremental Delivery

1. Setup + Foundational → Foundation ready (config, models, schemas, API client)
2. Add User Story 1 → Test independently → Deploy/Demo (**MVP!** — org-filtered report list)
3. Add User Story 2 → Test independently → Deploy/Demo (time/SN filters + combined AND)
4. Add User Story 3 → Test independently → Deploy/Demo (PII masked in all responses)
5. Add User Story 4 → Test independently → Deploy/Demo ("查看" button navigates to report)
6. Polish → Full validation → Production release
7. Each story adds value without breaking previous stories

### Parallel Team Strategy

With multiple developers:

1. Team completes Setup + Foundational together
2. Once Foundational is done:
   - Developer A: User Story 1 (core list + org tree) — critical path
   - After US1 backend done:
     - Developer B: User Story 3 (PII masking — independent backend)
     - Developer C: User Story 4 (URL construction — independent backend)
   - Developer A continues: User Story 2 (filters) after US1 frontend done
3. Stories complete and integrate incrementally

---

## Notes

- [P] tasks = different files, no dependencies on incomplete tasks
- [Story] label maps task to specific user story for traceability
- Each user story should be independently completable and testable
- Verify tests fail before implementing (TDD Red-Green-Refactor cycle)
- Commit after each task or logical group
- Stop at any checkpoint to validate story independently
- Backend paths prefix: `smart-admin/backend/`; Frontend paths prefix: `smart-admin/frontend/`
- `inspect_base` table is STRICTLY READ-ONLY — never write to it; service layer uses only SELECT queries
- PII masking occurs at the service layer before data is returned to the API — frontend never receives raw values
- Report display URL is constructed server-side using REPORT_BASE_URL + inspect_base.report_code + inspect_base.customer_id
- Org tree one-way cascade: selecting parent auto-includes all descendants (same pattern as device management)
- DEPT_ID filter is global and non-bypassable — applied to ALL report queries including admin
- The existing ne_reportver-based stub in report_service.py will be completely replaced by inspect_base queries
