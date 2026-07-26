"""Application configuration via Pydantic Settings."""

from pydantic_settings import BaseSettings


class Settings(BaseSettings):
    DATABASE_URL: str = "mysql+aiomysql://root:root@localhost:3306/smart_admin"
    CONFIG_DATABASE_URL: str = ""
    JWT_SECRET_KEY: str = "change-me-in-production"
    JWT_EXPIRATION_SECONDS: int = 7200
    JWT_ALGORITHM: str = "HS256"
    LOGIN_MAX_FAILURES: int = 5
    LOCKOUT_MINUTES: int = 30
    PASSWORD_MIN_LENGTH: int = 8
    DEFAULT_LANG: str = "zh-CN"
    LOG_LEVEL: str = "INFO"

    model_config = {"env_file": ".env", "env_file_encoding": "utf-8"}


settings = Settings()
