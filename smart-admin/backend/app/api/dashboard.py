"""Dashboard statistics API routes."""

from fastapi import APIRouter, Depends, Query
from sqlalchemy.ext.asyncio import AsyncSession

from ..database import get_db
from ..schemas.response import ApiResponse
from ..security.rbac import get_current_user
from ..services import dashboard_service

router = APIRouter(prefix="/dashboard", tags=["dashboard"])


@router.get("/device-summary")
async def device_summary(period: str = "today", db: AsyncSession = Depends(get_db),
                         user=Depends(get_current_user)):
    data = await dashboard_service.get_device_summary(db, user.id, period)
    return ApiResponse(data=data)


@router.get("/detection-summary")
async def detection_summary(period: str = "today", db: AsyncSession = Depends(get_db),
                            user=Depends(get_current_user)):
    data = await dashboard_service.get_detection_summary(db, user.id, period)
    return ApiResponse(data=data)
