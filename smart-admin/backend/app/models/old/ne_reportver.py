"""Read-only reflected model for old system ne_reportver table."""

from sqlalchemy import MetaData, Table

from ...database import sync_engine

ne_reportver_table = Table("ne_reportver", MetaData(), autoload_with=sync_engine, keep_existing=True)
