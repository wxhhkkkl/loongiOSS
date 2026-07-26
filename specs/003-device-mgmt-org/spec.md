# Feature Specification: Device Management with Organization Tree & Data Scope

**Feature Branch**: `003-device-mgmt-org`
**Created**: 2026-07-20
**Status**: Draft
**Input**: User description: "设备管理页面需要左侧菜单左边有一个组织结构树，用户只能看到自己数据范围内的设备列表；加一个设备管理的菜单，可以配置设备和组织结构有关联，更改设备的名称（old db），更改设备的报告语言（新表），查看设备的二维码和配置信息（另一个库叫设备配置库，需要重新设置）；设备只显示company_id=225671 的设备，这个id放在.env里面。"

## Clarifications

### Session 2026-07-20

- Q: 设备配置库的表结构？ → A: 配置库为独立 MySQL 实例 `rm-2zey1jy5w175l8kl33o.mysql.rds.aliyuncs.com`，数据库名 `fast_plus`。二维码存储在 `tb_device_qr` 表，通过 `device_id`（对应 ne.ne_id）和 `qr_dept_id`（对应 company_id）关联，`qr_url` 字段存储二维码文本地址。设备配置信息在 `tb_upload_info` 和 `tb_device_upload` 两张表中。
- Q: 二维码的存储方式？ → A: 二维码存储为文本 URL 地址（`tb_device_qr.qr_url` 字段），前端直接通过 `<img>` 标签加载。
- Q: 设备配置库连接方式？ → A: 使用单个 `CONFIG_DATABASE_URL` 环境变量配置完整连接字符串（与现有 `DATABASE_URL` 风格一致）。

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Organization-tree-filtered device list with data scope enforcement (Priority: P1)

As a system user, I want to see a collapsible organization tree on the left side of the device management page, where clicking an organization node filters the device table to show only devices belonging to that organization (and its sub-organizations). The organizations I can see and the devices listed are restricted to my role's data scope — I should never see devices outside my authorized organizations.

**Why this priority**: Data isolation is the core security requirement. Without org-scoped device filtering, users could see devices they shouldn't. The org tree provides intuitive navigation and replaces the current flat dropdown filter.

**Independent Test**: Can be fully tested by logging in as a user with a specific org scope (e.g., "华南分公司"), verifying the org tree only shows authorized orgs, clicking an org node, and confirming the device table only lists devices under that org. Logging in as admin verifies all orgs and all devices are visible.

**Acceptance Scenarios**:

1. **Given** a user with data scope limited to "华东区" and its children, **When** they navigate to the device management page, **Then** the left sidebar shows an org tree containing only "华东区" and its sub-organizations, with the top-level org auto-selected and devices filtered accordingly.
2. **Given** the org tree is displayed, **When** the user clicks a parent org node, **Then** the device table refreshes to show devices belonging to that org and all its descendant orgs (downward cascade).
3. **Given** the org tree is displayed, **When** the user clicks a leaf org node, **Then** only devices belonging to that specific org are shown — parent orgs are not implicitly selected (no upward cascade).
4. **Given** a super admin (data_scope=all), **When** they view the device page, **Then** the org tree shows all organizations and the device list includes all devices (subject to the global company_id filter).
5. **Given** the device page is loaded, **When** no org is selected, **Then** the device list shows devices from all orgs within the user's data scope.

---

### User Story 2 - Edit device name and organization association (Priority: P2)

As an administrator, I want to edit a device's name (stored in the legacy `ne` table) and reassign the device to a different organization, so that device information stays accurate and devices are correctly categorized under their managing organization.

**Why this priority**: Device naming and org assignment are the most common administrative operations. Without this, device records become stale and mis-categorized.

**Independent Test**: Can be fully tested by opening a device's edit dialog, changing its name and org, saving, and verifying the new name appears in the list and the device now shows under the new org in filtered views. The org change is also recorded in the change log.

**Acceptance Scenarios**:

1. **Given** an admin views the device list, **When** they click "Edit" on a device, **Then** an edit dialog opens showing the current device name, assigned organization, and report language.
2. **Given** the edit dialog is open, **When** the admin changes the device name and saves, **Then** the name is updated in the legacy `ne` table and the list refreshes.
3. **Given** the edit dialog is open, **When** the admin changes the device's organization and saves, **Then** the org association (`company_id`) is updated in the `ne` table and a change log entry is created in `sa_device_change_log` recording the old org, new org, and operator.
4. **Given** an admin changes a device's organization, **When** the device was previously visible under Org A, **Then** after the change, it appears under Org B instead and no longer appears in Org A's filtered view.

---

### User Story 3 - Set device report language (Priority: P3)

As an administrator, I want to configure the report language for each device, stored in a new database table, so that inspection reports generated for a device use the correct language (Chinese, English, or Spanish).

**Why this priority**: Multi-language report generation is a business requirement for international deployments, but depends on the device list and editing foundation being in place first.

**Independent Test**: Can be fully tested by editing a device, selecting a report language (e.g., "English"), saving, re-opening the edit dialog, and confirming the language selection persists.

**Acceptance Scenarios**:

1. **Given** the device edit dialog is open, **When** the admin selects a report language (zh-CN, en, or es), **Then** the language preference is saved to the new `sa_device_config` table (storing the language code directly).
2. **Given** a device has no report language set, **When** the edit dialog opens, **Then** the language field defaults to the system default (zh-CN).
3. **Given** a device's report language is changed, **When** an inspection report is generated for that device, **Then** the report uses the configured language version.

---

### User Story 4 - View device QR code and configuration from device config database (Priority: P4)

As an administrator, I want to view a device's QR code (stored as a URL in `tb_device_qr.qr_url`) and configuration details from the `fast_plus` configuration database, so that I can access hardware-level settings and share device identification via QR code without switching systems.

**Why this priority**: This is a convenience feature that consolidates information from an external system into the admin panel. It depends on the external database being accessible.

**Independent Test**: Can be fully tested by clicking "View Config" on a device, verifying the system queries the `fast_plus` database, retrieves the QR code URL from `tb_device_qr` and config data from `tb_upload_info` / `tb_device_upload`, and displays the QR code image and configuration key-value pairs.

**Acceptance Scenarios**:

1. **Given** a device exists in the legacy `ne` table, **When** the admin clicks "View Config" on that device, **Then** the system queries `fast_plus.tb_device_qr` by `device_id` and `qr_dept_id` for the QR code URL, and queries `tb_upload_info` / `tb_device_upload` for configuration data.
2. **Given** a QR code URL is found for the device, **When** the config dialog opens, **Then** the QR code image is displayed using the URL from `qr_url` along with relevant configuration parameters.
3. **Given** no QR code or config data exists for the device, **When** the admin opens the config dialog, **Then** a clear message indicates "No configuration data available" without errors.

---

### Edge Cases

- What happens when the org tree is empty (no orgs assigned to user's role)? The device list should be empty with a clear message.
- What happens when a device's `company_id` is null or doesn't match any org in the tree? The device should be hidden from the list (filtered out by the global company_id constraint).
- What happens when the `ne` table is unavailable? The system should gracefully degrade with a clear error message rather than crashing.
- What happens when the `fast_plus` config database connection fails? QR code and config views should show a connection error without affecting the main device list or other pages.
- What happens when a user tries to edit a device but lacks permission? The edit button should be disabled or hidden based on role menu permissions.
- What happens when the `COMPANY_ID` environment variable is not set? The system should raise a configuration error on startup.

## Requirements *(mandatory)*

### Functional Requirements

- **FR-001**: System MUST display a collapsible organization tree panel on the left side of the device management page, showing only organizations within the current user's data scope.
- **FR-002**: System MUST implement one-way cascade for the org tree — selecting a parent org auto-includes all descendant orgs in the device filter; selecting all children does NOT auto-select the parent.
- **FR-003**: System MUST filter the device list based on the selected organization node, showing devices whose organization belongs to the selected org or its descendants.
- **FR-004**: System MUST restrict all device queries to only return devices where `company_id` equals the value of the `COMPANY_ID` environment variable (default: 225671).
- **FR-005**: System MUST enforce data scope isolation — each user sees only devices belonging to organizations within their role's authorized org scope (via sa_role_org).
- **FR-006**: System MUST provide a two-column page layout: a fixed-width org tree panel (240px) on the left, and the device table occupying the remaining space on the right.
- **FR-007**: Users MUST be able to edit a device's name, with changes written directly to the legacy `ne` table.
- **FR-008**: Users MUST be able to change a device's organization assignment (`company_id` in the `ne` table), with each change logged to `sa_device_change_log` (recording old org, new org, operator ID, and timestamp).
- **FR-009**: Users MUST be able to select a report language per device, with the selection stored directly in a new `sa_device_config` table (field: `report_language`, values: zh-CN/en/es).
- **FR-010**: Available report languages MUST be zh-CN, en, es, stored as language codes in `sa_device_config.report_language`.
- **FR-011**: System MUST connect to the `fast_plus` database on a separate MySQL instance using a `CONFIG_DATABASE_URL` environment variable (containing host, port, database name, and credentials).
- **FR-012**: System MUST query `tb_device_qr` (by `device_id` = ne.ne_id, `qr_dept_id` = ne.company_id) to retrieve the QR code URL (`qr_url` field) and display it as an image.
- **FR-013**: System MUST query `tb_upload_info` and `tb_device_upload` tables in the `fast_plus` database to retrieve device configuration parameters, displayed as key-value pairs.
- **FR-014**: System MUST handle external database connection failures gracefully — showing user-friendly error messages in the config dialog without affecting the main device list or other pages.
- **FR-015**: System MUST require "设备管理" menu permission (via existing RBAC) to access the device management page and its features.

### Key Entities

- **Device (from legacy `ne` table)**: Physical inspection device. Key fields: `ne_id` (PK), `ne_no` (serial number), `device_name`, `company_id` (org reference), `hierarchy` (org path), `ne_model_id`, `create_date`.
- **Device Config (new `sa_device_config` table)**: Per-device configuration in platform DB. Fields: `id` (PK), `device_id` (maps to ne.ne_id), `report_language` (zh-CN/en/es, default zh-CN), `created_at`, `updated_at`.
- **Organization (from `sa_organization`)**: Org hierarchy node. Key fields: `id`, `org_name`, `org_code`, `parent_id` (self-referencing).
- **Device Change Log (`sa_device_change_log`)**: Org reassignment audit trail. Fields: `device_id`, `from_org`, `to_org`, `changed_by`, `changed_at`.
- **Device QR (external `fast_plus.tb_device_qr`)**: QR code storage. Fields: `device_id` (maps to ne.ne_id), `qr_dept_id` (maps to ne.company_id), `qr_url` (text URL to QR code image).
- **Device Upload (external `fast_plus.tb_device_upload`)**: Device-specific upload/configuration records. Joined to ne via `device_id`. Schema to be reflected at runtime.
- **Device Upload Info (external `fast_plus.tb_upload_info`)**: Device configuration parameters. Joined to `tb_device_upload` via `u_id`. Schema to be reflected at runtime.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: Users can locate devices under a specific organization in under 10 seconds using the org tree navigation.
- **SC-002**: Device list filtering by organization returns results within 3 seconds for datasets up to 10,000 devices.
- **SC-003**: 100% of users see only devices within their authorized organizational scope — no data leakage across org boundaries.
- **SC-004**: Device name and org edits are persisted and visible in the list within 2 seconds of saving.
- **SC-005**: Organization reassignment changes are logged with 100% accuracy (every change produces exactly one audit record).
- **SC-006**: QR code image loads and displays within 5 seconds when the `fast_plus` database is available.
- **SC-007**: When the `fast_plus` database is unreachable, the system shows an error in under 10 seconds without affecting the device list.

## Assumptions

- The legacy `ne` table resides in the same MySQL instance as the platform database (same DATABASE_URL) and is read-accessible; `ne` is also writable for device name and org updates.
- The `fast_plus` database is on a separate MySQL instance (`rm-2zey1jy5w175l8kl33o.mysql.rds.aliyuncs.com`) accessible from the application server.
- QR codes are stored as text URLs in `tb_device_qr.qr_url` — the system displays them via `<img>` tags without generating or storing QR images.
- Report language is stored directly as a language code (zh-CN/en/es) in the new `sa_device_config` table, independent of the legacy `ne_reportver` table.
- The `company_id` in the legacy `ne` table maps to organizations for device-to-org filtering.
- The org tree one-way cascade behavior matches the pattern already implemented in the role management organization selector.
- Device management page access is controlled via existing RBAC menu permissions (menu items under "设备管理" in sa_menu).
- The `COMPANY_ID` filter is a global constant applied to all device queries — it is not user-configurable.
- The existing device list API and service layer will be extended rather than rewritten.
- The `tb_upload_info` and `tb_device_upload` schemas in `fast_plus` will be reflected at runtime (same pattern as the existing `ne` table reflection), since exact column definitions may vary.
