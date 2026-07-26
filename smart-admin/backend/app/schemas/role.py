"""Pydantic schemas for roles."""

from datetime import datetime

from pydantic import BaseModel, Field


class MenuPermission(BaseModel):
    menu_id: int
    actions: str = "view"


class RoleCreate(BaseModel):
    role_name: str = Field(..., max_length=50)
    role_code: str = Field(..., max_length=50)
    menu_permissions: list[MenuPermission] = []


class RoleUpdate(BaseModel):
    role_name: str | None = None
    menu_permissions: list[MenuPermission] | None = None


class RoleResponse(BaseModel):
    id: int
    role_name: str
    role_code: str
    status: int
    created_at: datetime
    menu_count: int = 0
    user_count: int = 0
