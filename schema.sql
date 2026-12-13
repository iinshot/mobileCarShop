-- Схема БД «Автосалон» (PostgreSQL), восстановленная из server/src/database/requests.py
-- Порядок создания учитывает внешние ключи.

-- Компания
CREATE TABLE IF NOT EXISTS company (
    inn          BIGINT PRIMARY KEY,
    name_company TEXT NOT NULL,
    address      TEXT NOT NULL
);

-- Директор
CREATE TABLE IF NOT EXISTS director (
    inn         BIGINT PRIMARY KEY,
    profit      NUMERIC NOT NULL DEFAULT 0,
    surname     TEXT NOT NULL,
    firstname   TEXT NOT NULL,
    lastname    TEXT NOT NULL,
    inn_company BIGINT REFERENCES company(inn) ON DELETE SET NULL
);

-- Журнал расходов
CREATE TABLE IF NOT EXISTS expanse_journal (
    id_expanse   SERIAL PRIMARY KEY,
    expanse_type TEXT NOT NULL,
    expanse_sum  NUMERIC NOT NULL DEFAULT 0,
    expanse_name TEXT NOT NULL
);

-- Клиент
CREATE TABLE IF NOT EXISTS client (
    app_number  SERIAL PRIMARY KEY,
    budget      NUMERIC NOT NULL DEFAULT 0,
    current_car TEXT NOT NULL DEFAULT 'Отсутствует',
    prefer_car  TEXT NOT NULL DEFAULT 'Отсутствует'
);

-- Журнал поставок
CREATE TABLE IF NOT EXISTS admission_journal (
    id_number      SERIAL PRIMARY KEY,
    admission_date DATE NOT NULL,
    complectation  TEXT NOT NULL,
    color          TEXT NOT NULL,
    mark           TEXT NOT NULL,
    model          TEXT NOT NULL,
    year_create    INTEGER NOT NULL
);

-- Работники
CREATE TABLE IF NOT EXISTS workers (
    worker_id    SERIAL PRIMARY KEY,
    salary       INTEGER NOT NULL DEFAULT 20000,
    post         TEXT NOT NULL DEFAULT 'Безработный',
    experience   INTEGER NOT NULL DEFAULT 0,
    surname      TEXT NOT NULL,
    firstname    TEXT NOT NULL,
    lastname     TEXT NOT NULL,
    phone_number BIGINT NOT NULL,
    address      TEXT NOT NULL,
    id_expanse   INTEGER REFERENCES expanse_journal(id_expanse) ON DELETE SET NULL,
    inn_director BIGINT REFERENCES director(inn) ON DELETE SET NULL
);

-- Автомобиль
CREATE TABLE IF NOT EXISTS car (
    number_vin    TEXT PRIMARY KEY,
    complectation TEXT NOT NULL,
    color         TEXT NOT NULL,
    mark          TEXT NOT NULL,
    model         TEXT NOT NULL,
    year_create   INTEGER NOT NULL,
    app_number    INTEGER REFERENCES client(app_number) ON DELETE SET NULL
);

-- Бухгалтер
CREATE TABLE IF NOT EXISTS accountant (
    worker_id INTEGER PRIMARY KEY REFERENCES workers(worker_id) ON DELETE CASCADE,
    qual      INTEGER NOT NULL DEFAULT 0,
    kit       TEXT NOT NULL DEFAULT 'Отсутствует',
    id_number INTEGER REFERENCES admission_journal(id_number) ON DELETE SET NULL
);

-- Водитель
CREATE TABLE IF NOT EXISTS driver (
    worker_id  INTEGER PRIMARY KEY REFERENCES workers(worker_id) ON DELETE CASCADE,
    car_number TEXT NOT NULL,
    snacks     TEXT NOT NULL DEFAULT 'Отсутствует',
    number_vin TEXT REFERENCES car(number_vin) ON DELETE SET NULL
);

-- Охрана
CREATE TABLE IF NOT EXISTS lifeguards (
    worker_id     INTEGER PRIMARY KEY REFERENCES workers(worker_id) ON DELETE CASCADE,
    uniform       TEXT NOT NULL,
    kit           TEXT NOT NULL DEFAULT 'Отсутствует',
    security_zone TEXT NOT NULL DEFAULT 'Вход'
);

-- Продавцы
CREATE TABLE IF NOT EXISTS seller (
    worker_id   INTEGER PRIMARY KEY REFERENCES workers(worker_id) ON DELETE CASCADE,
    seller_type TEXT NOT NULL,
    app_number  INTEGER REFERENCES client(app_number) ON DELETE SET NULL
);

-- Пользователи (авторизация)
CREATE TABLE IF NOT EXISTS users (
    user_id         SERIAL PRIMARY KEY,
    username        TEXT UNIQUE NOT NULL,
    email           TEXT UNIQUE NOT NULL,
    hashed_password TEXT NOT NULL,
    fio             TEXT NOT NULL,
    birthday        DATE,
    status          TEXT NOT NULL DEFAULT 'pending',
    email_verified  BOOLEAN NOT NULL DEFAULT FALSE,
    email_code      TEXT,
    email_expires   TIMESTAMP
);
