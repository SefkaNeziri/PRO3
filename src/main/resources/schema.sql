CREATE TABLE IF NOT EXISTS animal (
    registration_number INTEGER PRIMARY KEY,
    arrival_date DATE NOT NULL,
    weight NUMERIC(10, 2) NOT NULL CHECK (weight > 0),
    origin VARCHAR(255) NOT NULL
    );

-- Upgrade an existing Part 2 database without dropping its animal/product relations.
ALTER TABLE animal ADD COLUMN IF NOT EXISTS arrival_date DATE;
ALTER TABLE animal ADD COLUMN IF NOT EXISTS weight NUMERIC(10, 2);
ALTER TABLE animal ADD COLUMN IF NOT EXISTS origin VARCHAR(255);

CREATE TABLE IF NOT EXISTS product (
    product_id INTEGER PRIMARY KEY
);

CREATE TABLE IF NOT EXISTS product_animal (
    product_id INTEGER NOT NULL,
    registration_number INTEGER NOT NULL,

    PRIMARY KEY (product_id, registration_number),

    FOREIGN KEY (product_id)
    REFERENCES product(product_id),

    FOREIGN KEY (registration_number)
    REFERENCES animal(registration_number)
    );

CREATE TABLE IF NOT EXISTS outbox (
    id BIGSERIAL PRIMARY KEY,
    destination VARCHAR(255) NOT NULL,
    event_type VARCHAR(100) NOT NULL,
    payload TEXT NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    sent BOOLEAN NOT NULL DEFAULT FALSE
);

ALTER TABLE outbox
    ADD COLUMN IF NOT EXISTS event_id UUID NOT NULL DEFAULT gen_random_uuid();

CREATE TABLE IF NOT EXISTS inbox (
                                     event_id UUID PRIMARY KEY,
                                     received_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);