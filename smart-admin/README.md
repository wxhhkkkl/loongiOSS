# Smart Admin — 三语智能设备管理后台

中/英/西三语智能设备管理平台，基于 Python FastAPI + Vue 3 构建，与现有 KJBOSS2000 平台共享数据库并存。

## 技术栈

| 层 | 技术 |
|---|------|
| 后端 | Python 3.11+, FastAPI, SQLAlchemy 2.x (async), Alembic |
| 前端 | Vue 3, Element Plus, Pinia, Vue I18n, Vite |
| 数据库 | MySQL 5.6+（与旧系统共享） |
| 认证 | JWT (PyJWT) + bcrypt (passlib) |
| 日志 | structlog (JSON格式) |
| 测试 | pytest + httpx (后端), Vitest (前端) |

## 项目结构

```
smart-admin/
├── backend/                         # Python FastAPI 后端
│   ├── pyproject.toml
│   ├── alembic.ini
│   ├── app/
│   │   ├── main.py                  # 入口 + structlog + CORS
│   │   ├── config.py                # 配置 (Pydantic Settings)
│   │   ├── database.py              # SQLAlchemy async engine
│   │   ├── api/                     # REST API 路由
│   │   │   ├── auth.py              # 登录/登出/个人中心/改密
│   │   │   ├── users.py             # 用户管理 CRUD
│   │   │   ├── roles.py             # 角色管理 CRUD + 权限分配
│   │   │   ├── menus.py             # 菜单树管理
│   │   │   ├── organizations.py     # 组织架构管理
│   │   │   ├── devices.py           # 设备管理（读 ne 表）
│   │   │   ├── reports.py           # 检测报告查看
│   │   │   └── dashboard.py         # 数据统计看板
│   │   ├── services/                # 业务逻辑层
│   │   ├── models/
│   │   │   ├── new/                 # sa_* 新表 ORM 模型
│   │   │   └── old/                 # 旧表只读反射模型
│   │   ├── schemas/                 # Pydantic 请求/响应模型
│   │   ├── security/                # JWT, RBAC, 组织数据隔离
│   │   └── i18n/                    # 后端多语言消息
│   ├── sql/
│   │   ├── schema-sa.sql            # 新表 DDL
│   │   └── seed-sa.sql              # 种子数据（超管+默认菜单）
│   └── tests/
├── frontend/                        # Vue 3 SPA 前端
│   ├── src/
│   │   ├── views/                   # 页面组件
│   │   │   ├── login/               # 登录 + 改密
│   │   │   ├── dashboard/           # 数据看板
│   │   │   ├── device/              # 设备管理
│   │   │   ├── report/              # 报告查看
│   │   │   └── system/              # 系统管理（用户/角色/菜单/组织）
│   │   ├── components/              # 公共组件
│   │   ├── router/                  # Vue Router + 权限守卫
│   │   ├── stores/                  # Pinia 状态管理
│   │   ├── i18n/                    # zh-CN/en/es 翻译文件
│   │   └── api/                     # Axios 封装
│   └── tests/
└── README.md
```

## 功能模块

| 模块 | 说明 | 优先级 |
|------|------|--------|
| 用户登录与多语言 | 账号密码登录，中/英/西三语切换 | P1 |
| RBAC 角色权限 | 角色管理 + 菜单按钮级权限控制 | P1 |
| 菜单管理 | 树形菜单，三语名称，启用/禁用 | P1 |
| 组织架构 | 组织树 CRUD，数据按组织隔离 | P1 |
| 设备管理 | 查看/编辑旧系统 ne 表设备信息 | P2 |
| 检测报告 | 查看旧系统检测报告和项目得分 | P2 |
| 数据看板 | 组织维度的设备和检测统计 | P3 |

## 快速开始

### 前置条件

- Python 3.11+
- Node.js 18+
- MySQL 5.6+（可访问旧系统数据库）

### 1. 创建新表

连接目标数据库，执行建表脚本：

```sql
source smart-admin/backend/sql/schema-sa.sql;
source smart-admin/backend/sql/seed-sa.sql;
```

### 2. 后端

```bash
cd smart-admin/backend

# 创建虚拟环境
python -m venv .venv
.venv\Scripts\activate     # Windows
# source .venv/bin/activate # Mac/Linux

# 安装依赖
pip install -e ".[dev]"

# 配置数据库连接
cp .env.example .env       # 编辑 DATABASE_URL

# 启动 (默认 http://localhost:8000)
uvicorn app.main:app --reload --host 0.0.0.0 --port 8000
```

Swagger 文档：`http://localhost:8000/docs`

### 3. 前端

```bash
cd smart-admin/frontend

# 安装依赖
npm install

# 启动 (默认 http://localhost:5173)
npm run dev
```

### 4. 登录

| 账号 | 密码 |
|------|------|
| `admin` | `Admin@123` |

首次登录强制修改密码。

## 数据库设计

### 新表 (sa_* 前缀 — 需手动创建)

| 表名 | 用途 |
|------|------|
| `sa_user` | 系统用户（全新，不复用 plat_user） |
| `sa_role` | 角色定义 |
| `sa_menu` | 菜单树（三语名称列） |
| `sa_role_menu` | 角色→菜单 + 操作权限 |
| `sa_user_role` | 用户→角色关联 |
| `sa_organization` | 组织架构树 |
| `sa_user_org` | 用户→组织关联 |
| `sa_device_change_log` | 设备归属变更日志 |

### 旧表 (只读 — 来自 KJBOSS2000)

| 表名 | 数据量 | 用途 |
|------|--------|------|
| `ne` | ~9,776 | 设备主表 |
| `company` | ~7,005 | 组织（旧） |
| `inspect_target` | ~157 | 检测项目 |
| `ne_reportver` | ~41 | 报告版本 |
| `ne_type` | ~16 | 设备类型 |
| `plat_user` | ~34,258 | 用户（旧，不复用） |

## 架构决策

| 决策 | 选择 | 说明 |
|------|------|------|
| 后端框架 | FastAPI | 原生 async，自动 OpenAPI 文档 |
| ORM | SQLAlchemy 2.x | 异步支持，旧表反射只读 + 新表 ORM |
| 前端 | Vue 3 + Element Plus | Composition API，三语 UI 组件库 |
| 认证 | JWT (PyJWT) | 无状态，服务端过期校验 |
| 密码 | bcrypt (passlib) | 8位+字母数字，5次失败锁定30分钟 |
| 组织隔离 | hierarchy LIKE 模式 | 复用旧系统数据隔离机制 |
| 多语言 | Vue I18n + Babel + DB列 | 前端UI + 后端消息 + 菜单名三语存储 |

## 环境变量

```env
DATABASE_URL=mysql+aiomysql://user:pass@host:3306/platform
JWT_SECRET_KEY=<随机密钥>
JWT_EXPIRATION_SECONDS=7200
LOGIN_MAX_FAILURES=5
LOCKOUT_MINUTES=30
PASSWORD_MIN_LENGTH=8
DEFAULT_LANG=zh-CN
LOG_LEVEL=INFO
```

## 常用命令

```bash
# 后端
uvicorn app.main:app --reload          # 开发服务器
pytest -v                              # 运行测试
ruff check .                           # 代码检查
ruff format .                          # 代码格式化
alembic revision --autogenerate        # 生成迁移（一般不需要）

# 前端
npm run dev                            # 开发服务器
npm run build                          # 生产构建
npm run test                           # 运行测试
npm run lint                           # 代码检查
```

## 注意事项

- **旧系统代码** (`boss2000/platform/`) 仅作参考，不要修改
- **旧数据库表** (`ne`, `company` 等) 只读访问，不修改表结构
- **设备编辑** 当前会直接写入 `ne` 表数据，连接生产库前建议评估风险
- **新表** 全部以 `sa_` 前缀区分，避免与旧表冲突
