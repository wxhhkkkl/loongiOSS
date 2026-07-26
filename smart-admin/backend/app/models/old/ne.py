"""Read-only reflected model for old system `ne` (device) table."""

from sqlalchemy import MetaData, Table

from ...database import sync_engine

ne_table = Table("ne", MetaData(), autoload_with=sync_engine, keep_existing=True)
