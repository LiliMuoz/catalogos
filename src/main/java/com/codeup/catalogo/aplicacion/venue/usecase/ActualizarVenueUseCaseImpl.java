package com.codeup.catalogo.aplicacion.venue.usecase;

import com.codeup.catalogo.dominio.comun.excepcion.DominioExcepcion;
import com.codeup.catalogo.dominio.venue.modelo.Venue;
import com.codeup.catalogo.dominio.venue.puerto.entrada.ActualizarVenueUseCase;
import com.codeup.catalogo.dominio.venue.puerto.salida.VenueRepositoryPort;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementación del caso de uso para actualizar un venue.
 */
@Transactional(propagation = Propagation.REQUIRED)
public class ActualizarVenueUseCaseImpl implements ActualizarVenueUseCase {
    
    private final VenueRepositoryPort venueRepositoryPort;
    
    public ActualizarVenueUseCaseImpl(VenueRepositoryPort venueRepositoryPort) {
        this.venueRepositoryPort = venueRepositoryPort;
    }
    
    @Override
    public Venue ejecutar(Long id, Venue venue) {
        if (!venueRepositoryPort.existsById(id)) {
            throw new DominioExcepcion("NOT_FOUND", "Venue no encontrado con id " + id);
        }
        
        validarDatosVenue(venue);
        venue.setId(id);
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

