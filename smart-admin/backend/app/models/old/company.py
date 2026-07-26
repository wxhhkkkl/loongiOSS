"""Read-only reflected model for old system `company` table."""

from sqlalchemy import Column, Integer, String, Text

from ...database import Base


class Company(Base):
    """Organization table from old system — READ ONLY."""
    __tablename__ = "company"

    company_id: str = Column(String(50), primary_key=True)
    p_company_id: str = Column(String(50))
    hierarchy: str = Column(Text)
    company_name: str = Column(String(200))
    neCount: int = Column(Integer)
    totalNeCount: int = Column(Integer)
    del_status: int = Column(Integer)
