# Feature Specification: Customer Management

**Feature Branch**: `005-customer-mgmt`
**Created**: 2026-07-26
**Status**: Clarified
**Input**: User description: "加一个用户管理模块，关联旧的数据库inspect_base里的customer_id，完后查找customer里面该id的信息，不能更改这个数据库的任何信息，使用dept_id字段等于225671来过滤所有的报告，完后不同的管理员只能看到自己的角色能管理的组织下的设备生成的报告的用户数据。用户管理列表需要有左侧的组织结构树，可以进行组织的筛选，也可以进行时间筛选；用户手机号和姓名都在返回的时候进行数据隐私的处理；"

## Clarifications

### Session 2026-07-26

- Q: Should the customer list table include additional profile fields beyond the basic 5? → A: Add age and sex columns — total 7 columns (customer ID, name, mobile, latest inspection date, report count, age, sex).

## User Scenarios & Testing *(mandatory)*

### User Story 1 - View customers with data scope enforcement (Priority: P1) 🎯 MVP

As an administrator, I want to view all customers who have generated inspection reports within my authorized organizational scope, so that I can understand who is using the inspection devices under my management without seeing customer data from organizations I don't control.

**Why this priority**: Data isolation is the fundamental security requirement. This story delivers the core value — a customer list filtered by dept_id=225671 and the user's RBAC data scope, bridging through `inspect_base.customer_id` to the `customer` table. It establishes the read-only data pipeline that all other stories depend on.

**Independent Test**: Can be fully tested by logging in as an admin with a specific org scope (e.g., "华东区"), navigating to the customer management page, and verifying the customer list only contains customers whose inspection reports are from devices under that admin's authorized organizations.

**Acceptance Scenarios**:

1. **Given** a user with data scope limited to "华南分公司" and its sub-organizations, **When** they navigate to the customer management page, **Then** the customer list displays only customers who have inspection reports (`inspect_base` records with `dept_id = 225671`) from devices belonging to "华南分公司" or its descendant orgs.
2. **Given** a super admin (data_scope=all), **When** they view the customer management page, **Then** all customers with reports matching `dept_id = 225671` are visible, regardless of which organization the device belongs to.
3. **Given** a user with no authorized organizations, **When** they navigate to the customer management page, **Then** the customer list is empty with a clear message indicating no authorized data is available.
4. **Given** a customer has multiple inspection reports, **When** the list is displayed, **Then** each customer appears only once (deduplicated by `customer_id`), showing their latest inspection date and total report count.

---

### User Story 2 - Filter customers by organization tree and time range (Priority: P2)

As an administrator, I want to filter the customer list using a left-side organization tree and a time range selector, so that I can quickly identify customers in specific regions or time periods.

**Why this priority**: Efficient navigation and search are essential for usability. The org tree and date filter reuse existing UI patterns already proven in the inspection report module.

**Independent Test**: Can be fully tested by loading the customer page, clicking different org nodes, and selecting a date range — each filter narrows the customer list accordingly.

**Acceptance Scenarios**:

1. **Given** the customer page is loaded with the org tree on the left, **When** the user clicks a parent org node, **Then** the customer list refreshes to show only customers whose reports are from devices under that org and all its descendant orgs (downward cascade).
2. **Given** the customer page is loaded, **When** the user clicks a leaf org node, **Then** only customers with reports from devices belonging to that specific org are displayed.
3. **Given** the customer list is displayed, **When** the user selects a start date and end date in the time range filter, **Then** only customers who have inspection reports within that date range are shown.
4. **Given** both org and date filters are applied, **When** the list refreshes, **Then** both conditions are combined with AND logic.
5. **Given** the customer list is filtered, **When** the user clears all filters, **Then** the customer list returns to the default state showing all customers within the user's data scope.

---

### User Story 3 - Data privacy protection for customer personal information (Priority: P3)

As a system security requirement, customer personal identifiable information (PII) — specifically mobile phone numbers and names from the `customer` table — must be masked when data is returned to the frontend, so that end-user privacy is protected.

**Why this priority**: Data privacy is a compliance and ethical requirement. It ranks after core viewing and filtering because those establish the data pipeline that privacy masking is applied to.

**Independent Test**: Can be fully tested by querying the customer API directly and verifying that phone numbers are partially masked ("138****5678") and names are partially masked ("张*"). Raw database values should never appear in any API response body.

**Acceptance Scenarios**:

1. **Given** a customer record has a mobile phone number "13812345678", **When** the data is returned via the API, **Then** the phone number appears as "138****5678" (first 3 and last 4 digits visible, middle 4 masked).
2. **Given** a customer record has a name "张三", **When** the data is returned via the API, **Then** the name appears as "张*" (first character visible, remaining characters masked).
3. **Given** a customer record has a null or empty phone number or name field, **When** the data is returned, **Then** the field remains null/empty without error.
4. **Given** the privacy masking is implemented server-side, **When** any API endpoint returns customer data containing PII, **Then** masking is applied before the response leaves the server — the frontend never receives raw PII values.

---

### Edge Cases

- What happens when a customer has no inspection reports within the dept_id=225671 scope? The customer should not appear in the list at all — only customers with at least one matching report are shown.
- What happens when the same customer_id appears in multiple `inspect_base` records (multiple reports)? The customer is deduplicated and shown as a single row, with aggregated metadata (latest inspection date, total report count).
- What happens when the `customer` table has no record matching a `customer_id` found in `inspect_base`? That customer_id should be skipped gracefully (excluded from results) rather than causing an error.
- What happens when the `inspect_base` or `customer` table is unreachable? The customer page should display a user-friendly error message without affecting other pages.
- What happens when the org tree is empty (no orgs assigned to user's role)? The customer list should display an empty state with a message.
- What happens with very large datasets (e.g., 100,000+ customer-report combinations)? The system uses server-side deduplication and pagination to limit each response to a manageable size.
- What happens when the customer table has a matching record but no mobile or name field? The PII masking applies only to non-empty values — nulls pass through as nulls.
- What happens when a user directly accesses the customer page URL without the required menu permission? The existing RBAC guard should return a 403 Forbidden response.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: System MUST query the legacy `inspect_base` table to obtain distinct `customer_id` values, filtered by `dept_id` equals a configurable value (default: 225671).
- **FR-002**: System MUST join the distinct `customer_id` values with the legacy `customer` table to retrieve customer information (name, mobile phone, and other available fields) — all interactions with both `inspect_base` and `customer` tables are strictly read-only SELECT queries.
- **FR-003**: System MUST enforce data scope isolation — each user sees only customers whose inspection reports come from devices belonging to organizations within their role's authorized org scope. The bridging path is: `inspect_base.device_id` → `ne` table → `sa_device_org.org_id` → intersect with user's authorized orgs.
- **FR-004**: System MUST deduplicate customers by `customer_id` — each customer appears only once in the list regardless of how many reports they have.
- **FR-005**: System MUST display a collapsible organization tree panel on the left side of the customer management page, showing only organizations within the current user's data scope.
- **FR-006**: System MUST filter the customer list based on the selected organization node, applying downward cascade (selected org plus all descendants).
- **FR-007**: System MUST provide a time range filter (start date and end date) that filters customers by their latest inspection report date within the range.
- **FR-008**: System MUST display the following columns in the customer list table: customer ID, customer name (masked), mobile phone (masked), age, sex, latest inspection date, total report count.
- **FR-009**: System MUST mask mobile phone numbers in all API responses — displaying only the first 3 and last 4 digits, with middle digits replaced by asterisks (e.g., "138****5678").
- **FR-010**: System MUST mask personal names in all API responses — displaying only the first character, with all remaining characters replaced by asterisks (e.g., "张*").
- **FR-011**: System MUST apply PII masking at the server/data layer — the frontend must never receive raw/unmasked phone numbers or names in any API response.
- **FR-012**: System MUST paginate the customer list using server-side pagination with a default of 20 records per page.
- **FR-013**: System MUST require the "客户管理" menu permission (via the existing RBAC system) to access the customer management page and all its API endpoints.
- **FR-014**: System MUST handle `inspect_base` or `customer` table unavailability gracefully — showing a user-friendly error on the customer page only, without affecting other application pages or features.
- **FR-015**: System MUST NOT modify any data in the `inspect_base` or `customer` tables under any circumstances — all interactions must be read-only SELECT queries.

### Key Entities

- **Inspection Report (from legacy `inspect_base` table, pre-existing)**: Source of `customer_id` and `device_id` for bridging. Key fields: `inspect_base_id`, `customer_id`, `device_id`, `dept_id`, `inspect_date`. Used to discover which customers have reports and link to organizations via device. **Read-only.**
- **Customer (from legacy `customer` table, pre-existing)**: End-user/customer information. Key logical attributes: `customer_id` (PK), `mobile` (phone number, PII), `name` (user name, PII), `age`, `sex`, and other profile fields. Display columns: customer ID, name, mobile, age, sex, latest inspection date, report count. **Read-only.**
- **Device (from legacy `ne` table, pre-existing)**: Used for RBAC bridging: `inspect_base.device_id` → `ne.ne_id` → `sa_device_org.org_id`. **Pre-existing, not modified.**
- **Organization (from `sa_organization`, pre-existing)**: Org hierarchy for tree display and data scope. **Pre-existing, not modified.**
- **Role-Org Mapping (from `sa_role_org`, pre-existing)**: Defines user's authorized org scope. **Pre-existing, not modified.**

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: Zero data leakage — 100% of API responses contain only customers whose reports are from organizations within the requesting user's authorized data scope.
- **SC-002**: Customer list with org tree filtering returns results within 3 seconds for datasets up to 50,000 unique customers.
- **SC-003**: 100% of mobile phone numbers and personal names returned by any customer API endpoint are masked — raw PII values never appear in responses.
- **SC-004**: The customer management page loads and displays the first page (20 records) within 5 seconds under normal operating conditions.
- **SC-005**: When the `inspect_base` or `customer` table is unreachable, the customer page displays a clear error message within 10 seconds, and all other application pages continue to function normally.

## Assumptions

- The `customer` table resides in the same `platform` database as `inspect_base` and `ne`, accessible via the existing `DATABASE_URL` connection — no new database engine is required.
- The `customer` table will be reflected at runtime following the same pattern used for `inspect_base`, `ne`, and `ne_reportver`. Exact column names and types will be discovered at reflection time.
- The `customer_id` field in `inspect_base` maps directly to the primary key of the `customer` table.
- Deduplication is done server-side: a subquery selects distinct `customer_id` values from `inspect_base` (already filtered by dept_id and RBAC), then joins to the `customer` table.
- PII masking rules follow the same pattern as the inspection report module: phone numbers show first 3 + last 4 digits, names show first character only.
- The organization tree component (`OrgTreePanel`) and data scope filtering logic already implemented for device management and inspection reports will be reused.
- The feature requires a new "客户管理" menu item to be added to the existing RBAC menu/permission system.
- Pagination follows the same server-side pattern used throughout the application.
- The feature targets desktop browser usage — mobile responsive design is not required for the initial version.
- The `customer` table is managed by an external system — this feature only provides read access.
