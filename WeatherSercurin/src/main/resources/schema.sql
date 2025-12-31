


CREATE TABLE IF NOT EXISTS weather(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
        date_time TIMESTAMP NOT NULL,
        temperature DOUBLE,
        humidity INT,
        pressure INT,
        heat_index DOUBLE
);