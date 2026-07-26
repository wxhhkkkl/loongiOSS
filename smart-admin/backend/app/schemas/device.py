"""Pydantic schemas for devices."""

from datetime import datetime

from pydantic import BaseModel


class DeviceUpdate(BaseModel):
    device_name: str | None = None
    ne_model_id: str | None = None
    company_id: str | None = None


class DeviceResponse(BaseModel):
    ne_id: str
    ne_no: str | None = None
    device_name: str | None = None
    ne_model_id: str | None = None
    company_id: str | None = None
    create_date: datetime | None = None


class ChangeLogResponse(BaseModel):
    id: int
    device_id: str
    from_org: str | None
    to_org: str
    changed_by: int
    changed_at: datetime
