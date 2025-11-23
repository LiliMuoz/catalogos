package com.codeup.catalogo.infraestructura.mapper;

import com.codeup.catalogo.dominio.evento.modelo.Event;
import com.codeup.catalogo.infraestructura.dto.EventDTO;
import org.mapstruct.Mapper;

/**
 * Mapper MapStruct para convertir entre Event (dominio) y EventDTO.
 */
@Mapper(componentModel = "spring")
public interface EventMapper {
    
    EventDTO toDTO(Event event);
    
    Event toDomain(EventDTO eventDTO);
}

