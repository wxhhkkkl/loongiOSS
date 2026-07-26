"""Read-only reflected models for old system report version and device type tables."""

from sqlalchemy import Column, Integer, String

from ...database import Base


class NeReportver(Base):
    """Report version definitions — READ ONLY."""
    __tablename__ = "ne_reportver"

    reportver_id: str = Column(String(50), primary_key=True)
    report_name: str = Column(String(200))
    order_no: int = Column(Integer)


class NeType(Base):
    """Device type definitions — READ ONLY."""
    __tablename__ = "ne_type"

    netype_id: str = Column(String(50), primary_key=True)
    netype_name: str = Column(String(100))
    netype_group: int = Column(Integer)
