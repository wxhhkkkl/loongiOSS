"""Read-only reflected model for old system `inspect_target` table."""

from sqlalchemy import Column, Integer, String

from ...database import Base


class InspectTarget(Base):
    """Detection item master data — READ ONLY."""
    __tablename__ = "inspect_target"

    target_id: str = Column(String(50), primary_key=True)
    inspect_name: str = Column(String(200))
    inspect_name_en: str = Column(String(200))
    parent_id: str = Column(String(50))
    inspect_level: int = Column(Integer)
    proportion: float = Column(Integer)  # weight/score proportion
    normal_range_min: float = Column(Integer)
    normal_range_max: float = Column(Integer)
    type: int = Column(Integer)
    target_index: int = Column(Integer)
    del_flag: int = Column(Integer)
