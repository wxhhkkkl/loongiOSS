"""Pydantic schemas for reports."""

from datetime import datetime

from pydantic import BaseModel


class ReportListResponse(BaseModel):
    reportver_id: str
    report_name: str | None = None
    device_name: str | None = None
    company_name: str | None = None
    detect_time: datetime | None = None
    total_score: float | None = None


class ReportItemResponse(BaseModel):
    item_code: str
    item_name: str
    item_name_en: str | None = None
    detect_value: float | None = None
    score: float | None = None


class ReportDetailResponse(BaseModel):
    reportver_id: str
    report_name: str | None = None
    device_name: str | None = None
    company_name: str | None = None
    detect_time: datetime | None = None
    total_score: float | None = None
    items: list[ReportItemResponse] = []
