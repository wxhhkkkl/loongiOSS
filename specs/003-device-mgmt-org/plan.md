# Implementation Plan: Device Management with Organization Tree & Data Scope

**Branch**: `003-device-mgmt-org` | **Date**: 2026-07-20 | **Spec**: [spec.md](./spec.md)
**Input**: Feature specification from `/specs/003-device-mgmt-org/spec.md`

## Summary

重构设备管理页面，在左侧增加组织结构树面板进行设备筛选，强制实施数据权限隔离（用户只能看到授权组织范围内的设备）。支持编辑设备名称和所属组织（写入旧 `ne` 表，组织变更记录到 `sa_device_change_log`），配置设备报告语言（新建 `sa_device_config` 表，直接存储 zh-CN/en/es 语言代码）。新增独立配置数据库 `fast_plus` 连接，查看设备二维码（`tb_device_qr.qr_url`）和硬件配置信息（`tb_upload_info`/`tb_device_upload`）。全局通过 `COMPANY_ID` 环境变量过滤设备。

## Technical Context

**Language/Version**: Python 3.11+ (backend), TypeScript 5.x (frontend)
**Primary Dependencies**: FastAPI, SQLAlchemy 2.x (async + Core reflection), Vue 3, Element Plus, Axios
**Storage**: MySQL — 主库 `platform`（`ne` + `sa_*` 表 + 新建 `sa_device_config`），配置库 `fast_plus`（`tb_device_qr`/`tb_upload_info`/`tb_device_upload`），两个库在不同 RDS 实例上
**Testing**: pytest (backend), vitest (frontend)
**Target Platform**: Linux server (backend API), modern browsers (frontend SPA)
**Project Type**: Web application (FastAPI backend + Vue 3 frontend)
**Performance Goals**: 10k 设备列表 <3s，二维码加载 <5s，设备编辑保存 <2s
**Constraints**: MySQL 5.6+ 兼容 DDL；RBAC 数据权限隔离不可绕过；旧 `ne` 表只读为主（仅更新 device_name/company_id）；报告语言存入新建 `sa_device_config` 表；配置库表通过运行时反射读取
**Scale/Scope**: ~10k 设备，~100 组织节点，2 个数据库连接，4 个用户故事

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

| 原则 | 状态 | 说明 |
|------|------|------|
| I. TDD (NON-NEGOTIABLE) | ✅ PASS | 每个后端 service 函数和 API 端点先写测试；前端组件通过 vitest + 手动验证覆盖 |
| II. Code Readability | ✅ PASS | 遵循现有项目命名和代码风格；方法保持 ≤30 行；无过度抽象 |
| III. Key Comments | ✅ PASS | 多数据库连接配置、配置库表反射逻辑、数据权限过滤逻辑需要中文注释说明业务原因 |
| Technical Standards | ✅ PASS | FastAPI + Vue 3 + SQLAlchemy 2.x + MySQL，全符合 |
| Workflow | ✅ PASS | Feature 分支 `003-device-mgmt-org`，commit 原子化 |

**Gate Result**: 全部通过，可以进入 Phase 0。

## Project Structure

### Documentation (this feature)

```text
specs/003-device-mgmt-org/
├── plan.md              # 本文件
├── research.md          # Phase 0 产出
├── data-model.md        # Phase 1 产出
├── quickstart.md        # Phase 1 产出
├── contracts/           # Phase 1 产出 (API 契约)
└── tasks.md             # Phase 2 产出 (/speckit-tasks)
```

### Source Code (repository root)

```text
smart-admin/
├── backend/
│   ├── app/
│   │   ├── api/devices.py              # [修改] 新增 config/qr 端点
│   │   ├── config.py                   # [修改] 新增 COMPANY_ID, CONFIG_DATABASE_URL
│   │   ├── database.py                 # [修改] 新增 config_engine
│   │   ├── models/
│   │   │   ├── old/ne.py               # [不变] 已有反射
│   │   │   ├── new/sa_device_config.py  # [新建] 设备配置 ORM 模型
│   │   │   └── config_db/             # [新建] fast_plus 配置库反射模型
│   │   │       ├── __init__.py
│   │   │       ├── tb_device_qr.py
│   │   │       ├── tb_upload_info.py
│   │   │       └── tb_device_upload.py
│   │   ├── schemas/device.py           # [修改] 新增加 schema
│   │   ├── security/org_filter.py      # [修改] 基于 sa_role_org 实现数据范围过滤
│   │   └── services/device_service.py  # [修改] 增强 CRUD + 配置查询
│   └── tests/
│       ├── api/test_devices.py         # [修改] 新增测试用例
│       └── services/test_device_service.py  # [修改]
└── frontend/
    └── src/
        ├── api/client.ts               # [不变]
        ├── router/index.ts             # [不变] 路由已存在
        ├── views/device/
        │   ├── DeviceList.vue          # [重写] 两栏布局 + 组织树
        │   ├── DeviceEditDialog.vue     # [新建] 编辑弹窗组件
        │   └── DeviceConfigDialog.vue   # [新建] 配置/二维码弹窗组件
        └── components/
            └── OrgTreePanel.vue         # [新建] 组织树面板（复用角色管理组织树逻辑）
```

**Structure Decision**: 沿用现有 `smart-admin/backend` + `smart-admin/frontend` 的单体 Web 应用结构。新增 `models/config_db/` 目录存放配置库反射模型，样式与现有 `models/old/` 保持一致。

## Complexity Tracking

> 无违规项，无需记录。
