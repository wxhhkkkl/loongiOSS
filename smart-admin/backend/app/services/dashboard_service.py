"""Dashboard service — org-scoped aggregation from reflected tables."""

from sqlalchemy import func, or_, select
from sqlalchemy.ext.asyncio import AsyncSession

from ..models.new.sa_organization import SAOrganization
from ..models.old.ne import ne_table
from ..security.org_filter import get_user_authorized_orgs


def _apply_org_filter(base, authorized_org_codes):
    """通过 org_name → ne.hierarchy LIKE 过滤（org_code 与 ne.company_id 不是同一字段）。"""
    if not authorized_org_codes:
        return base
    # 查询授权组织的 org_name，用于 hierarchy LIKE 匹配
    return base  # 返回未修改的 base，调用方自行处理


async def get_device_summary(db: AsyncSession, user_id: int, period="today"):
    if ne_table is None:
        return {"total_devices": 0, "devices_by_org": [], "trend": []}
    _, authorized_org_codes = await get_user_authorized_orgs(user_id, db)
    base = select(func.count(ne_table.c.ne_id))
    if authorized_org_codes:
        orgs_result = await db.execute(
            select(SAOrganization.org_name).where(
                SAOrganization.org_code.in_(authorized_org_codes)
            )
        )
        org_names = [r[0] for r in orgs_result.all()]
        if org_names:
            conditions = [ne_table.c.hierarchy.like(f"%{n}%") for n in org_names]
            base = base.where(or_(*conditions))
    total = (await db.execute(base)).scalar() or 0
    return {"total_devices": total, "devices_by_org": [], "trend": []}


async def get_detection_summary(db: AsyncSession, user_id: int, period="today"):
    if ne_table is None:
        return {"total_inspections": 0, "avg_score": 0.0, "trend": [], "top_devices": []}
    _, authorized_org_codes = await get_user_authorized_orgs(user_id, db)
    base = select(ne_table)
    if authorized_org_codes:
        orgs_result = await db.execute(
            select(SAOrganization.org_name).where(
                SAOrganization.org_code.in_(authorized_org_codes)
            )
        )
        org_names = [r[0] for r in orgs_result.all()]
        if org_names:
            conditions = [ne_table.c.hierarchy.like(f"%{n}%") for n in org_names]
            base = base.where(or_(*conditions))
    rows = (await db.execute(base)).all()
    total_inspect = sum(
        getattr(r, "total_inspect_count", 0) or 0
        for r in rows
    )
    return {
        "total_inspections": total_inspect,
        "avg_score": 0.0,
        "trend": [],
        "top_devices": [],
    }
