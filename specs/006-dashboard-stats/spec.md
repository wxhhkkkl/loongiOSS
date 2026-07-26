# Feature Specification: Dashboard Statistics

**Feature Branch**: `006-dashboard-stats`
**Created**: 2026-07-26
**Status**: Draft
**Input**: User description: "数据看板功能，可以查看角色管理范围内得设备数据统计功能，需要有设备数统计、总报告数统计、总用户数统计；需要对一段时间维度报告数量和用户数量进行展示"

## User Scenarios & Testing *(mandatory)*

### User Story 1 - View RBAC-scoped summary statistics (Priority: P1) 🎯 MVP

As an administrator, I want to see summary statistics on the dashboard — total device count, total inspection report count, and total customer count — all filtered to my role's authorized organizational scope, so that I can understand the scale of operations under my management at a glance.

**Why this priority**: Core value of the dashboard — without scoped statistics the page is empty. These three KPI cards form the foundation that the time-series charts (US2) will build upon.

**Independent Test**: Login as an admin with limited org scope → dashboard shows device/report/customer counts only for that scope → login as super admin → counts reflect all orgs within dept_id=225671.

**Acceptance Scenarios**:

1. **Given** a user with data scope limited to "华东区", **When** they open the dashboard, **Then** the device count card shows only devices under "华东区" and its sub-organizations, the report count shows only reports from those devices, and the customer count shows only customers who have reports from those devices.
2. **Given** a super admin, **When** they open the dashboard, **Then** all three counts reflect the entire dept_id=225671 scope.
3. **Given** a user with no authorized organizations, **When** they open the dashboard, **Then** all three counts show zero with no error.

---

### User Story 2 - Time-series trend charts (Priority: P2)

As an administrator, I want to see trend charts showing how report count and customer count change over a selected time period (daily, weekly, or monthly granularity), so that I can identify usage patterns and growth trends.

**Why this priority**: Trend visualization turns raw counts into actionable insights. Depends on US1 establishing the data pipeline.

**Independent Test**: Select different time ranges (last 7 days, last 30 days, custom) → charts update to show correct daily/weekly data points → verify counts match the summary totals.

**Acceptance Scenarios**:

1. **Given** the dashboard is loaded, **When** the user views the trend section, **Then** two charts are displayed: a report count trend line/bar chart and a customer count trend line/bar chart, both defaulting to the last 30 days.
2. **Given** the trend charts are displayed, **When** the user selects a different time period (e.g., last 7 days, last 90 days), **Then** both charts refresh to show data points at the appropriate granularity (daily for ≤30 days, weekly for >30 days).
3. **Given** the trend charts are displayed, **When** there is no data for a particular day/week in the range, **Then** that data point shows zero rather than being omitted (continuous axis).

---

### Edge Cases

- What happens when the dashboard loads but some data sources are unavailable? Each KPI card should independently show "暂不可用" (unavailable) rather than blocking the entire page.
- What happens when a user has data scope but no devices/reports/customers exist? KPI cards show zero, trend charts show empty axes with a "暂无数据" message.
- What happens when the time range has no granularity (start = end)? The chart shows a single data point for that day.
- What happens with very large date ranges (>365 days)? The system uses monthly granularity to keep the chart readable.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: System MUST display three summary KPI cards on the dashboard: total device count, total inspection report count, and total customer count.
- **FR-002**: System MUST apply RBAC data scope to all dashboard statistics — counts are restricted to the user's authorized organizations via the existing `sa_role_org` mechanism.
- **FR-003**: System MUST apply the global `dept_id` filter (225671) to all dashboard queries.
- **FR-004**: System MUST display two time-series trend charts: one for report count over time, one for customer count over time.
- **FR-005**: System MUST provide a time period selector allowing users to choose predefined ranges (last 7 days, last 30 days, last 90 days) or a custom start/end date.
- **FR-006**: System MUST adjust chart granularity automatically — daily data points for ranges ≤30 days, weekly for >30 days, monthly for >365 days.
- **FR-007**: System MUST count customers by deduplicating `customer_id` from `inspect_base` within the user's scope, following the same pattern as the customer management module.
- **FR-008**: System MUST require the existing dashboard menu permission to access the page (no new permission needed).
- **FR-009**: Each KPI card MUST handle the underlying data source being unavailable independently — showing "暂不可用" without affecting other cards.

### Key Entities

- **Dashboard Statistics (computed)**: Aggregated counts derived from existing data sources — device count from `ne` + `sa_device_org`, report count from `inspect_base`, customer count from `inspect_base` (distinct `customer_id`). Not a stored entity.
- **Trend Data Point (computed)**: A single point in a time series — date label, report count, customer count. Computed from `inspect_base` grouped by time granularity.
- **Time Period (input)**: User-selected range — predefined (7d/30d/90d) or custom (start date, end date). Defaults to last 30 days.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: Dashboard loads and displays all three KPI cards within 5 seconds under normal conditions.
- **SC-002**: Trend charts render with correct data points within 5 seconds of selecting a time period.
- **SC-003**: 100% of dashboard statistics respect RBAC data scope — no counts from outside the user's authorized organizations.
- **SC-004**: Each KPI card independently tolerates data source failure — a single unavailable source does not block other cards.

## Assumptions

- The existing dashboard page at `/dashboard` and `DashboardPage.vue` will be enhanced rather than replaced.
- The existing `dashboard_service.py` and `/dashboard` API endpoint will be extended with RBAC-scoped queries.
- Data sources: `ne` table (via `sa_device_org` for RBAC), `inspect_base` (for report and customer counts, filtered by dept_id=225671).
- Time-series queries use `inspect_base.inspect_date` for grouping.
- Customer count uses `COUNT(DISTINCT customer_id)` from `inspect_base`, same dedup logic as the customer management module.
- Chart rendering uses the existing frontend charting approach (consistent with other pages).
- The dashboard page is accessible only to authenticated users with the dashboard menu permission (existing check).
