package com.codeup.catalogo.aplicacion.venue.usecase;

import com.codeup.catalogo.dominio.comun.excepcion.DominioExcepcion;
import com.codeup.catalogo.dominio.venue.puerto.entrada.EliminarVenueUseCase;
import com.codeup.catalogo.dominio.venue.puerto.salida.VenueRepositoryPort;

/**
 * Implementación del caso de uso para eliminar un venue.
 */
public class EliminarVenueUseCaseImpl implements EliminarVenueUseCase {
    
    private final VenueRepositoryPort venueRepositoryPort;
    
    public EliminarVenueUseCaseImpl(VenueRepositoryPort venueRepositoryPort) {
        this.venueRepositoryPort = venueRepositoryPort;
    }
    
    @Override
    public void ejecutar(Long id) {
        if (!venueRepositoryPort.existsById(id)) {
            throw new DominioExcepcion("NOT_FOUND", "Venue no encontrado con id " + id);
        }
        venueRepositoryPort.deleteById(id);
    }
}

