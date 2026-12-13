from fastapi import Depends, HTTPException, status
from fastapi.security import OAuth2PasswordBearer
from jose import JWTError, jwt

from server.src.auth.repository import AuthRepository
from server.src.config import settings

oauth2_scheme = OAuth2PasswordBearer(tokenUrl="auth/login", auto_error=True)

ADMIN_USERNAMES = {"LaReyna", "admin"}


def resolve_role(username: str) -> str:
    return "admin" if username in ADMIN_USERNAMES else "user"


async def get_current_user(token: str = Depends(oauth2_scheme)) -> dict:
    credentials_exception = HTTPException(
        status_code=status.HTTP_401_UNAUTHORIZED,
        detail="Could not validate credentials",
        headers={"WWW-Authenticate": "Bearer"},
    )
    try:
        payload = jwt.decode(token, settings.SECRET_KEY, algorithms=[settings.ALGORITHM])
        username: str = payload.get("sub")
        if username is None:
            raise credentials_exception
    except JWTError:
        raise credentials_exception

    user = await AuthRepository.get_user_by_username(username)
    if user is None:
        raise credentials_exception

    return {
        "user_id": user["user_id"],
        "username": user["username"],
        "email": user["email"],
        "email_verified": user["email_verified"],
        "role": resolve_role(user["username"]),
    }
