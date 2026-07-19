"""Device management API routes."""

from fastapi import APIRouter, Depends, Query
from sqlalchemy.ext.asyncio import AsyncSession

from ..database import get_db
from ..schemas.device import DeviceUpdate
from ..schemas.response import ApiResponse
from ..security.rbac import get_current_user
from ..services import device_service

router = APIRouter(prefix="/devices", tags=["devices"])


@router.get("")
async def list_devices(page: int = 1, page_size: int = 10, keyword: str = "",
                       org_id: str = None, db: AsyncSession = Depends(get_db),
                       user=Depends(get_current_user)):
    data = await device_service.list_devices(db, user.id, page, page_size, keyword, org_id)
    return ApiResponse(data=data)


@router.put("/{device_id}")
async def update_device_endpoint(device_id: str, req: DeviceUpdate,
                                 db: AsyncSession = Depends(get_db),
                                 user=Depends(get_current_user)):
    try:
        await device_service.update_device(db, device_id, req, user.id)
        return ApiResponse()
    except ValueError as e:
        return ApiResponse(code=404, message=str(e))


@router.get("/{device_id}/change-logs")
async def get_change_logs(device_id: str, db: AsyncSession = Depends(get_db),
                          user=Depends(get_current_user)):
    logs = await device_service.get_device_change_logs(db, device_id)
    return ApiResponse(data=logs)
