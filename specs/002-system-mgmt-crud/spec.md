# Feature Specification: System Management Module Enhancement

**Feature Branch**: `002-system-mgmt-crud`
**Created**: 2026-07-19
**Status**: Draft
**Input**: User description: "完善系统管理模块内的功能， 都使用新的表，而不使用原来的用户结构，在新的结构里面实现 用户管理的新增修改删除、角色的新增修改删除、组织的新增修改删除，菜单管理没有新增功能直接操作数据库；用户和角色之间的关联、用户和组织的关联，角色和菜单之间的关联；组织有一个默认的顶部组织名字叫LOONGQI。用户登陆后只能看到角色权限的菜单和当前组织以及下级组织。"

## Clarifications

### Session 2026-07-19

- Q: Should an administrator be able to reset another user's password? → A: Admin can set a new password directly without forcing a change on next login.
- Q: Should the system prevent an administrator from deleting their own account? → A: Self-deletion is prevented entirely — admins cannot delete themselves.
- Q: When an admin disables a role, what happens to users with that role? → A: Roles cannot be disabled — only deleted. The status field on sa_role is unused; roles are either active or removed.
- Q: If Admin A created User B and Admin A is deleted, what happens to `created_by`? → A: Prevent deletion of any user who has created other users.

## User Scenarios & Testing *(mandatory)*

### User Story 1 - Administrator manages users with role and organization assignment (Priority: P1)

As a system administrator, I need to create, update, and delete user accounts in the new user table (sa_user), assign each user to one or more roles (via sa_user_role) and one or more organizations (via sa_user_org), so that I can control who has access to the system and what data they can see.

**Why this priority**: User management is the foundation of system access control. Without it, no other module can function securely.

**Independent Test**: Can be fully tested by creating a new user with role and org assignments, logging in as that user to verify access, updating the user's information, and deleting the user.

**Acceptance Scenarios**:

1. **Given** an admin is logged in, **When** they create a new user with username, real name, password, one or more role assignments, and one or more organization assignments, **Then** the user is persisted to sa_user with corresponding entries in sa_user_role and sa_user_org.
2. **Given** an admin views the user list, **When** they search by username or real name with pagination, **Then** matching users are returned with their assigned roles and organizations.
3. **Given** a user exists, **When** the admin updates the user's real name, password, status, roles, or organizations, **Then** the changes are reflected in the database and old role/org assignments are replaced.
6. **Given** a user exists, **When** the admin sets a new password for the user, **Then** the password is hashed and stored; the user can continue using the account with the new password without being forced to change it.
4. **Given** a user exists with no critical dependencies, **When** the admin deletes the user, **Then** the user record and all associated sa_user_role and sa_user_org records are removed.
5. **Given** an admin attempts to create a user with a duplicate username, **When** the request is submitted, **Then** the system rejects it with a clear error message indicating the username already exists.

---

### User Story 2 - Administrator manages roles with menu permissions (Priority: P1)

As a system administrator, I need to create, update, and delete roles, and assign menu permissions (view/create/edit/delete actions) to each role via sa_role_menu, so that I can define fine-grained access control policies.

**Why this priority**: RBAC is the core security mechanism. Roles define what users can see and do.

**Independent Test**: Can be fully tested by creating a role with specific menu permissions, assigning it to a user, and verifying the user sees only permitted menus and can only perform permitted actions.

**Acceptance Scenarios**:

1. **Given** an admin is logged in, **When** they create a new role with a unique role code, role name, and a list of menu permissions (menu_id + actions), **Then** the role is persisted to sa_role with corresponding entries in sa_role_menu.
2. **Given** roles exist, **When** the admin views the role list with pagination and keyword search, **Then** matching roles are returned with their assigned menu permissions.
3. **Given** a role exists, **When** the admin updates the role name or replaces the menu permission list, **Then** old sa_role_menu entries are removed and new ones are inserted.
4. **Given** a role has users assigned, **When** the admin attempts to delete it, **Then** the system rejects the deletion with an error indicating the role is in use.
5. **Given** a role has no users assigned, **When** the admin deletes it, **Then** the role and all its sa_role_menu records are removed.

---

### User Story 3 - Administrator manages organization hierarchy (Priority: P2)

As a system administrator, I need to manage an organization tree (sa_organization) with a default root organization named "LOONGQI", create/update/delete child organizations, so that the organization structure reflects the company's actual reporting hierarchy for data isolation purposes.

**Why this priority**: Organization structure is the basis for data scoping. It depends on user and role management being in place but is essential for multi-org deployments.

**Independent Test**: Can be fully tested by viewing the org tree starting from "LOONGQI", adding sub-organizations, updating org details, and deleting a leaf organization.

**Acceptance Scenarios**:

1. **Given** the system is initialized, **When** an admin views the organization tree, **Then** "LOONGQI" is always present as the root organization (created via seed data if not already present).
2. **Given** the root org "LOONGQI" exists, **When** the admin creates a child organization with org name and org code, **Then** it is added under the specified parent with a unique org code.
3. **Given** an organization exists, **When** the admin updates its name or sort order, **Then** the changes are persisted.
4. **Given** a leaf organization with no children, **When** the admin deletes it, **Then** the organization is removed.
5. **Given** an organization has child organizations, **When** the admin attempts to delete it, **Then** the system rejects the deletion with an error indicating children exist.
6. **Given** an admin creates an organization with a duplicate org code, **When** the request is submitted, **Then** the system rejects it with a clear error.

---

### User Story 4 - Role-based menu visibility and organization-scoped data access (Priority: P1)

As a logged-in user, I should only see the sidebar menus that my assigned roles have permission to access (via sa_role_menu), and when viewing devices or reports, I should only see data belonging to my assigned organizations and their sub-organizations (hierarchy-based scoping), so that data access is properly restricted.

**Why this priority**: This is the core security requirement — without proper access control, the entire authorization model is meaningless.

**Independent Test**: Create two users with different roles and org assignments. Log in as each and verify they see different menus and different data scopes.

**Acceptance Scenarios**:

1. **Given** a user is assigned role "Viewer" with read-only menu permissions, **When** they log in, **Then** they see only the menus permitted by "Viewer" role in the sidebar and cannot access pages outside their permission set.
2. **Given** a user is assigned to organization "Shanghai", **When** they view the device list, **Then** they see only devices belonging to "Shanghai" and its sub-organizations, not devices from sibling or parent organizations.
3. **Given** a super admin (user id=1), **When** they log in, **Then** they see all menus and all data across all organizations.
4. **Given** a user has multiple roles, **When** determining menu visibility, **Then** the union of all permitted menus from all roles is shown.
5. **Given** a user has menu permission but the menu is disabled (status=0), **When** menus are loaded, **Then** disabled menus are not shown regardless of permission.

---

### User Story 5 - Menu management via direct database operations (Priority: P3)

As a system administrator, I manage the menu structure (sa_menu) directly in the database rather than through the admin UI. The API provides read-only access to the menu tree for the frontend to render, but all create/update/delete operations on menus are performed via SQL scripts or database tools.

**Why this priority**: Menu structure changes are infrequent and require careful planning. Direct database management is an intentional design choice for stability.

**Independent Test**: Execute SQL INSERT/UPDATE/DELETE on sa_menu, then verify the API returns the updated menu tree correctly.

**Acceptance Scenarios**:

1. **Given** menus exist in sa_menu, **When** any authenticated user requests the menu tree, **Then** the API returns the complete hierarchical tree with trilingual names, icons, and route paths.
2. **Given** a new menu is inserted directly into sa_menu, **When** the menu tree is requested, **Then** the new menu appears in the correct position within the tree (sorted by sort_order).
3. **Given** a menu is disabled (status=0) via direct database update, **When** a non-admin user requests their menus, **Then** the disabled menu and its children are excluded.

---

### Edge Cases

- What happens when a user with no role assignments logs in? → No menus are shown; the user sees an empty sidebar.
- What happens when a user with no organization assignments views data? → No devices or reports are visible (empty lists).
- What happens when the last admin role is deleted? → System should prevent deletion of roles that would leave the system without any admin.
- What happens when creating a user with an empty role list? → The system should require at least one role.
- What happens when creating a user with an empty org list? → The system should require at least one organization.
- What happens when a user's only role is deleted? → The user loses all menu access but can still log in; an admin must reassign roles.
- What happens when an admin attempts to delete their own account? → The system rejects the request with an error ("cannot delete yourself").
- What happens when trying to delete a user who has created other users? → The system rejects the deletion with an error.
- What happens when the "LOONGQI" root org is deleted? → The system prevents deletion of the root organization.
- What happens when navigating to a route the user's roles do not permit? → The frontend should show an "access denied" page or redirect.

## Requirements *(mandatory)*

### Functional Requirements

**User Management (sa_user + sa_user_role + sa_user_org)**

- **FR-001**: System MUST support creating users with fields: username, real name, password, language preference, role assignments (list), and organization assignments (list).
- **FR-002**: System MUST validate that username is unique before creating a user.
- **FR-003**: System MUST hash passwords using bcrypt before storing in sa_user.
- **FR-004**: System MUST support updating a user's real name, password, status (enabled/disabled), language preference, role assignments, and organization assignments.
- **FR-005**: When updating role assignments, system MUST remove all existing sa_user_role entries for the user and insert the new set.
- **FR-006**: When updating organization assignments, system MUST remove all existing sa_user_org entries for the user and insert the new set.
- **FR-007**: System MUST support deleting a user, cascading to remove all associated sa_user_role and sa_user_org records. System MUST reject self-deletion and MUST reject deletion of users who have created other users (referenced via `created_by`).
- **FR-008**: System MUST support listing users with pagination and keyword search (username, real name).
- **FR-009**: System MUST not expose password hashes in any API response.
- **FR-010**: System MUST support account unlock (reset login_fail_count and locked_until).
- **FR-011**: System MUST require at least one role and one organization when creating a user.

**Role Management (sa_role + sa_role_menu)**

- **FR-012**: System MUST support creating roles with role name, role code (unique), and a list of menu permissions (each with menu_id and actions string).
- **FR-013**: System MUST support updating role name and replacing the entire menu permission list.
- **FR-014**: System MUST support deleting a role only when no users are assigned to it. Role disabling is not supported — roles are either active or removed.
- **FR-015**: System MUST support listing roles with pagination and keyword search (role name, role code). Only active (non-deleted) roles are returned.
- **FR-016**: System MUST return assigned menu permissions for each role in list/detail views.

**Organization Management (sa_organization)**

- **FR-017**: System MUST seed a default root organization with name "LOONGQI" and code "LOONGQI" if it does not already exist.
- **FR-018**: System MUST support creating child organizations under any existing organization, with org name and unique org code.
- **FR-019**: System MUST support updating organization name and sort order.
- **FR-020**: System MUST support deleting a leaf organization (no children).
- **FR-021**: System MUST reject deletion of organizations that have child organizations.
- **FR-022**: System MUST reject deletion of the root "LOONGQI" organization.
- **FR-023**: System MUST return the organization tree in hierarchical (parent-child) structure, ordered by sort_order.

**Menu Management (sa_menu — read-only via API)**

- **FR-024**: System MUST provide a read-only API endpoint returning the full menu tree (all menus, including disabled ones) for admin menu management views.
- **FR-025**: System MUST NOT provide API endpoints for creating, updating, or deleting menus — these operations are performed directly in the database.
- **FR-026**: Menu tree nodes MUST include: id, parent_id, trilingual names (name_zh, name_en, name_es), icon, route_path, sort_order, status.

**Role-Based Menu Visibility**

- **FR-027**: When a user logs in, system MUST return only the menus that the user's roles have permission to access (via sa_role_menu), except for the super admin (user id=1) who sees all active menus.
- **FR-028**: System MUST exclude disabled menus (status=0) from the user's visible menu tree.
- **FR-029**: When a user has multiple roles, the visible menus MUST be the union of all permitted menus across all roles.
- **FR-030**: System MUST also return per-menu action permissions (view, create, update, delete) for the frontend to control button visibility.

**Organization-Scoped Data Access**

- **FR-031**: When a non-admin user queries devices or reports, the system MUST filter results to only show data belonging to the user's assigned organizations and their sub-organizations (hierarchy LIKE pattern).
- **FR-032**: The super admin (user id=1) MUST see data across all organizations without filtering.

## Success Criteria *(mandatory)*

### Measurable Outcomes

- **SC-001**: Administrators can create a new user with role and organization assignments in under 1 minute.
- **SC-002**: Administrators can create a new role with menu permissions in under 30 seconds.
- **SC-003**: Administrators can create a new organization under the hierarchy in under 30 seconds.
- **SC-004**: Users logging in see only their role-permitted menus — zero unauthorized menus are displayed.
- **SC-005**: Users viewing device/report lists see only data from their assigned organizations and sub-organizations — zero data leakage across organization boundaries.
- **SC-006**: Role changes take effect immediately on the next user login without requiring server restart.
- **SC-007**: 100% of user management, role management, and organization management operations complete without server errors under normal usage.

## Key Entities

- **User (sa_user)**: System user with username, hashed password, real name, language preference, account status, login failure tracking, and lockout support. Linked to Roles via sa_user_role and to Organizations via sa_user_org.
- **Role (sa_role)**: Named role with unique code. Linked to Users via sa_user_role and to Menus via sa_role_menu with per-menu action permissions.
- **Menu (sa_menu)**: Hierarchical menu item with trilingual names, icon, route path, sort order, and status. Managed directly in database. Linked to Roles via sa_role_menu.
- **Organization (sa_organization)**: Hierarchical organization node with name, unique code, parent reference, and sort order. Root node is always "LOONGQI". Linked to Users via sa_user_org.
- **User-Role Association (sa_user_role)**: Many-to-many link between users and roles.
- **User-Organization Association (sa_user_org)**: Many-to-many link between users and organizations.
- **Role-Menu Association (sa_role_menu)**: Many-to-many link between roles and menus, with an actions field (comma-separated permission list: view,create,update,delete).

## Assumptions

- The existing JWT authentication and password hashing infrastructure (passlib/bcrypt) will be reused as-is.
- The existing database connection and SQLAlchemy async session management will be reused.
- Menu data is pre-seeded via sql/seed-sa.sql and maintained by DBAs directly in the database.
- The frontend already supports the API response format (ApiResponse envelope with code/message/data).
- "Super admin" is defined as the user with id=1 (created by seed data as "admin").
- Organization hierarchy for data scoping uses the existing LIKE pattern on a hierarchy path field, consistent with the legacy system's org_filter mechanism.
- Multi-language support (zh-CN, en, es) applies to menu names and API error messages only; organization names and role names are stored in a single language.
- The device and report modules (reading from legacy ne/ne_reportver tables) are already implemented and only need org-scoping to be verified/refined.
