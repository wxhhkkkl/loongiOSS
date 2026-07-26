"""Device service — read from ne table (reflected), write change logs."""

from sqlalchemy import func, select
from sqlalchemy.ext.asyncio import AsyncSession

from ..models.new.sa_device_change_log import SADeviceChangeLog
from ..models.old.ne import ne_table
from ..security.org_filter import get_user_hierarchy


async def list_devices(db: AsyncSession, user_id: int, page=1, page_size=10, keyword="", org_id=None):
    if ne_table is None:
        return {"records": [], "total": 0, "page": page, "page_size": page_size}
    hierarchy = await get_user_hierarchy(user_id, db)
    base = select(ne_table)
    if hierarchy:
        base = base.where(ne_table.c.hierarchy.like(f"{hierarchy}%"))
    if keyword:
        base = base.where(
            ne_table.c.device_name.contains(keyword) |
            ne_table.c.ne_no.contains(keyword) |
            ne_table.c.ne_id.contains(keyword)
        )
    total = (await db.execute(select(func.count()).select_from(base.subquery()))).scalar() or 0
    result = await db.execute(base.offset((page - 1) * page_size).limit(page_size))
    rows = [dict(r._mapping) for r in result]
    return {"records": rows, "total": total, "page": page, "page_size": page_size}


async def update_device(db: AsyncSession, device_id: str, data, user_id: int):
    """Record device org change in sa_device_change_log. Does NOT mutate old ne table."""
    if ne_table is None:
        raise ValueError("device.not_found")
    result = await db.execute(select(ne_table).where(ne_table.c.ne_id == device_id))
    device = result.one_or_none()
    if not device:
        raise ValueError("device.not_found")
    old_org = device.company_id
    if data.company_id is not None and data.company_id != old_org:
        db.add(SADeviceChangeLog(
            device_id=device_id, from_org=old_org,
            to_org=data.company_id, changed_by=user_id
        ))
        await db.commit()
    return device


async def get_device_change_logs(db: AsyncSession, device_id: str):
    result = await db.execute(
        select(SADeviceChangeLog).where(SADeviceChangeLog.device_id == device_id)
        .order_by(SADeviceChangeLog.changed_at.desc())
    )
    return [
        {"id": r.id, "device_id": r.device_id, "from_org": r.from_org,
         "to_org": r.to_org, "changed_by": r.changed_by, "changed_at": r.changed_at}
        for r in result.scalars().all()
    ]
