# Автосалон (CarShopApp)

Мобильное Android-приложение «Автосалон» + серверная часть (FastAPI + PostgreSQL).
Проект объединяет **все лабораторные работы** по дисциплине «Программирование для мобильных
платформ. Часть 2. Android» в одном приложении на единой предметной теме — автосалон
(продажа автомобилей, работники, клиенты, поставки, расходы).

Клиент написан на **Kotlin + Jetpack Compose**, бэкенд взят из веб-версии проекта CarShop
(FastAPI, работа с PostgreSQL **без ORM**) и доработан под мобильного клиента (JWT, новые ручки).

---

## Содержание
- [Технологии](#технологии)
- [Структура проекта](#структура-проекта)
- [Архитектура клиента](#архитектура-клиента)
- [Серверная часть и доработки](#серверная-часть-и-доработки)
- [Авторизация (JWT)](#авторизация-jwt)
- [Соответствие лабораторным работам](#соответствие-лабораторным-работам)
- [Запуск](#запуск)

---

## Технологии

**Android-клиент**
- Kotlin, Jetpack Compose (Material 3) — вся разметка на Compose
- Navigation Compose — навигация между экранами
- Lifecycle ViewModel (Compose) — слой представления (MVVM)
- Retrofit 2 + OkHttp + Gson — сетевой слой (REST)
- SQLite (SQLiteOpenHelper) — локальное хранилище «Избранное»
- SharedPreferences — хранение токена, роли и языка
- Fragments (androidx.fragment) + ComposeView — демонстрация фрагментов
- AppCompat + per-app locales — локализация рус/англ
- Coroutines — асинхронность

**Сервер**
- Python, FastAPI, Uvicorn
- PostgreSQL, asyncpg (SQL-запросы напрямую, без ORM)
- python-jose (JWT), passlib/bcrypt (хеширование паролей)
- Сессии/куки (для веб-клиента) + Bearer JWT (для Android)

---

## Структура проекта

```
CarShopApp/
├── app/                                  # Android-приложение (Jetpack Compose)
│   └── src/main/
│       ├── java/com/example/carshopapp/
│       │   ├── CarShopApplication.kt      # Application, инициализация, локаль
│       │   ├── MainActivity.kt            # ЛР2: жизненный цикл + Toast, хост Compose
│       │   ├── data/
│       │   │   ├── model/                 # модели (каждый класс — отдельный файл)
│       │   │   │   ├── Car.kt, Worker.kt, Client.kt, Company.kt, Director.kt,
│       │   │   │   ├── Driver.kt, Seller.kt, Accountant.kt, Lifeguard.kt,
│       │   │   │   ├── Admission.kt, Expanse.kt, CatalogRow.kt,
│       │   │   │   ├── FavoriteCar.kt, Auth.kt
│       │   │   ├── remote/                # сетевой слой
│       │   │   │   ├── ApiClient.kt, AuthInterceptor.kt
│       │   │   │   ├── AuthApi.kt, CarApi.kt, WorkerApi.kt, CatalogApi.kt
│       │   │   ├── local/                 # локальные хранилища
│       │   │   │   ├── SessionStore.kt        # SharedPreferences
│       │   │   │   ├── FavoritesDbHelper.kt   # ЛР7: SQLite
│       │   │   └── repository/            # репозитории
│       │   │       ├── AuthRepository.kt, CarRepository.kt, WorkerRepository.kt,
│       │   │       ├── CatalogRepository.kt, FavoriteRepository.kt
│       │   ├── ui/
│       │   │   ├── theme/                 # ЛР3: Color.kt, Type.kt, Theme.kt
│       │   │   ├── navigation/            # Routes.kt, AppNavHost.kt
│       │   │   ├── components/            # переиспользуемые Composable-компоненты
│       │   │   │   ├── AppTopBar.kt (меню/язык), AnimatedLogo.kt (анимация),
│       │   │   │   ├── CarItemCard.kt, CatalogRowCard.kt, RoleBadge.kt, StatusViews.kt
│       │   │   └── screens/               # экраны (по модулям)
│       │   │       ├── auth/   (Login, Register, ConfirmEmail + AuthViewModel)
│       │   │       ├── home/   (HomeScreen + HomeViewModel)
│       │   │       ├── cars/   (CarsScreen, CarFormScreen + ViewModels)
│       │   │       ├── workers/(WorkersScreen + WorkersViewModel)
│       │   │       ├── catalog/(EntityListScreen + EntityListViewModel)
│       │   │       └── favorites/(FavoritesScreen + FavoritesViewModel)
│       │   ├── fragments/                 # ЛР6: фрагменты
│       │   │   ├── CarsFragmentActivity.kt
│       │   │   ├── CarDetailFragment.kt   # инфо об авто
│       │   │   └── CarActionsFragment.kt  # действия/намерения
│       │   └── util/                      # ServiceLocator, LocaleHelper, UiState
│       └── res/
│           ├── values/strings.xml         # ЛР3: строки (рус, по умолчанию)
│           ├── values-en/strings.xml      # ЛР3: английская локализация
│           ├── values/themes.xml, colors.xml
│           └── layout/activity_cars_fragment.xml  # ЛР6: контейнеры фрагментов
│
├── backend/                               # серверная часть (из проекта CarShop)
│   ├── server/src/                        # FastAPI (auth, routes, models, database)
│   ├── client/                            # исходный веб-клиент на JS (для справки)
│   ├── requirements.txt, .env.example
│   └── BACKEND_README.md
└── README.md
```

Каждый класс вынесен в отдельный файл, логика разделена по слоям
(модели → сеть/хранилище → репозитории → ViewModel → Composable-экраны).

---

## Архитектура клиента

Приложение построено по схеме **MVVM** c ручным DI через `ServiceLocator`:

```
Composable (экран) → ViewModel → Repository → ApiClient (Retrofit) / SQLite
```

- `ServiceLocator` создаёт единые экземпляры `SessionStore`, `ApiClient`, репозиториев.
- ViewModel хранит состояние экрана через `mutableStateOf`/`mutableStateListOf`
  и общается с репозиториями в `viewModelScope`.
- Состояние загрузки описано через sealed-интерфейс `UiState` (Loading/Success/Error).

Роли (как в веб-версии): **гость**, **пользователь**, **администратор** —
отображаются цветным бейджем (`RoleBadge`); добавление/редактирование/удаление
автомобилей доступно только администратору.

---

## Серверная часть и доработки

Бэкенд взят из веб-проекта CarShop без изменения исходной логики работы с БД
(PostgreSQL, запросы напрямую через asyncpg). Доработки под Android:

- `auth/dependencies.py` — **новый файл**: `OAuth2PasswordBearer` + `get_current_user`
  (валидация Bearer JWT), функция `resolve_role` (гость/пользователь/админ).
- `auth/users.py` — добавлен эндпоинт `GET /auth/me` (текущий пользователь по токену);
  в ответ `POST /auth/login` добавлены поля `role` и `username`.
- `auth/service.py` — в JWT добавлен стандартный claim `exp` (срок действия токена).
- `auth/models.py` — модели `CurrentUser`, расширенная `Token`.
- `routes/cars.py` + `models/car.py` — новая ручка `GET /cars/paged`
  (адаптивный поиск + пагинация для списка автомобилей).
- `requirements.txt`, `.env.example` — для воспроизводимого запуска.

Остальные сущности (клиенты, компании, директора, водители, продавцы, бухгалтеры,
охранники, журнал поставок, журнал расходов) используют уже существующие эндпоинты.

---

## Авторизация (JWT)

В исходном бэкенде JWT частично присутствовал (создание токена в `create_access_token`),
но не было проверки токена и защищённых ручек для мобильного клиента. Добавлено:

1. Логин `POST /auth/login` (form-urlencoded) возвращает `access_token`, `role`, `username`.
2. Android сохраняет токен в `SharedPreferences` (`SessionStore`).
3. `AuthInterceptor` автоматически добавляет заголовок `Authorization: Bearer <token>`.
4. `GET /auth/me` возвращает текущего пользователя с ролью.

Также поддержаны регистрация (`/auth/register`) и подтверждение e-mail (`/auth/confirm-email`),
как в веб-версии, и режим «гость» без авторизации.

---

## Соответствие лабораторным работам

| Лаба | Тема | Где реализовано |
|------|------|-----------------|
| **ЛР1А** | Разметка (Layout) | Вся разметка на Jetpack Compose: экраны входа/регистрации, каталог (`HomeScreen` — адаптивная сетка), списки, формы |
| **ЛР2А** | Активности, жизненный цикл, события, Toast | `MainActivity` переопределяет `onCreate/onStart/onResume/onPause/onStop/onRestart/onDestroy` (Log + Toast); Toast по кликам (вход, избранное, клик по работнику/справочнику) |
| **ЛР3А** | Ресурсы | `strings.xml` (рус) + `values-en/strings.xml` (англ), смена локализации из меню (рус/англ); цвета/темы (`Color/Theme/Type`); анимация (`AnimatedLogo`); меню (`AppTopBar` — выпадающее меню); иконки-изображения |
| **ЛР4А** | Адаптеры | Compose-аналог адаптеров — `LazyColumn`/`LazyVerticalGrid` с собственной разметкой элемента (`CarItemCard`, `CatalogRowCard`) для автомобилей, работников и всех справочников |
| **ЛР5А** | Намерения (Intent) | Явные намерения (запуск `CarsFragmentActivity`) + `startActivityForResult` (возврат VIN для редактирования); неявные намерения: позвонить (`ACTION_DIAL`), карта (`geo:`), поделиться (`ACTION_SEND`), сайт (`ACTION_VIEW`) |
| **ЛР6А** | Фрагменты | `CarsFragmentActivity` с двумя фрагментами: `CarDetailFragment` (информация) и `CarActionsFragment` (действия), UI внутри `ComposeView`, управление через `FragmentManager` |
| **ЛР7А** | Хранилища данных, SQLite | `FavoritesDbHelper` (SQLiteOpenHelper) — «Избранные автомобили» (экран `FavoritesScreen`); `SharedPreferences` (`SessionStore`) — токен/роль/язык |

---

## Запуск

### Сервер
```bash
cd backend
python -m venv .venv && source .venv/bin/activate
pip install -r requirements.txt
cp .env.example .env        # заполнить доступы к PostgreSQL и SECRET_KEY
# БД PostgreSQL должна содержать схему автосалона (таблицы cars, workers, users, ...)
uvicorn server.src.main:app --host 0.0.0.0 --port 8000 --reload
```

### Android
1. Открыть каталог `CarShopApp` в Android Studio.
2. Базовый адрес сервера задан в `data/remote/ApiClient.kt`:
   - эмулятор: `http://10.0.2.2:8000/` (хост-машина);
   - реальное устройство: заменить на IP компьютера в локальной сети.
3. Запустить приложение на эмуляторе/устройстве (minSdk 24).

> Для доступа к `http://` в приложении включён `usesCleartextTraffic` (учебный проект).
