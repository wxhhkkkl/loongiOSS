"""Organization data isolation filter — hierarchy LIKE pattern."""

from sqlalchemy import select
from sqlalchemy.ext.asyncio import AsyncSession

from ..models.new.sa_junctions import SAUserOrg
from ..models.new.sa_organization import SAOrganization


async def get_user_hierarchy(user_id: int, db: AsyncSession) -> str | None:
    """Get the comma-separated hierarchy path for a user's primary org.
    Super admin (user_id=1) returns None (no filter).
    """
    if user_id == 1:
        return None

    org_result = await db.execute(
        select(SAUserOrg.org_id).where(SAUserOrg.user_id == user_id)
    )
    org_ids = [r[0] for r in org_result.all()]
    if not org_ids:
        return ""  # No orgs → see nothing

    # Build composite hierarchy from all user orgs (union of scopes)
    hierarchies = []
    for org_id in org_ids:
        result = await db.execute(
            select(SAOrganization).where(SAOrganization.id == org_id)
        )
        org = result.scalar_one_or_none()
        if org:
            # Use org_code as hierarchy key (simplified: could use actual hierarchy field)
            hierarchies.append(str(org.id))

    return ",".join(hierarchies)
