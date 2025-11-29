-- V2__relaciones.sql
-- Relaciones, llaves foráneas, índices y tabla de categorías

-- Hacer venue_id NOT NULL y agregar foreign key
-- Nota: H2 usa ALTER COLUMN, MySQL usa MODIFY
-- Esta sintaxis funciona en H2 (desarrollo)
ALTER TABLE event
    ALTER COLUMN venue_id SET NOT NULL;

ALTER TABLE event
    ADD CONSTRAINT fk_event_venue
        FOREIGN KEY (venue_id) REFERENCES venue (id);

-- Crear índices para mejorar el rendimiento de consultas
CREATE INDEX idx_event_venue_id ON event (venue_id);
CREATE INDEX idx_event_scheduled_at ON event (scheduled_at);
CREATE INDEX idx_event_status ON event (status);
CREATE INDEX idx_venue_capacity ON venue (capacity);

-- Tabla de categorías opcionales y relación ManyToMany con eventos
CREATE TABLE category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE event_category (
    event_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    PRIMARY KEY (event_id, category_id),
    CONSTRAINT fk_event_category_event
        FOREIGN KEY (event_id) REFERENCES event (id) ON DELETE CASCADE,
    CONSTRAINT fk_event_category_category
        FOREIGN KEY (category_id) REFERENCES category (id) ON DELETE CASCADE
);

-- Índices para la tabla de relación
CREATE INDEX idx_event_category_event_id ON event_category (event_id);
CREATE INDEX idx_event_category_category_id ON event_category (category_id);

