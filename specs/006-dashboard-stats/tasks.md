# Tasks: Dashboard Statistics

**Input**: Design documents from `specs/006-dashboard-stats/`
**Prerequisites**: plan.md, spec.md, research.md, data-model.md, quickstart.md

**Tests**: MANDATORY per TDD — write first, confirm failure, then implement.

## Format: `[ID] [P?] [Story] Description`

- **[P]**: Can run in parallel (different files)
- **[Story]**: US1 or US2

## Path Conventions

- Backend: `smart-admin/backend/app/`
- Frontend: `smart-admin/frontend/src/`

---

## Phase 1: Setup

- [x] T001 Verify ECharts is available in frontend dependencies; if not, install `echarts` + `vue-echarts` in `smart-admin/frontend/package.json`

---

## Phase 2: User Story 1 - KPI Summary Cards (P1) 🎯 MVP

**Goal**: Three KPI cards (device/report/customer counts) with RBAC scope

**Independent Test**: Login as limited user → counts reflect only authorized orgs

### Tests

- [x] T002 [P] [US1] Write unit tests for dashboard stats: device count from sa_device_org, report count from inspect_base, customer count COUNT(DISTINCT), RBAC filtering applied, admin sees all in dept_id in `smart-admin/backend/tests/unit/test_dashboard_service.py`
- [x] T003 [P] [US1] Write integration tests for GET /dashboard: auth required, response has stats object with device_count/report_count/customer_count in `smart-admin/backend/tests/api/test_dashboard.py`

### Implementation

- [x] T004 [US1] Rewrite dashboard_service.py: Implement get_dashboard_stats() with three independent aggregation queries — device_count (sa_device_org), report_count (inspect_base COUNT), customer_count (inspect_base COUNT DISTINCT customer_id); all with dept_id + RBAC org filter in `smart-admin/backend/app/services/dashboard_service.py`
- [x] T005 [US1] Update GET /dashboard endpoint: Return stats + trend (empty for now) in `smart-admin/backend/app/api/dashboard.py`
- [x] T006 [P] [US1] Rewrite DashboardPage.vue: Replace existing content with three KPI stat cards (el-card with large number + label); loading state; handle unavailable data source per card in `smart-admin/frontend/src/views/dashboard/DashboardPage.vue`
- [x] T007 [US1] Update frontend dashboard API: Add types for stats response in `smart-admin/frontend/src/api/dashboard.ts`

**Checkpoint**: Dashboard shows three KPI cards with RBAC-scoped counts

---

## Phase 3: User Story 2 - Time-series Trend Charts (P2)

**Goal**: Report count + customer count trend charts with time period selector

**Independent Test**: Change time period → charts refresh with correct granularity

### Tests

- [x] T008 [P] [US2] Write unit tests for trend query: daily/weekly/monthly granularity, date range filter, COUNT + COUNT DISTINCT per bucket in `smart-admin/backend/tests/unit/test_dashboard_service.py`
- [x] T009 [P] [US2] Write integration tests for trend: GET /dashboard?start_date=X&end_date=Y → trend.points array with labels and counts in `smart-admin/backend/tests/api/test_dashboard.py`

### Implementation

- [x] T010 [US2] Add get_dashboard_trend() to dashboard_service.py: GROUP BY time grain (DATE/YEARWEEK/DATE_FORMAT), return [{label, report_count, customer_count}] in `smart-admin/backend/app/services/dashboard_service.py`
- [x] T011 [US2] Update GET /dashboard: Accept period (7d/30d/90d) or start_date/end_date params; auto-select granularity; return trend.points in `smart-admin/backend/app/api/dashboard.py`
- [x] T012 [US2] Add trend charts to DashboardPage.vue: Two ECharts line/bar charts (report trend + customer trend); time period selector (7d/30d/90d buttons + custom date picker); charts update on selection change in `smart-admin/frontend/src/views/dashboard/DashboardPage.vue`
- [x] T013 [US2] Add i18n keys: dashboard.deviceCount, dashboard.reportCount, dashboard.customerCount, dashboard.reportTrend, dashboard.customerTrend, dashboard.last7d, dashboard.last30d, dashboard.last90d in three i18n JSON files

**Checkpoint**: Full dashboard with KPI cards + trend charts

---

## Phase 4: Polish

- [x] T014 Security hardening: Verify RBAC cannot be bypassed on dashboard API in `smart-admin/backend/app/api/dashboard.py`
- [x] T015 Run backend tests: `pytest smart-admin/backend/tests/ -v` → all pass

---

## Dependencies

- US1: Independent. MVP.
- US2: Depends on US1 backend (extends same service/API).
- Phase 1 (ECharts) → required before US2 frontend (T012).

## Implementation Strategy

1. T001 (ECharts check) + US1 (T002-T007) = **MVP** — 3 KPI cards
2. US2 (T008-T013) — add trend charts
3. Polish (T014-T015)

**Total**: 15 tasks. MVP scope: 7 tasks (T001-T007).
