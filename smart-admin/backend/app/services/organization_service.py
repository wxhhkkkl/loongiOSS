"""Organization service — tree CRUD with validation and root org seeding."""

from sqlalchemy import func, select
from sqlalchemy.ext.asyncio import AsyncSession

from ..models.new.sa_organization import SAOrganization


async def seed_root_org(db: AsyncSession) -> None:
    """Ensure root organization 'LOONGQI' exists (idempotent)."""
    existing = (await db.execute(
        select(SAOrganization).where(SAOrganization.org_code == "LOONGQI")
    )).scalar_one_or_none()
    if not existing:
        root = SAOrganization(org_name="LOONGQI", org_code="LOONGQI", parent_id=None, sort_order=0)
        db.add(root)
        await db.commit()


async def get_org_tree(db: AsyncSession) -> list[dict]:
    result = await db.execute(select(SAOrganization).order_by(SAOrganization.sort_order))
    orgs = result.scalars().all()
    return _build_tree(orgs)


async def create_org(db: AsyncSession, data) -> SAOrganization:
    existing = (await db.execute(select(SAOrganization).where(SAOrganization.org_code == data.org_code))).scalar_one_or_none()
    if existing:
        raise ValueError("org.code_exists")
    org = SAOrganization(**data.model_dump())
    db.add(org)
    await db.commit()
    return org


async def update_org(db: AsyncSession, org_id: int, data) -> SAOrganization:
    org = (await db.execute(select(SAOrganization).where(SAOrganization.id == org_id))).scalar_one()
    for key, val in data.model_dump(exclude_unset=True).items():
        setattr(org, key, val)
    await db.commit()
    return org


async def delete_org(db: AsyncSession, org_id: int):
    """Delete an organization. Rejects root org and orgs with children."""
    org = (await db.execute(select(SAOrganization).where(SAOrganization.id == org_id))).scalar_one()
    # Guard: cannot delete root organization
    if org.org_code == "LOONGQI":
        raise ValueError("Cannot delete the root organization")
    # Guard: cannot delete if has children
    children = (await db.execute(
        select(func.count()).select_from(SAOrganization).where(SAOrganization.parent_id == org_id)
    )).scalar() or 0
    if children > 0:
        raise ValueError("org.has_children")
    await db.delete(org)
    await db.commit()


def _build_tree(orgs: list, parent_id=None) -> list[dict]:
    tree = []
    for o in orgs:
        if o.parent_id == parent_id:
            node = {"id": o.id, "org_name": o.org_name, "org_code": o.org_code,
                    "parent_id": o.parent_id, "sort_order": o.sort_order}
            children = _build_tree(orgs, o.id)
            if children:
                node["children"] = children
            tree.append(node)
    return tree
