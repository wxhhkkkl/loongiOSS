# Quickstart: Customer Management

**Feature**: [spec.md](./spec.md) | **Plan**: [plan.md](./plan.md)

## 环境配置

无需新增环境变量。`DEPT_ID` 已在 004-inspection-report-mgmt 中添加。

```bash
# smart-admin/backend/.env（已有，无需修改）
DEPT_ID=225671
```

## 快速验证步骤

| 步骤 | 操作 | 预期结果 |
|------|------|----------|
| 1 | 启动后端 `uvicorn app.main:app --reload` | 启动成功，Swagger 中可见 `/api/v1/customers` |
| 2 | 启动前端 `npm run dev` | 启动成功 |
| 3 | admin 登录，导航到"数据管理" → "客户管理" | 页面左侧组织树，右侧客户表格（前 20 条） |
| 4 | 点击组织树节点 | 客户列表过滤为该组织下设备的客户 |
| 5 | 选择日期范围，点击查询 | 客户列表按最近检测日期过滤 |
| 6 | 检查手机号列 | 显示 "138****5678" 脱敏格式 |
| 7 | 检查姓名列 | 显示 "张*" 脱敏格式 |
| 8 | 检查年龄和性别列 | 显示实际值（不脱敏） |
| 9 | 检查报告数列 | 显示该客户的总报告数 |
| 10 | 用非 admin 用户登录 | 组织树和客户列表仅限于授权范围 |
| 11 | `curl /api/v1/customers` 验证 | JSON 中 mobile 和 name 已脱敏 |

## 关键文件索引

| 文件 | 说明 |
|------|------|
| `backend/app/models/old/customer.py` | customer 表反射 |
| `backend/app/services/customer_service.py` | 客户查询 + 去重 + 脱敏 |
| `backend/app/api/customers.py` | 客户 API 端点 |
| `backend/app/schemas/customer.py` | 客户响应 schema |
| `frontend/src/api/customers.ts` | 前端客户 API |
| `frontend/src/views/customer/CustomerList.vue` | 客户列表页面 |
