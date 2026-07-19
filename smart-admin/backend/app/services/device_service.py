"""Device service — read from ne table, write change logs."""

from sqlalchemy import func, select
from sqlalchemy.ext.asyncio import AsyncSession

from ..models.new.sa_device_change_log import SADeviceChangeLog
from ..models.old.ne import Ne
from ..security.org_filter import get_user_hierarchy


async def list_devices(db: AsyncSession, user_id: int, page=1, page_size=10, keyword="", org_id=None):
    hierarchy = await get_user_hierarchy(user_id, db)
    base = select(Ne).where(Ne.del_flag == 1)
    if hierarchy:
        base = base.where(Ne.hierarchy.like(f"{hierarchy}%"))
    if keyword:
        base = base.where(Ne.device_name.contains(keyword) | Ne.ne_no.contains(keyword) | Ne.ne_id.contains(keyword))
    total = (await db.execute(select(func.count()).select_from(base.subquery()))).scalar() or 0
    result = await db.execute(base.offset((page - 1) * page_size).limit(page_size))
    return {"records": result.scalars().all(), "total": total, "page": page, "page_size": page_size}


async def update_device(db: AsyncSession, device_id: str, data, user_id: int):
    result = await db.execute(select(Ne).where(Ne.ne_id == device_id))
    device = result.scalar_one_or_none()
    if not device:
        raise ValueError("device.not_found")
    old_org = device.company_id
    if data.device_name is not None:
        device.device_name = data.device_name
    if data.ne_model_id is not None:
        device.ne_model_id = data.ne_model_id
    if data.company_id is not None and data.company_id != old_org:
        db.add(SADeviceChangeLog(
            device_id=device_id, from_org=old_org,
            to_org=data.company_id, changed_by=user_id
        ))
        device.company_id = data.company_id
    await db.commit()
    return device


async def get_device_change_logs(db: AsyncSession, device_id: str):
    result = await db.execute(
        select(SADeviceChangeLog).where(SADeviceChangeLog.device_id == device_id)
        .order_by(SADeviceChangeLog.changed_at.desc())
    )
    return result.scalars().all()
