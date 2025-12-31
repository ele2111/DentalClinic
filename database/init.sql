-- database/init.sql
CREATE DATABASE dental_clinic_db
    WITH
    OWNER = postgres
    ENCODING = 'UTF8'
    LC_COLLATE = 'ru_RU.UTF-8'
    LC_CTYPE = 'ru_RU.UTF-8'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1
    IS_TEMPLATE = False;

\c dental_clinic_db;

-- Таблица пациентов
CREATE TABLE IF NOT EXISTS patients (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    middle_name VARCHAR(100),
    birth_date DATE NOT NULL,
    phone VARCHAR(15) UNIQUE NOT NULL,
    email VARCHAR(100),
    address VARCHAR(255) NOT NULL,
    notes TEXT,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- Таблица медицинских работников
CREATE TABLE IF NOT EXISTS medical_workers (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    middle_name VARCHAR(100),
    position VARCHAR(100) NOT NULL,
    phone VARCHAR(15) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    active BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- Таблица визитов
CREATE TABLE IF NOT EXISTS visits (
    id BIGSERIAL PRIMARY KEY,
    patient_id BIGINT NOT NULL,
    doctor_id BIGINT NOT NULL,
    visit_date_time TIMESTAMP NOT NULL,
    duration_minutes INTEGER NOT NULL CHECK (duration_minutes >= 15 AND duration_minutes <= 480),
    visit_type VARCHAR(100) NOT NULL,
    diagnosis TEXT,
    treatment TEXT,
    notes TEXT,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES medical_workers(id) ON DELETE RESTRICT
);

-- Индексы для оптимизации поиска
CREATE INDEX idx_patients_name ON patients(last_name, first_name);
CREATE INDEX idx_patients_phone ON patients(phone);
CREATE INDEX idx_medical_workers_name ON medical_workers(last_name, first_name);
CREATE INDEX idx_visits_patient_id ON visits(patient_id);
CREATE INDEX idx_visits_doctor_id ON visits(doctor_id);
CREATE INDEX idx_visits_date ON visits(visit_date_time);

-- Примеры начальных данных
INSERT INTO medical_workers (first_name, last_name, position, phone, email, active, created_at, updated_at) 
VALUES 
    ('Иван', 'Петров', 'Стоматолог-терапевт', '79001234567', 'ivan.petrov@clinic.ru', true, NOW(), NOW()),
    ('Мария', 'Сидорова', 'Стоматолог-ортопед', '79007654321', 'maria.sidorova@clinic.ru', true, NOW(), NOW()),
    ('Алексей', 'Смирнов', 'Стоматолог-хирург', '79009876543', 'alexey.smirnov@clinic.ru', true, NOW(), NOW());

-- Примерные данные для тестирования
INSERT INTO patients (first_name, last_name, birth_date, phone, email, address, created_at, updated_at)
VALUES 
    ('Анна', 'Иванова', '1985-05-15', '79161234567', 'anna.ivanova@mail.ru', 'ул. Ленина, д. 10, кв. 5', NOW(), NOW()),
    ('Сергей', 'Кузнецов', '1978-11-23', '79169876543', 'sergey.kuznetsov@gmail.com', 'пр. Мира, д. 25, кв. 12', NOW(), NOW());