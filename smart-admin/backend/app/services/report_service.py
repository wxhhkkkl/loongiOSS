"""Report service — read-only from reflected tables."""

from sqlalchemy import func, select
from sqlalchemy.ext.asyncio import AsyncSession

from ..models.old.ne_reportver import ne_reportver_table


async def list_reports(db: AsyncSession, user_id: int, page=1, page_size=10,
                       device_id=None, org_id=None, start_date=None, end_date=None):
    if ne_reportver_table is None:
        return {"records": [], "total": 0, "page": page, "page_size": page_size}
    base = select(ne_reportver_table)
    total = (await db.execute(select(func.count()).select_from(base.subquery()))).scalar() or 0
    result = await db.execute(base.offset((page - 1) * page_size).limit(page_size))
    rows = [dict(r._mapping) for r in result]
    return {"records": rows, "total": total, "page": page, "page_size": page_size}


async def get_report_detail(db: AsyncSession, report_id: str):
    if ne_reportver_table is None:
        raise ValueError("report.not_found")
    result = await db.execute(
        select(ne_reportver_table).where(ne_reportver_table.c.reportver_id == report_id)
    )
    report = result.one_or_none()
    if not report:
        raise ValueError("report.not_found")
    return {"report": dict(report._mapping), "items": []}
