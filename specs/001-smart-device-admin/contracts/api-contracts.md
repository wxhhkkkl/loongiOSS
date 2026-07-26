# API Contracts: 三语智能设备管理后台

**Date**: 2026-07-18
**Base URL**: `/api/v1`

All endpoints require `Authorization: Bearer <JWT>` header (except login). Responses use unified envelope format:

```json
{
  "code": 200,
  "message": "success",
  "data": { ... },
  "timestamp": 1690000000000
}
```

Error response:

```json
{
  "code": 401,
  "message": "Unauthorized / 未授权 / No autorizado",
  "data": null,
  "timestamp": 1690000000000
}
```

## 1. Authentication

### POST /auth/login

```yaml
request:
  username: string (required)
  password: string (required)
  lang: string (optional, default "zh-CN")
response:
  data:
    token: string (JWT)
    user:
      id: long
      username: string
      realName: string
      langPref: string
      mustChangePwd: boolean
      roles: [{roleCode: string, roleName: string}]
errors:
  401: Invalid credentials
  423: Account locked (with lockedUntil timestamp)
```

### POST /auth/logout
Invalidates current JWT token.

### GET /auth/me
Returns current user info, roles, menus, and permissions.

```yaml
response:
  data:
    user: {id, username, realName, langPref}
    roles: [{roleCode, roleName}]
    menus: [{id, parentId, name, icon, routePath, children: [...]}]
    permissions: {menuId: [actions]}
```

### PUT /auth/change-password
```yaml
request:
  oldPassword: string
  newPassword: string
errors:
  400: New password does not meet complexity requirements
  403: Old password incorrect
```

## 2. User Management

### GET /users
```yaml
query:
  page: int (default 1)
  pageSize: int (default 10)
  keyword: string (optional, search username/realName)
  orgId: long (optional, filter by org)
response:
  data:
    records: [{id, username, realName, status, orgs, roles, createdAt}]
    total: long
    page: int
    pageSize: int
```

### POST /users
Creates user with initial password. Super admin only.

```yaml
request:
  username: string (required)
  realName: string (required)
  password: string (required, initial)
  orgIds: [long] (required, at least 1)
  roleIds: [long] (required, at least 1)
  langPref: string (optional, default "zh-CN")
errors:
  409: Username already exists
```

### PUT /users/{id}
Edit user (name, orgs, roles, status). Super admin only.

### PUT /users/{id}/unlock
Manually unlock a locked account. Super admin only.

## 3. Role Management

### GET /roles
```yaml
query: {page, pageSize, keyword, status}
response:
  data:
    records: [{id, roleName, roleCode, status, menuCount, userCount, createdAt}]
```

### POST /roles
```yaml
request:
  roleName: string (required)
  roleCode: string (required)
  menuPermissions: [{menuId: long, actions: string}]
errors:
  409: Role code already exists
```

### PUT /roles/{id}
Edit role name, menu permissions.

### DELETE /roles/{id}
```yaml
errors:
  409: Role has associated users (list user count)
```

## 4. Menu Management

### GET /menus
Returns full menu tree (for admin configuration).

```yaml
response:
  data: [{id, parentId, nameZh, nameEn, nameEs, icon, routePath, sortOrder, status, children: [...]}]
```

### POST /menus
Create menu item.

```yaml
request:
  parentId: long (optional, null = top-level)
  nameZh: string, nameEn: string, nameEs: string
  icon: string (optional)
  routePath: string (optional)
  sortOrder: int (default 0)
```

### PUT /menus/{id}
Edit menu item.

### PUT /menus/{id}/toggle
Enable/disable menu. Recursively affects children.

## 5. Organization Management

### GET /organizations
Returns full organization tree.

```yaml
response:
  data: [{id, orgName, orgCode, parentId, sortOrder, deviceCount, userCount, children: [...]}]
```

### POST /organizations
```yaml
request:
  orgName: string, orgCode: string
  parentId: long (optional)
  sortOrder: int (default 0)
errors:
  409: Org code already exists
```

### PUT /organizations/{id}
Edit org name, parent, sort order.

### DELETE /organizations/{id}
```yaml
errors:
  409: Org has sub-organizations or devices (list counts)
```

## 6. Device Management

### GET /devices
```yaml
query:
  page: int (default 1)
  pageSize: int (default 10)
  keyword: string (optional, search by name/model/id)
  orgId: long (optional, includes sub-orgs)
response:
  data:
    records: [{id, name, model, orgName, createdAt}]
```

### PUT /devices/{id}
Edit device name, model, organization assignment (logs change).

```yaml
request:
  name: string
  model: string
  orgId: long
```

### GET /devices/{id}/change-logs
Returns organization change history for a device.

## 7. Report Management (Read-Only)

### GET /reports
```yaml
query:
  page: int, pageSize: int
  deviceId: string (optional)
  orgId: long (optional, includes sub-orgs)
  startDate: date (optional)
  endDate: date (optional)
response:
  data:
    records: [{id, reportNo, deviceName, orgName, detectTime, totalScore}]
```

### GET /reports/{id}
Report detail with inspection items and scores.

```yaml
response:
  data:
    report: {id, reportNo, deviceName, orgName, detectTime, totalScore}
    items: [{itemCode, itemName, unit, detectValue, score}]
```

## 8. Dashboard (Statistics)

### GET /dashboard/device-summary
```yaml
query:
  orgId: long (optional, filtered by user's org scope)
  period: string (today/week/month/custom)
  startDate: date (required if period=custom)
  endDate: date (required if period=custom)
response:
  data:
    totalDevices: long
    devicesByOrg: [{orgName, count}]
    trend: [{date, count}]
```

### GET /dashboard/detection-summary
```yaml
query: {orgId, period, startDate, endDate}
response:
  data:
    totalInspections: long
    avgScore: double
    trend: [{date, count, avgScore}]
    topDevices: [{deviceName, count}]
```

## Status Codes

| Code | Meaning |
|------|---------|
| 200 | Success |
| 400 | Validation error |
| 401 | Not authenticated |
| 403 | No permission |
| 404 | Resource not found |
| 409 | Conflict (duplicate/locked/children exist) |
| 423 | Account locked |
| 500 | Server error |
