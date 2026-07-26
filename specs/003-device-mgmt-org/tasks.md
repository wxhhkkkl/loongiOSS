# Tasks: Device Management with Organization Tree & Data Scope

**Input**: Design documents from `specs/003-device-mgmt-org/`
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

**Purpose**: Environment configuration and new database connections — no existing behavior changed

- [x] T001 Add COMPANY_ID field to Settings class with default "225671" in `smart-admin/backend/app/config.py`
- [x] T002 Add config_engine (async) and config_sync_engine (sync for reflection) pointing to CONFIG_DATABASE_URL in `smart-admin/backend/app/database.py`, with None fallback when URL is empty
- [x] T003 [P] Create sa_device_config ORM model (Mapped syntax: id, device_id UK, report_language, created_at, updated_at) in `smart-admin/backend/app/models/new/sa_device_config.py`
- [x] T004 [P] Create config DB reflection models directory with tb_device_qr, tb_upload_info, tb_device_upload (import-time reflection from config_sync_engine, None fallback on missing table). Note: tb_device_upload joins to ne via device_id; tb_upload_info joins to tb_device_upload via u_id in `smart-admin/backend/app/models/config_db/__init__.py`, `smart-admin/backend/app/models/config_db/tb_device_qr.py`, `smart-admin/backend/app/models/config_db/tb_upload_info.py`, `smart-admin/backend/app/models/config_db/tb_device_upload.py`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: Core infrastructure that MUST be complete before ANY user story can be implemented

**⚠️ CRITICAL**: No user story work can begin until this phase is complete

- [x] T005 Rewrite org_filter.py: Replace user_id==1 bypass with real RBAC data scope — query sa_user_role → sa_role_org to get authorized org_id list, map to company_id via old company table (company table PK = company_id, same as ne.company_id), return filterable company_id list in `smart-admin/backend/app/security/org_filter.py`
- [x] T006 [P] Update device schemas: Add report_language to DeviceUpdate; add DeviceConfigResponse (ne_id, qr_url, upload_info, device_upload); add device_status/online_status to DeviceResponse in `smart-admin/backend/app/schemas/device.py`
- [x] T007 [P] Update frontend API client: Add getDeviceConfig(deviceId), updateDevice method signature with report_language, getOrganizationsTree for org tree data in `smart-admin/frontend/src/api/client.ts`
- [x] T008 [P] Create shared OrgTreePanel.vue component: Extract org tree logic from role management (el-tree with check-strictly + one-way cascade: select parent auto-selects children, select children does NOT auto-select parent); expose orgTree prop, node-click event, checkedKeys v-model in `smart-admin/frontend/src/components/OrgTreePanel.vue`
- [x] T009 Create Alembic migration for sa_device_config: Run `alembic revision --autogenerate -m "add sa_device_config"` → verify migration script is correct → run `alembic upgrade head` → verify table created in platform database
- [x] T010 [P] Create backend test fixtures: Mock device test data (ne table rows), mock config DB data, test user with limited org scope in `smart-admin/backend/tests/conftest.py`

**Checkpoint**: Foundation ready — user story implementation can now begin in parallel

---

## Phase 3: User Story 1 - Organization-tree-filtered device list with data scope enforcement (Priority: P1) 🎯 MVP

**Goal**: Left-side collapsible org tree filters device table; users see only devices within their role's authorized org scope; global COMPANY_ID filter always applied

**Independent Test**: Login as user with limited org scope → verify org tree shows only authorized orgs → click org node → device table shows only devices in that org + descendants → login as admin → verify all orgs/devices visible (within COMPANY_ID)

### Tests for User Story 1 (MANDATORY per TDD) ⚠️

> **NOTE: Write these tests FIRST, ensure they FAIL before implementation (Red-Green-Refactor)**

- [x] T011 [P] [US1] Write unit tests for enhanced list_devices(): org_id → descendant cascade expansion, COMPANY_ID filter always applied, data scope intersection (authorized orgs ∩ selected orgs), empty org tree → empty results, null company_id devices excluded by COMPANY_ID filter, keyword search + pagination edge cases in `smart-admin/backend/tests/unit/test_device_service.py`
- [x] T012 [P] [US1] Write integration tests for GET /devices: with org_id parameter → returns filtered devices; without org_id → returns all within data scope; keyword search combined with org filter; pagination in `smart-admin/backend/tests/api/test_devices.py`

### Implementation for User Story 1

- [x] T013 [US1] Enhance list_devices() service: Accept org_id → load org tree → collect org_id + all descendant org_ids → map to company_id values → intersect with user's authorized org scope from org_filter → apply COMPANY_ID filter → apply keyword/pagination in `smart-admin/backend/app/services/device_service.py`
- [x] T014 [US1] Update GET /devices endpoint: Pass org_id to enhanced service; verify T011/T012 tests pass in `smart-admin/backend/app/api/devices.py`
- [x] T015 [P] [US1] Rewrite DeviceList.vue: Two-column layout (el-aside 240px left + el-main right); left panel renders OrgTreePanel; right panel renders el-table with columns (ne_no, device_name, organization, device_status, online_status, create_date, actions); pagination component; loading states in `smart-admin/frontend/src/views/device/DeviceList.vue`
- [x] T016 [US1] Wire org tree → device list: On OrgTreePanel node-click event → set selected org_id → call GET /devices?org_id=X → refresh table; initial load with no org selected shows all devices in user scope in `smart-admin/frontend/src/views/device/DeviceList.vue`
- [x] T017a [P] [US1] Add backend empty/error states: ne table unavailable → "Device data temporarily unavailable" response; no devices match filter → empty list with total=0; null company_id devices excluded by COMPANY_ID filter in `smart-admin/backend/app/services/device_service.py`
- [x] T017b [P] [US1] Add frontend empty/error states: Empty org tree → "No authorized organizations" message; ne table unavailable → "Device data temporarily unavailable" with retry button; no devices match filter → "No devices found" empty table state; loading skeletons during API calls in `smart-admin/frontend/src/views/device/DeviceList.vue`
- [x] T018 [US1] Run quickstart validation steps 1-3 + 8-9: Verify org tree filtering, data scope isolation, admin view per spec acceptance scenarios

**Checkpoint**: User Story 1 fully functional — org tree filters device list with correct data scope enforcement

---

## Phase 4: User Story 2 - Edit device name and organization association (Priority: P2)

**Goal**: Edit dialog allows changing device name (writes to ne table) and reassigning device organization (writes to ne table + logs to sa_device_change_log)

**Independent Test**: Open edit dialog on any device → change device name → save → verify new name in list → change org → save → verify device appears under new org filter + change log entry created

### Tests for User Story 2 (MANDATORY per TDD) ⚠️

- [x] T019 [P] [US2] Write unit tests for update_device(): UPDATE ne SET device_name/company_id via Core; org change triggers INSERT sa_device_change_log (from_org, to_org, changed_by); no org change → no log; device not found → 404 in `smart-admin/backend/tests/unit/test_device_service.py`
- [x] T020 [P] [US2] Write integration tests for PUT /devices/{id}: update device_name only → 200 + verify in DB; update company_id only → 200 + verify change_log row; update both → 200; invalid device_id → 404 in `smart-admin/backend/tests/api/test_devices.py`

### Implementation for User Story 2

- [x] T021 [US2] Implement ne table UPDATE: Use SQLAlchemy Core `update(ne_table).where(ne_table.c.ne_id == device_id).values(device_name=..., company_id=...)` — execute via AsyncSession; validate ne_table is not None before update in `smart-admin/backend/app/services/device_service.py`
- [x] T022 [US2] Implement org change logging: Compare old_org vs new_org; if different → INSERT into sa_device_change_log (device_id, from_org, to_org, changed_by=user_id, changed_at=now()); use same transaction as ne update in `smart-admin/backend/app/services/device_service.py`
- [x] T023 [US2] Update PUT /devices/{id} endpoint: Accept DeviceUpdate with device_name, company_id, report_language; verify T019/T020 tests pass in `smart-admin/backend/app/api/devices.py`
- [x] T024 [US2] Create DeviceEditDialog.vue: el-dialog with device_name input (el-input), organization selector (el-tree-select or el-select with org tree, scoped to user's authorized orgs), report_language placeholder (for US3); form validation (device_name required); save/cancel buttons; loading state in `smart-admin/frontend/src/views/device/DeviceEditDialog.vue`
- [x] T025 [US2] Integrate DeviceEditDialog into DeviceList.vue: "Edit" button per table row → emit open event with device data → dialog opens pre-filled → on save success → refresh device list → success message in `smart-admin/frontend/src/views/device/DeviceList.vue`
- [x] T026 [US2] Validate US2 independently: Edit name → verify in list; change org → verify device under new org in filter; open change logs → verify log entry; non-admin user without permission → edit button hidden

**Checkpoint**: User Stories 1 AND 2 both work independently — device list filtering + name/org editing

---

## Phase 5: User Story 3 - Set device report language (Priority: P3)

**Goal**: Administrators can configure per-device report language (zh-CN/en/es), stored in new sa_device_config table via upsert

**Independent Test**: Edit device → select report language "English" (en) → save → reopen edit dialog → language persists as "English" → verify sa_device_config row exists with report_language='en'

### Tests for User Story 3 (MANDATORY per TDD) ⚠️

- [x] T027 [P] [US3] Write unit tests for sa_device_config upsert: First save → INSERT with report_language; update existing → UPDATE report_language; device_id UNIQUE constraint respected; default zh-CN when not specified in `smart-admin/backend/tests/unit/test_device_service.py`
- [x] T028 [P] [US3] Write integration tests for report_language in PUT /devices/{id}: set language → 200 + verify sa_device_config row; change language → 200 + verify updated; omit language → existing config unchanged; invalid language code → validation error in `smart-admin/backend/tests/api/test_devices.py`

### Implementation for User Story 3

- [x] T029 [US3] Implement sa_device_config upsert: In update_device() service → if report_language provided → SELECT existing config → INSERT (if not exists) or UPDATE (if exists) sa_device_config SET report_language; use merge/upsert pattern in `smart-admin/backend/app/services/device_service.py`
- [x] T030 [US3] Add report_language selector to DeviceEditDialog.vue: el-select with options zh-CN / en / es, default zh-CN; load current value from device config on dialog open in `smart-admin/frontend/src/views/device/DeviceEditDialog.vue`
- [x] T031 [US3] Wire report_language in edit flow: On dialog open → call GET /devices/{id} (or include config in list response) to load current language; on save → include report_language in PUT /devices/{id} body; verify T027/T028 tests pass in frontend + backend
- [x] T032 [US3] Validate US3 independently per spec: Set zh-CN → verify; change to en → verify; change to es → verify; default zh-CN for new config; reopen dialog → language persists

**Checkpoint**: User Stories 1, 2, AND 3 work independently — full device editing with language config

---

## Phase 6: User Story 4 - View device QR code and configuration from config database (Priority: P4)

**Goal**: "View Config" button opens dialog showing QR code image (from tb_device_qr.qr_url) and hardware configuration key-value pairs (from tb_upload_info / tb_device_upload) queried from the fast_plus config database

**Independent Test**: Click "View Config" on a device → system queries fast_plus DB → QR code image renders from qr_url → config data displayed as key-value pairs; disconnect config DB → open config dialog → friendly error message without affecting device list

### Tests for User Story 4 (MANDATORY per TDD) ⚠️

- [x] T033 [P] [US4] Write unit tests for query_config_db(): Valid device_id + company_id → returns qr_url + device_upload data dict; tb_upload_info joined via u_id with tb_device_upload; device has no qr → qr_url null; device has no upload data → upload_info/device_upload null; config DB engine is None → graceful error in `smart-admin/backend/tests/unit/test_device_service.py`
- [x] T034 [P] [US4] Write integration tests for GET /devices/{id}/config: device with QR + config → 200 with full data; device without QR/config → 200 with null fields; device not found → 404; config DB unreachable → 503 with user-friendly message in `smart-admin/backend/tests/api/test_devices.py`

### Implementation for User Story 4

- [x] T035 [US4] Implement query_config_db() service: Query tb_device_qr by device_id + qr_dept_id (= company_id) → extract qr_url; query tb_device_upload by device_id → row as dict; query tb_upload_info joined with tb_device_upload on u_id to get full config data; handle config_engine None / table None / connection error gracefully in `smart-admin/backend/app/services/device_service.py`
- [x] T036 [US4] Create GET /devices/{id}/config endpoint: Validate device exists in ne table → call query_config_db() → return DeviceConfigResponse; catch config DB errors → return 503 with "Configuration database unavailable" message; verify T033/T034 tests pass in `smart-admin/backend/app/api/devices.py`
- [x] T037 [US4] Create DeviceConfigDialog.vue: el-dialog with two sections — (1) QR code: `<img :src="qr_url">` with loading placeholder + error fallback; (2) configuration table: el-descriptions or key-value table for upload_info and device_upload (exclude join keys like u_id/device_id from display, show remaining columns as key-value pairs); "No configuration data" empty state; loading spinner during API call in `smart-admin/frontend/src/views/device/DeviceConfigDialog.vue`
- [x] T038 [US4] Integrate DeviceConfigDialog into DeviceList.vue: "View Config" button (or icon) per device row → on click → open DeviceConfigDialog with device_id and company_id props → dialog calls GET /devices/{id}/config on mount in `smart-admin/frontend/src/views/device/DeviceList.vue`
- [x] T039 [US4] Handle config DB connection failure: Backend returns 503 → frontend shows el-alert type="warning" with "Configuration database currently unavailable" message; main device list continues working unaffected; retry button offered in dialog in backend + frontend
- [x] T040 [US4] Validate US4 independently per spec: Device with QR → image renders; device without QR → "No QR code"; disconnect config DB → warning message + device list unharmed; verify quickstart steps 7 + 9

**Checkpoint**: All four user stories independently functional — complete device management feature

---

## Phase 7: Polish & Cross-Cutting Concerns

**Purpose**: Improvements that affect multiple user stories

- [x] T041 [P] Run full quickstart.md validation: Execute all 9 verification steps end-to-end; document any deviations
- [x] T042 [P] Add/update frontend i18n keys: Device list column headers, org tree panel title, edit dialog labels, config dialog sections, error messages, empty states in `smart-admin/frontend/src/locales/` (zh-CN, en, es)
- [x] T043 [P] Performance verification: Test with 10k devices → list API response <3s; QR code image load <5s; device edit save <2s; add database query optimization if needed (indexes on ne.company_id, ne.device_name)
- [x] T044 Cross-user-story integration testing: US1 (filter) + US2 (edit org) → device moves to correct filter; US1 + US3 → language persists after filter change; US1 + US4 → config dialog works from filtered list; US2 + US3 → edit dialog includes all fields
- [x] T045 [P] Code cleanup: Verify all service methods ≤30 lines; remove any dead code; ensure key business logic has Chinese comments per constitution; verify no hardcoded values (use settings.COMPANY_ID)
- [x] T046 Security hardening: Verify data scope cannot be bypassed (test non-admin user cannot see devices outside authorized orgs); COMPANY_ID filter always applied even for admin; SQL injection check on ne table Core updates; wire `check_permission` dependency into device API endpoints (`GET /devices`, `PUT /devices/{id}`, `GET /devices/{id}/config`) to enforce "设备管理" menu permission per FR-015 in `smart-admin/backend/app/api/devices.py`
- [x] T047 Run backend test suite: `pytest smart-admin/backend/tests/ -v` → all tests pass; verify test coverage on device_service.py, org_filter.py, devices API

---

## Dependencies & Execution Order

### Phase Dependencies

- **Setup (Phase 1)**: No dependencies — can start immediately
- **Foundational (Phase 2)**: Depends on Setup completion — BLOCKS all user stories
- **User Stories (Phases 3-6)**: All depend on Foundational phase completion
  - US1 (P1): Independent — no dependency on other stories
  - US2 (P2): Independent of US3/US4 — may enhance US1 UI but backend is independent
  - US3 (P3): Integrates with US2's DeviceEditDialog but backend is independent
  - US4 (P4): Independent — separate dialog and API endpoint
- **Polish (Phase 7)**: Depends on all desired user stories being complete

### User Story Dependencies

- **User Story 1 (P1)**: Can start after Foundational — No dependencies on other stories. MVP deliverable.
- **User Story 2 (P2)**: Can start after Foundational — Backend independent; frontend adds edit button to US1's DeviceList but can be toggled by feature flag
- **User Story 3 (P3)**: Can start after Foundational — Backend independent; frontend extends US2's DeviceEditDialog with language dropdown
- **User Story 4 (P4)**: Can start after Foundational — Fully independent backend + frontend; separate dialog and API

### Within Each User Story

- Tests MUST be written FIRST and confirmed to FAIL before implementation (TDD Red-Green-Refactor)
- Backend service → Backend endpoint → Frontend component → Frontend integration → Validation
- Core implementation before error handling
- Story complete and validated before moving to next priority

### Parallel Opportunities

- All Setup tasks marked [P] can run in parallel (T003, T004)
- All Foundational tasks marked [P] can run in parallel (T006, T007, T008, T010)
- Once Foundational phase completes, all four user stories can start in parallel (if team capacity allows)
- All test tasks within a story marked [P] can run in parallel
- Frontend component tasks within different user stories marked [P] can run in parallel

---

## Parallel Example: User Story 1

```bash
# Step 1: Launch all tests for User Story 1 together:
Task: "Write unit tests for enhanced list_devices() in tests/unit/test_device_service.py"
Task: "Write integration tests for GET /devices in tests/api/test_devices.py"

# Step 2: After tests fail (Red), implement backend:
Task: "Enhance list_devices() service in services/device_service.py"
Task: "Update GET /devices endpoint in api/devices.py"

# Step 3: Frontend components in parallel:
Task: "Rewrite DeviceList.vue with two-column layout"
Task: "Add empty/error states"
```

---

## Implementation Strategy

### MVP First (User Story 1 Only)

1. Complete Phase 1: Setup (T001-T004)
2. Complete Phase 2: Foundational (T005-T010) — CRITICAL
3. Complete Phase 3: User Story 1 (T011-T018)
4. **STOP and VALIDATE**: Test US1 independently — org tree filters, data scope works
5. Deploy/demo if ready — users can now browse devices by org

### Incremental Delivery

1. Setup + Foundational → Foundation ready (env config, DB connections, shared components)
2. Add User Story 1 → Test independently → Deploy/Demo (**MVP!** — org-filtered device list)
3. Add User Story 2 → Test independently → Deploy/Demo (editing device name + org)
4. Add User Story 3 → Test independently → Deploy/Demo (report language config)
5. Add User Story 4 → Test independently → Deploy/Demo (QR code + config viewing)
6. Polish → Final validation → Production release
7. Each story adds value without breaking previous stories

### Parallel Team Strategy

With multiple developers:

1. Team completes Setup + Foundational together
2. Once Foundational is done:
   - Developer A: User Story 1 (org tree + list)
   - Developer B: User Story 2 (edit name + org)
   - Developer C: User Story 3 (report language) + User Story 4 (QR/config)
3. Stories complete and integrate independently

---

## Notes

- [P] tasks = different files, no dependencies on incomplete tasks
- [Story] label maps task to specific user story for traceability
- Each user story should be independently completable and testable
- Verify tests fail before implementing (TDD Red-Green-Refactor cycle)
- Commit after each task or logical group
- Stop at any checkpoint to validate story independently
- Backend paths prefix: `smart-admin/backend/`; Frontend paths prefix: `smart-admin/frontend/`
- Config DB tables (tb_device_qr, tb_upload_info, tb_device_upload) are read-only — never write to them
- sa_device_config uses upsert (INSERT ON DUPLICATE KEY UPDATE) pattern — first save creates, subsequent saves update
- Org tree one-way cascade: selecting parent auto-selects all descendants; selecting all children does NOT auto-select parent
- COMPANY_ID filter is global and non-bypassable — applied to ALL device queries including admin
