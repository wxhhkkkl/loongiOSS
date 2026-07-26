"""Report service — read-only report listing and detail."""

from sqlalchemy import func, select
from sqlalchemy.ext.asyncio import AsyncSession

from ..models.old.ne_reportver import NeReportver
from ..security.org_filter import get_user_hierarchy


async def list_reports(db: AsyncSession, user_id: int, page=1, page_size=10,
                       device_id=None, org_id=None, start_date=None, end_date=None):
    hierarchy = await get_user_hierarchy(user_id, db)
    base = select(NeReportver)
    total = (await db.execute(select(func.count()).select_from(base.subquery()))).scalar() or 0
    result = await db.execute(base.offset((page - 1) * page_size).limit(page_size))
    return {"records": result.scalars().all(), "total": total, "page": page, "page_size": page_size}


async def get_report_detail(db: AsyncSession, report_id: str):
    result = await db.execute(select(NeReportver).where(NeReportver.reportver_id == report_id))
    report = result.scalar_one_or_none()
    if not report:
        raise ValueError("report.not_found")
    return {"report": report, "items": []}  # Items from inspect_target via v_car or direct query
