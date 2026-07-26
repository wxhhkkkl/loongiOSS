# Implementation Plan: Customer Management

**Branch**: `005-customer-mgmt` | **Date**: 2026-07-26 | **Spec**: [spec.md](./spec.md)
**Input**: Feature specification from `/specs/005-customer-mgmt/spec.md`

## Summary

实现客户管理模块：通过 `inspect_base.customer_id` 关联 `customer` 表（只读），展示有检测报告的客户列表。客户去重（GROUP BY），附带最近检测日期和报告数聚合。使用 `dept_id = 225671` 全局过滤 + 设备-组织桥接 RBAC。前端左侧组织树 + 右侧客户表格 + 时间筛选，手机号和姓名服务端脱敏。

## Technical Context

**Language/Version**: Python 3.11+ (backend), TypeScript 5.x (frontend)
**Primary Dependencies**: FastAPI, SQLAlchemy 2.x (Core reflection + async ORM), Vue 3, Element Plus, Axios
**Storage**: MySQL — `platform` 数据库（`customer` + `inspect_base` + `ne` + `sa_*` 表），全部在同一 RDS 实例
**Testing**: pytest (backend), vitest (frontend)
**Target Platform**: Linux server (backend API), modern browsers (frontend SPA)
**Project Type**: Web application (FastAPI backend + Vue 3 frontend)
**Performance Goals**: 50k 唯一客户 <3s（含 org 筛选），首页加载 <5s
**Constraints**: `inspect_base` 和 `customer` 严格只读；RBAC 数据权限不可绕过；手机号/姓名服务端脱敏；客户按 `customer_id` 去重
**Scale/Scope**: ~50k 唯一客户，3 个用户故事

## Constitution Check

| 原则 | 状态 | 说明 |
|------|------|------|
| I. TDD | ✅ PASS | 每个后端 service 和 API 端点先写测试 |
| II. Code Readability | ✅ PASS | 遵循现有命名和代码风格；复用 utils/pii.py 和 OrgTreePanel |
| III. Key Comments | ✅ PASS | customer 表反射、客户去重聚合、RBAC 桥接需要中文注释 |
| Technical Standards | ✅ PASS | FastAPI + Vue 3 + SQLAlchemy 2.x + MySQL |
| Workflow | ✅ PASS | Feature 分支 `005-customer-mgmt` |

**Gate Result**: 全部通过。

## Project Structure

### Source Code

```text
smart-admin/
├── backend/
│   ├── app/
│   │   ├── api/customers.py               # [新建] 客户列表 API
│   │   ├── config.py                       # [不变] DEPT_ID 已在 004 中添加
│   │   ├── models/
│   │   │   └── old/customer.py             # [新建] customer 表反射
│   │   ├── schemas/customer.py             # [新建] 客户响应 schema
│   │   ├── services/customer_service.py    # [新建] 客户查询 + 去重 + 脱敏
│   │   └── utils/pii.py                    # [不变] 已在 004 中创建
│   └── tests/
│       ├── unit/test_customer_service.py   # [新建] service 单元测试
│       └── api/test_customers.py           # [新建] API 集成测试
└── frontend/
    └── src/
        ├── api/customers.ts                # [新建] 客户 API 函数 + 类型
        ├── router/index.ts                 # [修改] 新增 /customer/list 路由
        ├── views/customer/
        │   └── CustomerList.vue            # [新建] 双栏布局 + 表格 + 时间筛选
        └── i18n/
            ├── zh-CN.json                  # [修改] customer 相关 keys
            ├── en.json                     # [修改]
            └── es.json                     # [修改]
```
