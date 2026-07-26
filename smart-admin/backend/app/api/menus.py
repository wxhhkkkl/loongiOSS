"""Menu management API routes."""

from fastapi import APIRouter, Depends
from sqlalchemy.ext.asyncio import AsyncSession

from ..database import get_db
from ..schemas.menu import MenuCreate, MenuUpdate
from ..schemas.response import ApiResponse
from ..security.rbac import get_current_user
from ..services import menu_service

router = APIRouter(prefix="/menus", tags=["menus"])


@router.get("")
async def get_menus(db: AsyncSession = Depends(get_db), user=Depends(get_current_user)):
    tree = await menu_service.get_menu_tree(db)
    return ApiResponse(data=tree)


@router.post("")
async def create_menu_endpoint(req: MenuCreate, db: AsyncSession = Depends(get_db),
                               user=Depends(get_current_user)):
    menu = await menu_service.create_menu(db, req)
    return ApiResponse(data={"id": menu.id})


@router.put("/{menu_id}")
async def update_menu_endpoint(menu_id: int, req: MenuUpdate,
                               db: AsyncSession = Depends(get_db), user=Depends(get_current_user)):
    await menu_service.update_menu(db, menu_id, req)
    return ApiResponse()


@router.put("/{menu_id}/toggle")
async def toggle_menu_endpoint(menu_id: int, db: AsyncSession = Depends(get_db),
                               user=Depends(get_current_user)):
    await menu_service.toggle_menu(db, menu_id)
    return ApiResponse()
