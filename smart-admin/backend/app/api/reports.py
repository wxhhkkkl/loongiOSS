"""Report listing and detail API routes."""

from fastapi import APIRouter, Depends, Query
from sqlalchemy.ext.asyncio import AsyncSession

from ..database import get_db
from ..schemas.response import ApiResponse
from ..security.rbac import get_current_user
from ..services import report_service

router = APIRouter(prefix="/reports", tags=["reports"])


@router.get("")
async def list_reports(page: int = 1, page_size: int = 10, device_id: str = None,
                       org_id: int = None, start_date: str = None, end_date: str = None,
                       db: AsyncSession = Depends(get_db), user=Depends(get_current_user)):
    data = await report_service.list_reports(db, user.id, page, page_size, device_id, org_id, start_date, end_date)
    return ApiResponse(data=data)


@router.get("/{report_id}")
async def get_report_detail(report_id: str, db: AsyncSession = Depends(get_db),
                            user=Depends(get_current_user)):
    try:
        data = await report_service.get_report_detail(db, report_id)
        return ApiResponse(data=data)
    except ValueError as e:
        return ApiResponse(code=404, message=str(e))
