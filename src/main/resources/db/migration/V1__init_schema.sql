-- Customers & Vehicles
CREATE TABLE customers (
    id              BIGSERIAL PRIMARY KEY,
    full_name       VARCHAR(120) NOT NULL,
    phone           VARCHAR(32)  NOT NULL,
    email           VARCHAR(160),
    created_at      TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE vehicles (
    id              BIGSERIAL PRIMARY KEY,
    customer_id     BIGINT NOT NULL REFERENCES customers(id) ON DELETE CASCADE,
    make            VARCHAR(60) NOT NULL,
    model           VARCHAR(60) NOT NULL,
    model_year      INT,
    plate           VARCHAR(20),
    vin             VARCHAR(32),
    mileage         INT,
    notes           TEXT
);

CREATE INDEX idx_vehicles_customer ON vehicles(customer_id);

-- Service Catalog
CREATE TABLE service_items (
    id                  BIGSERIAL PRIMARY KEY,
    name                VARCHAR(120) NOT NULL,
    default_duration_min INT NOT NULL,
    is_active           BOOLEAN NOT NULL DEFAULT TRUE
);

-- Shop & Hours
CREATE TABLE shop (
    id          BIGINT PRIMARY KEY,
    name        VARCHAR(120) NOT NULL
);

CREATE TABLE shop_hours (
    id          BIGSERIAL PRIMARY KEY,
    shop_id     BIGINT NOT NULL REFERENCES shop(id) ON DELETE CASCADE,
    day_of_week INT NOT NULL CHECK (day_of_week BETWEEN 1 AND 7), -- 1=Mon … 7=Sun
    open_time   TIME NOT NULL,
    close_time  TIME NOT NULL,
    CONSTRAINT uq_shop_hours UNIQUE (shop_id, day_of_week),
    CONSTRAINT ck_open_before_close CHECK (open_time < close_time)
);

-- Appointments (MVP: no tech/bay yet)
CREATE TABLE appointments (
    id              BIGSERIAL PRIMARY KEY,
    customer_id     BIGINT NOT NULL REFERENCES customers(id),
    vehicle_id      BIGINT NOT NULL REFERENCES vehicles(id),
    start_time      TIMESTAMP NOT NULL,
    end_time        TIMESTAMP NOT NULL,
    status          VARCHAR(20) NOT NULL, -- REQUESTED, CONFIRMED, CANCELED
    notes           TEXT,
    version         BIGINT NOT NULL DEFAULT 0
);

-- Helpful indexes for overlap checks and range queries
CREATE INDEX idx_appt_range ON appointments (start_time, end_time);
CREATE INDEX idx_appt_customer ON appointments (customer_id);
CREATE INDEX idx_appt_vehicle ON appointments (vehicle_id);

-- Invariants
ALTER TABLE appointments
    ADD CONSTRAINT ck_appt_time_order CHECK (start_time < end_time);
