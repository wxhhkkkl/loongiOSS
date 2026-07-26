# Quickstart: Dashboard Statistics

## 验证步骤

| 步骤 | 操作 | 预期 |
|------|------|------|
| 1 | admin 打开 /dashboard | 3 个 KPI 卡片显示设备数/报告数/客户数 |
| 2 | 切换时间范围到"最近 7 天" | 趋势图刷新为 7 个日数据点 |
| 3 | 切换时间范围到"最近 90 天" | 趋势图切换为周粒度 |
| 4 | 自定义日期范围 | 图表按范围自动选择粒度 |
| 5 | 用有限权限用户登录 | KPI 数字仅反映授权范围 |
| 6 | 无数据的时间段 | 图表显示零点，不中断 |

## 关键文件

| 文件 | 说明 |
|------|------|
| `backend/app/services/dashboard_service.py` | 聚合查询 + RBAC |
| `backend/app/api/dashboard.py` | GET /dashboard |
| `frontend/src/views/dashboard/DashboardPage.vue` | KPI 卡片 + ECharts 趋势图 |
