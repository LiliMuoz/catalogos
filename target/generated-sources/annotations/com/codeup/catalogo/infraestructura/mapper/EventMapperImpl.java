package com.codeup.catalogo.infraestructura.mapper;

import com.codeup.catalogo.dominio.evento.modelo.Event;
import com.codeup.catalogo.infraestructura.dto.EventDTO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-23T17:34:12-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.17 (Microsoft)"
)
@Component
public class EventMapperImpl implements EventMapper {

    @Override
    public EventDTO toDTO(Event event) {
        if ( event == null ) {
            return null;
        }

        EventDTO eventDTO = new EventDTO();

        eventDTO.setId( event.getId() );
        eventDTO.setName( event.getName() );
        eventDTO.setDescription( event.getDescription() );
        eventDTO.setVenueId( event.getVenueId() );
        eventDTO.setScheduledAt( event.getScheduledAt() );

        return eventDTO;
    }

    @Override
    public Event toDomain(EventDTO eventDTO) {
        if ( eventDTO == null ) {
            return null;
        }

        Event event = new Event();

        event.setId( eventDTO.getId() );
        event.setName( eventDTO.getName() );
        event.setDescription( eventDTO.getDescription() );
        event.setVenueId( eventDTO.getVenueId() );
        event.setScheduledAt( eventDTO.getScheduledAt() );

        return event;
    }
}
