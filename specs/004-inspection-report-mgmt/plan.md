# Implementation Plan: Inspection Report Management

**Branch**: `004-inspection-report-mgmt` | **Date**: 2026-07-26 | **Spec**: [spec.md](./spec.md)
**Input**: Feature specification from `/specs/004-inspection-report-mgmt/spec.md`

## Summary

实现检测报告管理模块：连接旧数据库 `platform` 中的 `inspect_base` 表（只读），通过 `dept_id = 225671` 全局过滤，基于设备-组织桥接实现 RBAC 数据范围隔离（管理员只能看到自己管辖组织下设备生成的报告）。前端采用与设备管理一致的左侧组织树 + 右侧报告列表布局，支持时间范围和设备 SN 筛选，用户手机号和姓名服务端脱敏后返回，每条报告提供"查看"按钮跳转到外部报告展示页面。

## Technical Context

**Language/Version**: Python 3.11+ (backend), TypeScript 5.x (frontend)
**Primary Dependencies**: FastAPI, SQLAlchemy 2.x (Core reflection + async ORM), Vue 3, Element Plus, Axios
**Storage**: MySQL — `platform` 数据库（`inspect_base` + `ne` + `sa_*` 表），全部在同一 RDS 实例 `rm-2zes2oiph34p51sz94o`
**Testing**: pytest (backend), vitest (frontend)
**Target Platform**: Linux server (backend API), modern browsers (frontend SPA)
**Project Type**: Web application (FastAPI backend + Vue 3 frontend)
**Performance Goals**: 50k 报告列表 <3s（含 org 筛选），首页加载 <5s，PII 脱敏无性能退化
**Constraints**: `inspect_base` 严格只读（不可写、不可改、不可删）；RBAC 数据权限不可绕过；手机号/姓名服务端脱敏
**Scale/Scope**: ~50k 报告记录，~100 组织节点，1 个新增配置项，4 个用户故事

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| 原则 | 状态 | 说明 |
|------|------|------|
| I. TDD (NON-NEGOTIABLE) | ✅ PASS | 每个后端 service 函数和 API 端点先写测试；前端组件通过 vitest + 手动验证覆盖 |
| II. Code Readability | ✅ PASS | 遵循现有项目命名和代码风格；方法保持 ≤30 行；复用现有 OrgTreePanel 组件 |
| III. Key Comments | ✅ PASS | inspect_base 表反射逻辑、RBAC 桥接查询、PII 脱敏逻辑、URL 构造需要中文注释说明业务原因 |
| Technical Standards | ✅ PASS | FastAPI + Vue 3 + SQLAlchemy 2.x + MySQL，全符合；复用现有反射模式 |
| Workflow | ✅ PASS | Feature 分支 `004-inspection-report-mgmt`，commit 原子化 |

**Gate Result**: 全部通过，可以进入 Phase 1。

## Project Structure

### Documentation (this feature)

```text
specs/004-inspection-report-mgmt/
├── plan.md              # 本文件
├── research.md          # Phase 0 产出
├── data-model.md        # Phase 1 产出
├── quickstart.md        # Phase 1 产出
├── contracts/           # Phase 1 产出 (API 契约)
│   └── api.md
└── tasks.md             # Phase 2 产出 (/speckit-tasks)
```

### Source Code (repository root)

```text
smart-admin/
├── backend/
│   ├── app/
│   │   ├── api/reports.py                # [重写] 完整筛选 + RBAC + 脱敏
│   │   ├── config.py                     # [修改] 新增 DEPT_ID, REPORT_BASE_URL
│   │   ├── models/
│   │   │   └── old/inspect_base.py       # [新建] inspect_base 表反射
│   │   ├── schemas/report.py             # [重写] 新的报告响应 schema
│   │   ├── services/report_service.py    # [重写] 完整查询逻辑 + 脱敏
│   │   ├── utils/
│   │   │   └── pii.py                    # [新建] PII 脱敏工具函数
│   │   └── security/org_filter.py        # [不变] 已有授权 org 查询，直接复用
│   └── tests/
│       ├── unit/test_pii.py              # [新建] 脱敏函数单元测试
│       ├── unit/test_report_service.py   # [新建] 报告 service 单元测试
│       └── api/test_reports.py           # [新建] 报告 API 集成测试
└── frontend/
    └── src/
        ├── api/reports.ts                # [新建] 报告 API 函数 + 类型定义
        ├── router/index.ts               # [不变] 路由已存在 /report/list
        ├── views/report/
        │   ├── ReportList.vue            # [重写] 双栏布局 + 筛选 + 表格
        │   └── ReportDetail.vue          # [不变] 保留（不被使用，跳转外部 URL）
        ├── components/
        │   └── OrgTreePanel.vue          # [不变] 已有组件，直接复用
        └── i18n/
            ├── zh-CN.json                # [修改] 新增 report 相关 keys
            ├── en.json                   # [修改] 新增英文翻译
            └── es.json                   # [修改] 新增西班牙语翻译
```

**Structure Decision**: 沿用现有 `smart-admin/backend` + `smart-admin/frontend` 的单体 Web 应用结构。inspect_base 反射放在 `models/old/` 目录（与 `ne.py` 同级），不新建独立目录。PII 脱敏工具放在新建的 `utils/` 目录中。

## Complexity Tracking

> 无违规项，无需记录。
