#!/usr/bin/env bash
# ==============================================
#  Smart Admin — 一键部署脚本 (Linux)
#  用法: ./deploy.sh
# ==============================================
set -e

ROOT_DIR="$(cd "$(dirname "$0")" && pwd)"
BACKEND_DIR="$ROOT_DIR/backend"
FRONTEND_DIR="$ROOT_DIR/frontend"

GREEN='\033[0;32m'
YELLOW='\033[1;33m'
CYAN='\033[0;36m'
NC='\033[0m'

echo -e "${CYAN}============================================${NC}"
echo -e "${CYAN}  Smart Admin — 生产环境部署${NC}"
echo -e "${CYAN}============================================${NC}"
echo ""

# ---- 后端 ----
echo -e "${YELLOW}[1/4] 部署后端 ...${NC}"
cd "$BACKEND_DIR"

if [ ! -d ".venv" ]; then
    python3 -m venv .venv
fi
source .venv/bin/activate
pip install -q -r requirements.txt 2>/dev/null || pip install -q -e .

# 数据库迁移
if [ -f "alembic.ini" ]; then
    echo "  运行数据库迁移 ..."
    alembic upgrade head || echo "  警告: 迁移可能已执行过，跳过。"
fi

# 种子数据
if [ -f "sql/seed-sa.sql" ]; then
    echo "  种子数据检查 (seed-sa.sql) — 请手动确认 MySQL 中已有种子数据。"
fi

echo -e "${GREEN}  后端依赖安装完成。${NC}"

# ---- 前端 ----
echo -e "${YELLOW}[2/4] 构建前端 ...${NC}"
cd "$FRONTEND_DIR"

if [ ! -d "node_modules" ]; then
    npm install
fi
npm run build

echo -e "${GREEN}  前端构建完成 → dist/${NC}"

# ---- Systemd 服务 ----
echo -e "${YELLOW}[3/4] 安装 Systemd 服务 ...${NC}"

SERVICE_FILE="/etc/systemd/system/smart-admin.service"
if [ ! -f "$SERVICE_FILE" ]; then
    sudo tee "$SERVICE_FILE" > /dev/null <<EOF
[Unit]
Description=Smart Admin Backend
After=network.target

[Service]
Type=simple
User=www-data
WorkingDirectory=$BACKEND_DIR
Environment=PATH=$BACKEND_DIR/.venv/bin:/usr/local/bin:/usr/bin
ExecStart=$BACKEND_DIR/.venv/bin/uvicorn app.main:app --host 127.0.0.1 --port 8000 --workers 4
Restart=always
RestartSec=5

[Install]
WantedBy=multi-user.target
EOF
    sudo systemctl daemon-reload
    sudo systemctl enable smart-admin
    echo -e "${GREEN}  Systemd 服务已创建。${NC}"
else
    echo "  Systemd 服务已存在，跳过。"
fi

# ---- Nginx ----
echo -e "${YELLOW}[4/4] 配置 Nginx ...${NC}"

NGINX_CONF="/etc/nginx/sites-available/smart-admin"
if [ ! -f "$NGINX_CONF" ]; then
    sudo tee "$NGINX_CONF" > /dev/null <<'NGINX'
server {
    listen 80;
    server_name _;

    # 前端静态文件
    root /opt/smart-admin/frontend/dist;
    index index.html;

    # API 反向代理
    location /api/ {
        proxy_pass http://127.0.0.1:8000;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
    }

    # Vue Router history mode
    location / {
        try_files $uri $uri/ /index.html;
    }
}
NGINX
    sudo ln -sf "$NGINX_CONF" /etc/nginx/sites-enabled/
    sudo nginx -t && sudo systemctl reload nginx
    echo -e "${GREEN}  Nginx 配置完成。${NC}"
else
    echo "  Nginx 配置已存在，跳过。"
fi

echo ""
echo -e "${CYAN}============================================${NC}"
echo -e "${GREEN}  部署完成！${NC}"
echo ""
echo "  启动服务: sudo systemctl start smart-admin"
echo "  查看状态: sudo systemctl status smart-admin"
echo "  查看日志: sudo journalctl -u smart-admin -f"
echo -e "${CYAN}============================================${NC}"
