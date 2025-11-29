-- V3__ajustes.sql
-- Ajustes adicionales para el módulo de Eventos y Venues

-- Agregar índice compuesto para búsquedas por venue y fecha
CREATE INDEX idx_event_venue_date ON event (venue_id, scheduled_at);

-- Agregar índice para búsquedas por estado y fecha
CREATE INDEX idx_event_status_date ON event (status, scheduled_at);

