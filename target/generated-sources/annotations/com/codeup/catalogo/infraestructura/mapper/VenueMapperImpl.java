package com.codeup.catalogo.infraestructura.mapper;

import com.codeup.catalogo.dominio.venue.modelo.Venue;
import com.codeup.catalogo.infraestructura.dto.VenueDTO;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-11-23T17:34:12-0500",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.17 (Microsoft)"
)
@Component
public class VenueMapperImpl implements VenueMapper {

    @Override
    public VenueDTO toDTO(Venue venue) {
        if ( venue == null ) {
            return null;
        }

        VenueDTO venueDTO = new VenueDTO();

        venueDTO.setId( venue.getId() );
        venueDTO.setName( venue.getName() );
        venueDTO.setAddress( venue.getAddress() );
        venueDTO.setCapacity( venue.getCapacity() );

        return venueDTO;
    }

    @Override
    public Venue toDomain(VenueDTO venueDTO) {
        if ( venueDTO == null ) {
            return null;
        }

        Venue venue = new Venue();

        venue.setId( venueDTO.getId() );
        venue.setName( venueDTO.getName() );
        venue.setAddress( venueDTO.getAddress() );
        venue.setCapacity( venueDTO.getCapacity() );

        return venue;
    }
}
