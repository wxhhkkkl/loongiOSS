"""Read-only reflected model for old system `ne` (device) table."""

from sqlalchemy import BigInteger, Column, DateTime, Integer, String, Text

from ...database import Base


class Ne(Base):
    """Device master table from old system — READ ONLY."""
    __tablename__ = "ne"

    ne_id: str = Column(String(50), primary_key=True)
    ne_no: str = Column(String(100))
    device_name: str = Column(String(200))
    company_id: str = Column(String(50))
    belong_company_id: str = Column(String(50))
    hierarchy: str = Column(Text)
    belong_hierarchy: str = Column(Text)
    device_status: int = Column(Integer)
    online_status: int = Column(Integer)
    device_type_id: str = Column(String(50))
    deviceReport: str = Column(String(50))
    ne_model_id: str = Column(String(100))
    report_source: int = Column(Integer)
    inspected_count: int = Column(Integer)
    total_inspect_count: int = Column(Integer)
    recharge_insepect_count: int = Column(Integer)
    create_date: datetime = Column(DateTime)
    del_flag: int = Column(Integer)
