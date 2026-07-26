# Quickstart: Device Management with Organization Tree

**Feature**: [spec.md](./spec.md) | **Plan**: [plan.md](./plan.md)

## 环境配置

在 `smart-admin/backend/.env` 中确认以下变量：

```bash
# 主库（已有）
DATABASE_URL=mysql+aiomysql://user:pass@host1:3306/platform

# 配置库（新增）
CONFIG_DATABASE_URL=mysql+aiomysql://user:pass@host2:3306/fast_plus

# 设备过滤（新增）
COMPANY_ID=225671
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
| 1 | 浏览器打开 `http://localhost:5173`，用 admin 登录 | 登录成功，左侧菜单显示"设备管理" |
| 2 | 点击"设备管理" → "设备列表" | 页面左侧显示组织树，右侧显示设备表格 |
| 3 | 点击组织树中任意节点 | 设备列表过滤为该组织及其子组织的设备 |
| 4 | 点击设备行的"编辑"按钮 | 弹出编辑对话框，显示当前名称、组织、报告语言 |
| 5 | 修改设备名称，选择报告语言，保存 | 设备名称更新到 ne 表，语言设置保存到 sa_device_config 表 |
| 6 | 修改设备所属组织，保存 | 组织变更生效，sa_device_change_log 新增记录 |
| 7 | 点击设备行的"配置"按钮 | 弹窗显示二维码图片和硬件配置信息 |
| 8 | 用非 admin 用户登录（仅有子组织权限） | 组织树只显示授权范围，设备列表被过滤 |
| 9 | 断开配置库连接（修改 .env 中的错误地址） | 设备列表正常工作，配置弹窗显示友好错误提示 |

### 4. 验证数据隔离

```bash
# 创建测试用户，仅分配"华东区"组织权限
# 登录后验证：只能看到华东区设备，看不到华北区设备
```

## 关键文件索引

| 文件 | 说明 |
|------|------|
| `backend/app/config.py` | COMPANY_ID、CONFIG_DATABASE_URL 配置 |
| `backend/app/database.py` | 多数据库引擎配置 |
| `backend/app/models/config_db/` | 配置库反射模型 |
| `backend/app/services/device_service.py` | 设备 CRUD + 配置查询 |
| `backend/app/api/devices.py` | 设备 API 端点 |
| `backend/app/security/org_filter.py` | RBAC 数据范围过滤 |
| `frontend/src/views/device/DeviceList.vue` | 设备管理页面（重写） |
| `frontend/src/components/OrgTreePanel.vue` | 组织树面板组件 |
