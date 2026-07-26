"""Dashboard service — org-scoped aggregation from reflected tables."""

from sqlalchemy import func, select
from sqlalchemy.ext.asyncio import AsyncSession

from ..models.old.ne import ne_table
from ..security.org_filter import get_user_hierarchy


async def get_device_summary(db: AsyncSession, user_id: int, period="today"):
    if ne_table is None:
        return {"total_devices": 0, "devices_by_org": [], "trend": []}
    hierarchy = await get_user_hierarchy(user_id, db)
    base = select(func.count(ne_table.c.ne_id))
    if hierarchy:
        base = base.where(ne_table.c.hierarchy.like(f"{hierarchy}%"))
    total = (await db.execute(base)).scalar() or 0
    return {"total_devices": total, "devices_by_org": [], "trend": []}


async def get_detection_summary(db: AsyncSession, user_id: int, period="today"):
    if ne_table is None:
        return {"total_inspections": 0, "avg_score": 0.0, "trend": [], "top_devices": []}
    hierarchy = await get_user_hierarchy(user_id, db)
    base = select(ne_table)
    if hierarchy:
        base = base.where(ne_table.c.hierarchy.like(f"{hierarchy}%"))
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
