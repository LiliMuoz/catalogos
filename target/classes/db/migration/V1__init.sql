-- V1__init.sql
-- Creación inicial de tablas principales Venue y Event

CREATE TABLE venue (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(200) NOT NULL,
    address VARCHAR(500) NOT NULL,
    capacity INT NOT NULL
);

CREATE TABLE event (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(200) NOT NULL,
    description VARCHAR(1000),
    scheduled_at TIMESTAMP NOT NULL,
    status VARCHAR(50) DEFAULT 'ACTIVO',
    venue_id BIGINT
);

