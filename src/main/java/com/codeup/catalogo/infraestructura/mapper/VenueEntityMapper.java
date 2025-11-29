package com.codeup.catalogo.infraestructura.mapper;

import com.codeup.catalogo.dominio.venue.modelo.Venue;
import com.codeup.catalogo.infraestructura.persistencia.entity.VenueEntity;
import org.springframework.stereotype.Component;

/**
 * Mapper simple para convertir entre VenueEntity (JPA) y Venue (dominio).
 * Mantiene el dominio limpio sin dependencias de JPA.
 */
@Component
public class VenueEntityMapper {
    
    /**
     * Convierte VenueEntity a Venue (modelo de dominio).
     */
    public Venue toDomain(VenueEntity entity) {
        if (entity == null) {
            return null;
        }
        
        Venue venue = new Venue();
        venue.setId(entity.getId());
        venue.setName(entity.getName());
        venue.setAddress(entity.getAddress());
        venue.setCapacity(entity.getCapacity());
        
        return venue;
    }
    
    /**
     * Convierte Venue (modelo de dominio) a VenueEntity.
     */
    public VenueEntity toEntity(Venue venue) {
        if (venue == null) {
            return null;
        }
        
        VenueEntity entity = new VenueEntity();
        entity.setId(venue.getId());
        entity.setName(venue.getName());
        entity.setAddress(venue.getAddress());
        entity.setCapacity(venue.getCapacity());
        
        return entity;
    }
}

