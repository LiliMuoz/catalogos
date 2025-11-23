package com.codeup.catalogo.infraestructura.mapper;

import com.codeup.catalogo.dominio.venue.modelo.Venue;
import com.codeup.catalogo.infraestructura.dto.VenueDTO;
import org.mapstruct.Mapper;

/**
 * Mapper MapStruct para convertir entre Venue (dominio) y VenueDTO.
 */
@Mapper(componentModel = "spring")
public interface VenueMapper {
    
    VenueDTO toDTO(Venue venue);
    
    Venue toDomain(VenueDTO venueDTO);
}

