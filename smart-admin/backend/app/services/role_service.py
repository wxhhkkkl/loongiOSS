"""Role service — CRUD operations and permission assignment."""

from sqlalchemy import func, select
from sqlalchemy.ext.asyncio import AsyncSession

from ..models.new.sa_junctions import SARoleMenu, SAUserRole
from ..models.new.sa_role import SARole
from ..schemas.role import MenuPermission


async def list_roles(db: AsyncSession, page: int = 1, page_size: int = 10, keyword: str = ""):
    base = select(SARole)
    if keyword:
        base = base.where(SARole.role_name.contains(keyword) | SARole.role_code.contains(keyword))
    total = (await db.execute(select(func.count()).select_from(base.subquery()))).scalar() or 0
    result = await db.execute(base.offset((page - 1) * page_size).limit(page_size))
    return {"records": result.scalars().all(), "total": total, "page": page, "page_size": page_size}


async def create_role(db: AsyncSession, data):
    role = SARole(role_name=data.role_name, role_code=data.role_code)
    db.add(role)
    await db.flush()
    for mp in data.menu_permissions:
        db.add(SARoleMenu(role_id=role.id, menu_id=mp.menu_id, actions=mp.actions))
    await db.commit()
    return role


async def update_role(db: AsyncSession, role_id: int, data):
    role = (await db.execute(select(SARole).where(SARole.id == role_id))).scalar_one()
    if data.role_name is not None:
        role.role_name = data.role_name
    if data.menu_permissions is not None:
        await db.execute(select(SARoleMenu).where(SARoleMenu.role_id == role_id))
        # Delete old and re-add
        old = (await db.execute(select(SARoleMenu).where(SARoleMenu.role_id == role_id))).scalars().all()
        for o in old:
            await db.delete(o)
        for mp in data.menu_permissions:
            db.add(SARoleMenu(role_id=role_id, menu_id=mp.menu_id, actions=mp.actions))
    await db.commit()
    return role


async def delete_role(db: AsyncSession, role_id: int):
    count = (await db.execute(select(func.count()).where(SAUserRole.role_id == role_id))).scalar() or 0
    if count > 0:
        raise ValueError("role.has_users")
    role = (await db.execute(select(SARole).where(SARole.id == role_id))).scalar_one()
    await db.delete(role)
    await db.commit()
