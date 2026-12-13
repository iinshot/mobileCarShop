"""
Создаёт готовых пользователей для входа в приложение (минуя подтверждение e-mail).

Запуск из каталога backend/ (в активированном venv с установленными зависимостями):
    python create_admin.py

Создаются:
    LaReyna / admin123  -> роль "администратор" (может добавлять/править/удалять авто)
    user    / user123   -> роль "пользователь"
"""
import asyncio
import os

import asyncpg
from dotenv import load_dotenv
from passlib.context import CryptContext

load_dotenv()

pwd_context = CryptContext(schemes=["bcrypt"], deprecated="auto")

USERS = [
    ("LaReyna", "<EMAIL_3>", "admin123", "Админ Администраторович"),
    ("user", "<EMAIL_4>", "user123", "Пользователь Обычный"),
]


async def main():
    conn = await asyncpg.connect(
        host=os.getenv("DB_HOST"),
        port=int(os.getenv("DB_PORT", "5432")),
        user=os.getenv("DB_USER"),
        database=os.getenv("DB_NAME"),
        password=os.getenv("DB_PASS"),
    )
    for username, email, password, fio in USERS:
        hashed = pwd_context.hash(password)
        await conn.execute(
            """
            INSERT INTO users (username, email, hashed_password, fio, birthday,
                               status, email_verified, email_code, email_expires)
            VALUES ($1, $2, $3, $4, '2000-01-01', 'active', TRUE, NULL, NULL)
            ON CONFLICT (username) DO UPDATE
                SET hashed_password = EXCLUDED.hashed_password,
                    status = 'active',
                    email_verified = TRUE
            """,
            username, email, hashed, fio,
        )
        print(f"OK: {username} / {password}")
    await conn.close()


if __name__ == "__main__":
    asyncio.run(main())
