"""User management API routes."""

from fastapi import APIRouter, Depends, Query
from sqlalchemy.ext.asyncio import AsyncSession

from ..database import get_db
from ..schemas.response import ApiResponse
from ..schemas.user import UserCreate, UserUpdate
from ..security.rbac import get_current_user
from ..services import user_service

router = APIRouter(prefix="/users", tags=["users"])


@router.get("")
async def list_users(page: int = 1, page_size: int = 10, keyword: str = "",
                     db: AsyncSession = Depends(get_db), user=Depends(get_current_user)):
    data = await user_service.list_users(db, page, page_size, keyword)
    return ApiResponse(data=data)


@router.post("")
async def create_user_endpoint(req: UserCreate, db: AsyncSession = Depends(get_db),
                               user=Depends(get_current_user)):
    try:
        new_user = await user_service.create_user(db, req, user.id)
        return ApiResponse(data={"id": new_user.id})
    except ValueError as e:
        return ApiResponse(code=409, message=str(e))


@router.put("/{user_id}")
async def update_user_endpoint(user_id: int, req: UserUpdate,
                               db: AsyncSession = Depends(get_db), user=Depends(get_current_user)):
    await user_service.update_user(db, user_id, req)
    return ApiResponse()


@router.put("/{user_id}/unlock")
async def unlock_user_endpoint(user_id: int, db: AsyncSession = Depends(get_db),
                               user=Depends(get_current_user)):
    await user_service.unlock_user(db, user_id)
    return ApiResponse()
