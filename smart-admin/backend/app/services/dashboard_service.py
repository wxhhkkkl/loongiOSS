"""Dashboard service — org-scoped aggregation statistics."""

from sqlalchemy import func, select
from sqlalchemy.ext.asyncio import AsyncSession

from ..models.old.ne import Ne
from ..security.org_filter import get_user_hierarchy


async def get_device_summary(db: AsyncSession, user_id: int, period="today"):
    hierarchy = await get_user_hierarchy(user_id, db)
    base = select(func.count(Ne.ne_id)).where(Ne.del_flag == 1)
    if hierarchy:
        base = base.where(Ne.hierarchy.like(f"{hierarchy}%"))
    total = (await db.execute(base)).scalar() or 0
    return {"total_devices": total, "devices_by_org": [], "trend": []}


async def get_detection_summary(db: AsyncSession, user_id: int, period="today"):
    hierarchy = await get_user_hierarchy(user_id, db)
    base = select(Ne).where(Ne.del_flag == 1)
    if hierarchy:
        base = base.where(Ne.hierarchy.like(f"{hierarchy}%"))
    devices = (await db.execute(base)).scalars().all()
    total_inspect = sum(d.total_inspect_count or 0 for d in devices)
    return {
        "total_inspections": total_inspect,
        "avg_score": 0.0,
        "trend": [],
        "top_devices": [],
    }
