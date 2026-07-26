# Quickstart: Inspection Report Management

**Feature**: [spec.md](./spec.md) | **Plan**: [plan.md](./plan.md)

## 环境配置

在 `smart-admin/backend/.env` 中新增以下变量：

```bash
# 现有变量（不变）
DATABASE_URL=mysql+aiomysql://lonngioss:Wxhhkkkl4ever@rm-2zes2oiph34p51sz94o.mysql.rds.aliyuncs.com:3306/platform
CONFIG_DATABASE_URL=mysql+aiomysql://lonngioss:Wxhhkkkl4ever@rm-2zey1jy5w175l8kl33o.mysql.rds.aliyuncs.com:3306/kj_fastplus

# 检测报告模块新增
DEPT_ID=225671
REPORT_BASE_URL=https://kj101.jiankangzhan.com/common.html
```

## 快速验证步骤

### 1. 启动后端

```bash
cd smart-admin/backend
pip install -r requirements.txt
uvicorn app.main:app --reload
```

### 2. 启动前端

```bash
cd smart-admin/frontend
npm install
npm run dev
```

### 3. 验证功能

| 步骤 | 操作 | 预期结果 |
|------|------|----------|
| 1 | 浏览器打开 `http://localhost:5173`，用 admin 登录 | 登录成功，左侧菜单显示"检测报告" |
| 2 | 点击"检测报告"菜单 | 页面左侧显示组织树，右侧显示报告表格（前 20 条） |
| 3 | 点击组织树中任意节点 | 报告列表过滤为该组织及其子组织下设备的报告 |
| 4 | 输入开始日期和结束日期，点击查询 | 报告列表按时间范围过滤 |
| 5 | 在 SN 搜索框输入序列号（部分匹配） | 报告列表按 SN 模糊匹配过滤 |
| 6 | 同时应用组织 + 时间 + SN 筛选 | 三个条件 AND 组合过滤 |
| 7 | 查看表格中手机号列 | 显示为脱敏格式 "138****5678" |
| 8 | 查看表格中姓名列 | 显示为脱敏格式 "张*" |
| 9 | 点击某条报告的"查看"按钮 | 新标签页打开报告展示页面 |
| 10 | 用非 admin 用户登录（仅有子组织权限） | 组织树只显示授权范围，报告列表只显示该范围设备报告 |
| 11 | 断开数据库连接（修改 .env 中 DATABASE_URL 为错误地址） | 报告页面显示友好错误提示，设备管理页面不受影响 |
| 12 | 直接调用 API（curl/Postman）获取报告数据 | 返回 JSON 中 mobile 和 name 字段已脱敏 |

### 4. 验证数据隔离

```bash
# 创建测试用户，仅分配"华东区"组织权限
# 登录后验证：只能看到华东区下设备的报告，看不到华北区设备的报告
# super admin (user_id=1) 可看到 dept_id=225671 的所有报告
```

### 5. 验证只读约束

```bash
# 尝试通过 API 修改 inspect_base 数据
# PUT /api/v1/reports/xxx → 应返回 405 Method Not Allowed
# POST /api/v1/reports → 应返回 405 Method Not Allowed
# DELETE /api/v1/reports/xxx → 应返回 405 Method Not Allowed
```

## 关键文件索引

| 文件 | 说明 |
|------|------|
| `backend/app/config.py` | DEPT_ID、REPORT_BASE_URL 配置 |
| `backend/app/models/old/inspect_base.py` | inspect_base 表反射 |
| `backend/app/services/report_service.py` | 报告查询 + RBAC 过滤 + PII 脱敏 |
| `backend/app/api/reports.py` | 报告 API 端点 |
| `backend/app/schemas/report.py` | 报告响应 schema |
| `backend/app/utils/pii.py` | PII 脱敏工具函数 |
| `backend/app/security/org_filter.py` | RBAC 数据范围过滤（复用已有） |
| `frontend/src/api/reports.ts` | 前端报告 API |
| `frontend/src/views/report/ReportList.vue` | 报告列表页面（重写） |
| `frontend/src/components/OrgTreePanel.vue` | 组织树面板（复用已有） |
