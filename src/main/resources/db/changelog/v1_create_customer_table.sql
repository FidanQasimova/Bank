CREATE TABLE customers (
                           id BIGSERIAL PRIMARY KEY,
                           first_name VARCHAR(255) NOT NULL,
                           last_name VARCHAR(255) NOT NULL,
                           age INTEGER,
                           email VARCHAR(255) UNIQUE NOT NULL,
                           phone_number VARCHAR(50),
                           pin VARCHAR(50),
                           status VARCHAR(20),
                           created_at TIMESTAMP,
                           updated_at TIMESTAMP
);