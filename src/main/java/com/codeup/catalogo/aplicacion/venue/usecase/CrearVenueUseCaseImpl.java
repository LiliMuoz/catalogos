package com.codeup.catalogo.aplicacion.venue.usecase;

import com.codeup.catalogo.dominio.comun.excepcion.DominioExcepcion;
import com.codeup.catalogo.dominio.venue.modelo.Venue;
import com.codeup.catalogo.dominio.venue.puerto.entrada.CrearVenueUseCase;
import com.codeup.catalogo.dominio.venue.puerto.salida.VenueRepositoryPort;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementación del caso de uso para crear un venue.
 */
@Transactional(propagation = Propagation.REQUIRED)
public class CrearVenueUseCaseImpl implements CrearVenueUseCase {
    
    private final VenueRepositoryPort venueRepositoryPort;
    
    public CrearVenueUseCaseImpl(VenueRepositoryPort venueRepositoryPort) {
        this.venueRepositoryPort = venueRepositoryPort;
    }
    
    @Override
    public Venue ejecutar(Venue venue) {
        validarDatosVenue(venue);
        venue.setId(null);
        return venueRepositoryPort.save(venue);
    }
    
    private void validarDatosVenue(Venue venue) {
        if (venue.getName() == null || venue.getName().trim().isEmpty()) {
            throw new DominioExcepcion("VALIDACION_ERROR", "El nombre del venue es obligatorio.");
        }
        if (venue.getCapacity() == null || venue.getCapacity() < 1) {
            throw new DominioExcepcion("VALIDACION_ERROR", "La capacidad debe ser un número positivo.");
        }
    }
}

