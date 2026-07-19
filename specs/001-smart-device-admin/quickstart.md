# Quickstart: 三语智能设备管理后台 (Python/Vue)

**Date**: 2026-07-18

## Prerequisites

- Python 3.11+ (with pip/uv)
- Node.js 18+ and npm 9+
- MySQL 5.7+ (with existing KJBOSS2000 database)
- IDE: VS Code (recommended) or PyCharm

## Project Setup

### 1. Clone & Structure

```bash
git clone <repo-url> smart-admin
cd smart-admin

# Expected structure:
# boss2000/platform/     ← OLD SYSTEM (read-only reference)
# smart-admin/backend/   ← Python FastAPI backend
# smart-admin/frontend/   ← Vue 3 frontend
```

### 2. Database

The new system shares the existing MySQL database. New tables use `sa_` prefix.

```bash
# Create new tables via Alembic migration
cd smart-admin/backend
alembic upgrade head

# OR manually (if Alembic not yet configured):
mysql -u root -p <database_name> < sql/schema-sa.sql
mysql -u root -p <database_name> < sql/seed-sa.sql
```

### 3. Backend Configuration

Copy and edit the environment file:

```bash
cd smart-admin/backend
cp .env.example .env
```

Edit `.env`:

```env
DATABASE_URL=mysql+aiomysql://user:password@localhost:3306/your_db
JWT_SECRET_KEY=<generate-random-256-bit-key>
JWT_EXPIRATION_SECONDS=7200
LOGIN_MAX_FAILURES=5
LOCKOUT_MINUTES=30
PASSWORD_MIN_LENGTH=8
DEFAULT_LANG=zh-CN
```

### 4. Backend Install & Run

```bash
cd smart-admin/backend

# Create virtual environment
python -m venv .venv
source .venv/bin/activate  # Linux/Mac
# .venv\Scripts\activate   # Windows

# Install dependencies
pip install -e ".[dev]"

# Run development server
uvicorn app.main:app --reload --host 0.0.0.0 --port 8000
```

API available at `http://localhost:8000/api/v1`
Swagger docs at `http://localhost:8000/docs`

### 5. Frontend Setup

```bash
cd smart-admin/frontend
npm install
npm run dev
```

Frontend available at `http://localhost:5173`

### 6. First Login

1. Open `http://localhost:5173`
2. Log in with: `admin` / `<initial password from seed script>`
3. Change password on first login (forced)
4. Switch language via the header selector (中文 / English / Español)

### 7. Verify Installation

```bash
# Backend tests
cd smart-admin/backend
pytest -v

# Frontend tests
cd smart-admin/frontend
npm run test
```

## Key Commands

```bash
# Backend
cd smart-admin/backend
source .venv/bin/activate
uvicorn app.main:app --reload          # Dev server
pytest -v                              # Run all tests
pytest --cov=app                       # With coverage
ruff check .                           # Lint
ruff format .                          # Format
alembic revision --autogenerate -m ".."  # New migration
alembic upgrade head                   # Apply migrations

# Frontend
cd smart-admin/frontend
npm run dev                            # Dev server
npm run build                          # Production build
npm run test                           # Run tests
npm run lint                           # Lint
```

## Architecture Notes

- **Old system code** (`boss2000/platform/`) is read-only — do NOT modify
- **Python backend** uses FastAPI + SQLAlchemy 2.x (async) — NOT Java/Spring Boot
- **New tables** all use `sa_` prefix; created via Alembic migrations
- **Old tables** (`ne`, `company`, `inspect_target`, etc.) are SQLAlchemy reflected tables — read-only
- **Organization data isolation** via `hierarchy` column `LIKE '%'` filtering at service layer
- **RBAC** is fully custom (JWT + FastAPI dependency injection) with user→role→menu+actions mapping
- **i18n**: Vue I18n (frontend) + Babel (backend validation messages) + DB trilingual columns
