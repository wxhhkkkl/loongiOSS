# Implementation Plan: Dashboard Statistics

**Branch**: `006-dashboard-stats` | **Date**: 2026-07-26 | **Spec**: [spec.md](./spec.md)

## Summary

增强现有数据看板：三个 KPI 统计卡片（设备数/报告数/客户数）+ 两条时间趋势图（报告/客户），全部受 RBAC 数据范围限制。统计从 `inspect_base` 和 `sa_device_org` 实时聚合，不创建新表。

## Technical Context

**Language/Version**: Python 3.11+ (backend), TypeScript 5.x (frontend)
**Primary Dependencies**: FastAPI, SQLAlchemy 2.x, Vue 3, Element Plus, ECharts
**Storage**: MySQL — `platform` 数据库，复用 `inspect_base`、`sa_device_org` 表
**Testing**: pytest (backend)
**Project Type**: Web application — 增强已有 dashboard
**Constraints**: RBAC 数据范围不可绕过；dept_id=225671 全局过滤；各 KPI 独立容错

## Constitution Check

| 原则 | 状态 |
|------|------|
| I. TDD | ✅ PASS — 后端 service 先写测试 |
| II. Code Readability | ✅ PASS — 复用 org_filter 等已有模块 |
| III. Key Comments | ✅ PASS — 聚合查询逻辑需要中文注释 |
| Technical Standards | ✅ PASS |
| Workflow | ✅ PASS |

## Project Structure

```text
smart-admin/backend/app/
├── api/dashboard.py                  # [修改] 增强 GET /dashboard
├── services/dashboard_service.py     # [重写] RBAC 聚合 + 趋势
└── tests/
    ├── unit/test_dashboard_service.py  # [修改]
    └── api/test_dashboard.py           # [修改]

smart-admin/frontend/src/
├── views/dashboard/DashboardPage.vue   # [重写] KPI卡片 + 趋势图
├── api/dashboard.ts                    # [修改] 新增类型
└── i18n/ (3 files)                      # [修改] dashboard keys
```
