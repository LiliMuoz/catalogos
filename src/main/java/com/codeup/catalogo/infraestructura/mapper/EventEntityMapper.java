package com.codeup.catalogo.infraestructura.mapper;

import com.codeup.catalogo.dominio.evento.modelo.Event;
import com.codeup.catalogo.infraestructura.persistencia.entity.EventEntity;
import com.codeup.catalogo.infraestructura.persistencia.entity.VenueEntity;
import org.springframework.stereotype.Component;

/**
 * Mapper simple para convertir entre EventEntity (JPA) y Event (dominio).
 * Mantiene el dominio limpio sin dependencias de JPA.
 */
@Component
public class EventEntityMapper {
    
    /**
     * Convierte EventEntity a Event (modelo de dominio).
     */
    public Event toDomain(EventEntity entity) {
        if (entity == null) {
            return null;
        }
        
        Event event = new Event();
        event.setId(entity.getId());
        event.setName(entity.getName());
        event.setDescription(entity.getDescription());
        event.setScheduledAt(entity.getScheduledAt());
        
        // Extraer venueId de la relación
        if (entity.getVenue() != null) {
            event.setVenueId(entity.getVenue().getId());
        }
        
        return event;
    }
    
    /**
     * Convierte Event (modelo de dominio) a EventEntity.
     * Nota: requiere que el VenueEntity ya exista en la base de datos.
     */
    public EventEntity toEntity(Event event, VenueEntity venue) {
        if (event == null) {
            return null;
        }
        
        EventEntity entity = new EventEntity();
        entity.setId(event.getId());
        entity.setName(event.getName());
        entity.setDescription(event.getDescription());
        entity.setScheduledAt(event.getScheduledAt());
        entity.setVenue(venue);
        
        // Establecer estado por defecto si no existe
        if (entity.getStatus() == null) {
            entity.setStatus("ACTIVO");
        }
        
        return entity;
    }
}

