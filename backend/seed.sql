-- Демонстрационные данные для «Автосалона».
-- Выполнять ПОСЛЕ schema.sql.

INSERT INTO company (inn, name_company, address) VALUES
    (7701234567, 'АвтоМир', 'г. Краснодар, ул. Красная, 1'),
    (7707654321, 'ДрайвГрупп', 'г. Краснодар, ул. Ставропольская, 10')
ON CONFLICT DO NOTHING;

INSERT INTO director (inn, profit, surname, firstname, lastname, inn_company) VALUES
    (500100100, 1500000, 'Иванов', 'Иван', 'Иванович', 7701234567),
    (500200200, 2300000, 'Петров', 'Пётр', 'Петрович', 7707654321)
ON CONFLICT DO NOTHING;

INSERT INTO expanse_journal (expanse_type, expanse_sum, expanse_name) VALUES
    ('Аренда', 120000, 'Аренда салона'),
    ('Реклама', 60000, 'Продвижение'),
    ('Зарплата', 400000, 'ФОТ')
ON CONFLICT DO NOTHING;

INSERT INTO client (budget, current_car, prefer_car) VALUES
    (2500000, 'Kia Rio', 'Toyota Camry'),
    (4000000, 'Отсутствует', 'BMW X5'),
    (1500000, 'Lada Vesta', 'Hyundai Creta')
ON CONFLICT DO NOTHING;

INSERT INTO admission_journal (admission_date, complectation, color, mark, model, year_create) VALUES
    ('2025-01-15', 'Comfort', 'Чёрный', 'Toyota', 'Camry', 2024),
    ('2025-03-02', 'Luxury', 'Белый', 'BMW', 'X5', 2025)
ON CONFLICT DO NOTHING;

INSERT INTO workers (salary, post, experience, surname, firstname, lastname, phone_number, address, id_expanse, inn_director) VALUES
    (90000, 'Продавец', 5, 'Сидоров', 'Сидор', 'Сидорович', 79181234567, 'г. Краснодар', 3, 500100100),
    (85000, 'Водитель', 7, 'Кузнецов', 'Алексей', 'Николаевич', 79187654321, 'г. Краснодар', 3, 500100100),
    (70000, 'Охранник', 3, 'Смирнов', 'Олег', 'Олегович', 79180001122, 'г. Краснодар', 3, 500200200),
    (110000, 'Бухгалтер', 10, 'Волкова', 'Мария', 'Сергеевна', 79183334455, 'г. Краснодар', 3, 500200200)
ON CONFLICT DO NOTHING;

INSERT INTO car (number_vin, complectation, color, mark, model, year_create, app_number) VALUES
    ('JTDBR32E720000001', 'Comfort', 'Чёрный', 'Toyota', 'Camry', 2024, 1),
    ('WBAKS810X00000002', 'Luxury', 'Белый', 'BMW', 'X5', 2025, 2),
    ('XTA21099000000003', 'Standard', 'Серебристый', 'Lada', 'Vesta', 2023, 3),
    ('KNAHM81C00000004A', 'Prestige', 'Синий', 'Kia', 'Rio', 2024, 1)
ON CONFLICT DO NOTHING;

-- Привязка ролей к работникам (worker_id берутся из порядка вставки выше: 1..4)
INSERT INTO seller (worker_id, seller_type, app_number) VALUES (1, 'Старший', 1) ON CONFLICT DO NOTHING;
INSERT INTO driver (worker_id, car_number, snacks, number_vin) VALUES (2, 'А123ВС', 'Кофе', 'JTDBR32E720000001') ON CONFLICT DO NOTHING;
INSERT INTO lifeguards (worker_id, uniform, kit, security_zone) VALUES (3, 'Чёрная форма', 'Рация', 'Вход') ON CONFLICT DO NOTHING;
INSERT INTO accountant (worker_id, qual, kit, id_number) VALUES (4, 2, 'Ноутбук', 1) ON CONFLICT DO NOTHING;
