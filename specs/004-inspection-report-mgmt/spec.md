# Feature Specification: Inspection Report Management

**Feature Branch**: `004-inspection-report-mgmt`
**Created**: 2026-07-26
**Status**: Clarified
**Input**: User description: "检测报告模块，关联旧的数据库inspect_base，不能更改这个数据库的任何信息，使用dept_id字段等于225671来过滤所有的报告，完后不同的管理员只能看到自己的角色能管理的组织下的设备生成的报告。检测报告列表需要有左侧的组织结构树，可以进行组织的筛选，也可以进行时间、设备SN筛选；用户手机号和姓名都在返回的时候进行数据隐私的处理；每个报告可以有查看的操作，管理员点击后跳转到报告展示地址；"

## Clarifications

### Session 2026-07-26

- Q: How should the system determine which organization a report falls under for RBAC data scope filtering? → A: Join via device — `inspect_base.device_id` → `ne` table → `sa_device_org.org_id` (or `ne.company_id`) to bridge reports to organizations, then intersect with the user's authorized orgs from `sa_role_org`.
- Q: Which columns should the inspection report list table display? → A: Standard set — report ID, device SN, device name, inspection date, total score/result, report status, and "查看" action button.
- Q: How is the report display URL determined? → A: Construct from a configurable base URL template: `{baseUrl}?reportId={reportId}&customerId={customerId}&middlePage=false&realName=1`, where `reportId` and `customerId` come from `inspect_base` fields, and the base URL is stored as an environment variable.
- Q: Where is the mobile phone number stored for masking? → A: The `mobile` column in `inspect_base` table — stored as plain text, must be masked to "138****5678" format when returned via API.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - View inspection reports with data scope enforcement (Priority: P1)

As an administrator, I want to view all inspection reports within my authorized organizational scope, so that I can monitor inspection activities for devices under my management without seeing data from organizations I don't control.

**Why this priority**: Data isolation is the fundamental security requirement. Without org-scoped report filtering, users could see inspection reports from devices outside their jurisdiction. This story delivers the core readable value — the report list itself — and establishes the read-only `inspect_base` database connection that all other stories depend on.

**Independent Test**: Can be fully tested by logging in as an admin with a specific org scope (e.g., "华东区"), navigating to the inspection report page, and verifying the report list only contains reports from devices under that admin's authorized organizations. Logging in as a super admin verifies all reports (filtered by the global dept_id) are visible.

**Acceptance Scenarios**:

1. **Given** a user with data scope limited to "华南分公司" and its sub-organizations, **When** they navigate to the inspection report page, **Then** the report list displays only reports from devices belonging to "华南分公司" or its descendant orgs, and all returned reports have `dept_id = 225671`.
2. **Given** a super admin (data_scope=all), **When** they view the inspection report page, **Then** all reports with `dept_id = 225671` are visible in the list, regardless of which organization the device belongs to.
3. **Given** a user with no authorized organizations (empty data scope), **When** they navigate to the inspection report page, **Then** the report list is empty with a clear message indicating no authorized data is available.

---

### User Story 2 - Filter reports by organization tree, time range, and device SN (Priority: P2)

As an administrator, I want to filter the inspection report list using a left-side organization tree, a time range selector, and a device serial number search, so that I can quickly locate specific reports without scrolling through the entire list.

**Why this priority**: Efficient navigation and search are essential for usability once the core report list is available. Without filters, users with hundreds or thousands of reports would be unable to find what they need. The org tree reuses an existing UI component pattern already proven in device management.

**Independent Test**: Can be fully tested by loading the report page with data, clicking different org nodes in the tree, entering a date range, and typing a device SN — each filter independently and in combination narrows the report list accordingly.

**Acceptance Scenarios**:

1. **Given** the inspection report page is loaded with the org tree on the left, **When** the user clicks a parent org node, **Then** the report list refreshes to show reports from devices under that org and all its descendant orgs (downward cascade only).
2. **Given** the inspection report page is loaded, **When** the user clicks a leaf org node, **Then** only reports from devices belonging to that specific org are displayed.
3. **Given** the report list is displayed, **When** the user selects a start date and end date in the time range filter, **Then** only reports with inspection dates falling within that range are shown.
4. **Given** the report list is displayed, **When** the user types a device SN (partial or full) in the search field, **Then** only reports associated with devices whose SN matches the input are shown.
5. **Given** multiple filters are applied simultaneously (org + time range + device SN), **When** the list refreshes, **Then** all filter conditions are combined with AND logic — the result set matches every active criterion.
6. **Given** the report list is filtered, **When** the user clears all filters, **Then** the report list returns to the default state showing all reports within the user's data scope.

---

### User Story 3 - Data privacy protection for personal information (Priority: P3)

As a system security requirement, personal identifiable information (PII) — specifically user mobile phone numbers and names — must be masked when inspection report data is returned to the frontend, so that end-user privacy is protected even when administrators view reports.

**Why this priority**: Data privacy is a compliance and ethical requirement. While it doesn't add visible functionality, it is a hard requirement for production use. It ranks after core viewing and filtering because those establish the data pipeline that privacy masking is applied to.

**Independent Test**: Can be fully tested by querying the report API directly and verifying that phone numbers are partially masked (middle digits replaced with asterisks) and names are partially masked (only first character visible). Raw database values should never appear in any API response body.

**Acceptance Scenarios**:

1. **Given** a report record in `inspect_base` has a mobile phone number "13812345678", **When** the data is returned via the API, **Then** the phone number appears as "138****5678" (first 3 and last 4 digits visible, middle 4 replaced with asterisks).
2. **Given** a report record has a Chinese name "张三", **When** the data is returned via the API, **Then** the name appears as "张*" (first character visible, remaining characters replaced with a single asterisk).
3. **Given** a report record has a multi-character name "Li Xiaoming", **When** the data is returned via the API, **Then** the name appears as "L*********" (first character visible, remaining characters each replaced with an asterisk).
4. **Given** a report record has a null or empty phone number or name field, **When** the data is returned, **Then** the field remains null/empty without causing an error — masking is only applied to non-empty values.
5. **Given** the privacy masking is implemented server-side, **When** any API endpoint returns report data containing PII, **Then** the masking is applied before the response leaves the server — the frontend never receives raw PII values.

---

### User Story 4 - Navigate to report display page (Priority: P4)

As an administrator, I want to click a "查看" (View) action on any inspection report in the list and be redirected to the report's display page, so that I can read the full inspection report details.

**Why this priority**: Viewing full report details is the ultimate goal of browsing the report list. It depends on the list and filters working correctly first, and the report display URL being available in the `inspect_base` data.

**Independent Test**: Can be fully tested by clicking "查看" on a report row, verifying the browser navigates to the report display URL (in a new tab), and confirming the target page shows the full inspection report content.

**Acceptance Scenarios**:

1. **Given** the report list is displayed, **When** the admin clicks the "查看" (View) button on a report row that has a valid display URL, **Then** the browser opens the report display URL in a new tab.
2. **Given** a report record has no display URL or the URL field is null/empty, **When** the admin clicks "查看", **Then** the system shows a brief notification indicating "报告地址不可用" (report address unavailable) rather than navigating to a broken link or doing nothing silently.
3. **Given** the report list is displayed, **When** the admin views the table, **Then** the "查看" action is rendered as a clearly identifiable clickable element (button or link) in the last column of each row.

---

### Edge Cases

- What happens when the `inspect_base` database connection fails? The report page should display a user-friendly error message without affecting other application pages (org management, device management, etc.).
- What happens when a device's organization is reassigned after a report was generated? Reports should remain associated with the device and org that existed at the time of report generation — historical reports must not change org affiliation retroactively. This depends on `inspect_base` storing the org at report time.
- What happens when a device has no reports in `inspect_base`? The org tree still shows all authorized organizations, but filtering by those orgs yields an empty report list — the system should not show an error, just an empty state.
- What happens when the org tree is empty (no orgs assigned to user's role)? The report list should display an empty state with a message indicating the user has no authorized data scope.
- What happens when a report record has null/missing values for phone, name, SN, or inspection date? The system handles nulls gracefully — displays placeholder text ("-" or empty) for display fields and skips masking for null PII values.
- What happens with very large result sets (e.g., 100,000+ reports)? The system uses server-side pagination to limit each response to a manageable page size (default 20 per page), preventing performance degradation in both the backend and browser.
- What happens when the `DEPT_ID` is not configured or set to a value matching zero reports? The report list is simply empty — no error is needed, as this is a valid filtering state.
- What happens when a user directly accesses the report page URL without the "检测报告" menu permission? The existing RBAC guard should return a 403 Forbidden response or redirect to an unauthorized page.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: System MUST connect to the legacy `inspect_base` database as a read-only data source — no write, update, or delete operations are permitted on any table within `inspect_base`.
- **FR-002**: System MUST filter all report queries to only return records where `dept_id` equals a configurable value (default: 225671), stored as an environment variable.
- **FR-003**: System MUST enforce data scope isolation — each user sees only inspection reports from devices belonging to organizations within their role's authorized org scope. The bridging path is: `inspect_base.device_id` → `ne` table → `sa_device_org.org_id` (or `ne.company_id`) → intersect with user's authorized orgs from `sa_role_org`.
- **FR-004**: System MUST display a collapsible organization tree panel on the left side of the inspection report page, showing only organizations within the current user's data scope.
- **FR-005**: System MUST filter the report list based on the selected organization node, applying downward cascade (selected org plus all descendants).
- **FR-006**: System MUST provide a time range filter with start date and end date inputs that filters reports by their inspection date.
- **FR-007**: System MUST provide a device serial number (SN) text search input that filters reports by partial or full SN match.
- **FR-008**: System MUST combine multiple active filters using AND logic — all applied filter conditions must be satisfied for a report to appear in results.
- **FR-009**: System MUST mask mobile phone numbers in all API responses — displaying only the first 3 and last 4 digits, with middle digits replaced by asterisks (e.g., "138****5678").
- **FR-010**: System MUST mask personal names in all API responses — displaying only the first character, with all remaining characters replaced by asterisks (e.g., "张*", "L*********").
- **FR-011**: System MUST apply PII masking at the server/data layer — the frontend must never receive raw/unmasked phone numbers or names in any API response.
- **FR-012**: System MUST construct the report display URL for each report using the pattern `{baseUrl}?reportId={reportId}&customerId={customerId}&middlePage=false&realName=1`, where the base URL is stored as a configurable environment variable and `reportId`/`customerId` values come from `inspect_base` fields.
- **FR-013**: System MUST provide a "查看" (View) action for each report row that opens the constructed report display URL in a new browser tab.
- **FR-014**: System MUST handle missing, null, or empty `reportId`/`customerId` values gracefully — displaying a notification ("报告地址不可用") to the user instead of navigating to a broken or incomplete URL.
- **FR-015**: System MUST display the following columns in the report list table: report ID, device SN, device name, inspection date, total score/result, report status, and a "查看" (View) action column.
- **FR-016**: System MUST paginate the report list using server-side pagination with a default of 20 records per page.
- **FR-017**: System MUST require "检测报告" menu permission (via the existing RBAC system) to access the inspection report page and all its API endpoints.
- **FR-018**: System MUST handle `inspect_base` database connection failures gracefully — showing a user-friendly error on the report page only, without affecting other application pages or features.
- **FR-019**: System MUST NOT modify any data in the `inspect_base` database under any circumstances — all interactions must be read-only SELECT queries.

### Key Entities

- **Inspection Report (from legacy `inspect_base` database)**: A record of a completed device inspection. Key logical attributes: unique report identifier (report ID), `report_code` (used as `reportId` in URL construction), `customer_id` (used as `customerId` in URL construction), `device_id` (links to `ne.ne_id` for device-to-org bridging), `dept_id` (global company filter, must equal 225671), device SN (links to `ne.ne_no`), device name (from `ne.device_name`), inspection date/time, total score/result, report status, user mobile phone number (PII, requires masking), user name (PII, requires masking). Display columns: report ID, device SN, device name, inspection date, total score/result, report status, "查看" action. **Strictly read-only — no create, update, or delete operations. RBAC filtering bridges through: report.device_id → ne → sa_device_org.org_id.**
- **Device (from legacy `ne` table, pre-existing)**: Physical inspection device. Key bridging fields: `ne_id`, `ne_no` (serial number, used to link reports to devices), `company_id` (organization reference, used for data scope filtering). **Pre-existing entity — not created or modified by this feature.**
- **Organization (from `sa_organization`, pre-existing)**: Org hierarchy node used for the left-side tree and data scope filtering. Key fields: `id`, `org_name`, `parent_id` (self-referencing for tree structure). **Pre-existing entity — not created or modified by this feature.**
- **Role-Org Mapping (from `sa_role_org`, pre-existing)**: Maps a role to authorized organizations, defining a user's data scope. Used to determine which organizations' reports a user can access. **Pre-existing entity — not created or modified by this feature.**

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: Zero data leakage — 100% of API responses contain only reports from organizations within the requesting user's authorized data scope.
- **SC-002**: Report list with org tree filtering returns results within 3 seconds for datasets up to 50,000 reports.
- **SC-003**: Users can locate a specific report using combined filters (org + time range + device SN) in under 30 seconds.
- **SC-004**: 100% of mobile phone numbers and personal names returned by any report API endpoint are masked — raw PII values never appear in responses, verified by automated API testing.
- **SC-005**: Administrators can navigate from the report list to a full report display page with a single click on the "查看" action for any report with a valid URL.
- **SC-006**: When the `inspect_base` database is unreachable, the report page displays a clear error message within 10 seconds, and all other application pages continue to function normally.
- **SC-007**: The inspection report page loads and displays the first page of reports (20 records) within 5 seconds under normal operating conditions.

## Assumptions

- The `inspect_base` database is an existing MySQL instance accessible from the application server. Its connection string will be configured via a new environment variable (e.g., `INSPECT_DATABASE_URL`), following the same pattern as `DATABASE_URL` and `CONFIG_DATABASE_URL`.
- The `inspect_base` table contains at minimum these relevant columns: `inspect_base_id` (PK), `report_code` (maps to reportId in URL), `customer_id` (maps to customerId in URL), `device_id` (FK to `ne.ne_id`), `dept_id` (org filter), `mobile` (phone number, plain text, requires masking), `name` (user name, requires masking), `sn_num` (device SN), `inspect_date`, plus score and status fields. Additional columns may exist and exact types will be discovered during planning.
- The `dept_id` field in `inspect_base` maps to the organization ID in the platform's `sa_organization` table, enabling the org tree filter and data scope enforcement.
- The device SN stored in `inspect_base` report records can be cross-referenced with `ne.ne_no` in the platform database to determine which organization a device belongs to for data scope filtering.
- The report display URL is constructed from a configurable base URL template: `{baseUrl}?reportId={reportId}&customerId={customerId}&middlePage=false&realName=1`. The base URL is stored as an environment variable (e.g., `REPORT_BASE_URL`). The `reportId` maps to `inspect_base.report_code` and `customerId` maps to `inspect_base.customer_id`.
- Privacy masking rules: phone numbers show first 3 + last 4 digits (middle masked); names show first character only (rest masked). These rules apply uniformly regardless of locale.
- The organization tree component and data scope filtering logic already implemented for device management (spec 003) will be reused and adapted for the report filtering context.
- The feature requires a new "检测报告" menu item to be added to the existing RBAC menu/permission system (`sa_menu` / `sa_role_menu`).
- Pagination follows the same server-side pattern used throughout the application (page number + page size query parameters).
- The feature targets desktop browser usage — mobile responsive design is not required for the initial version.
- Reports in `inspect_base` are managed by an external system — this feature only provides read access and navigation to report display pages.
