package com.codeup.catalogo.aplicacion.venue.usecase;

import com.codeup.catalogo.dominio.venue.modelo.Venue;
import com.codeup.catalogo.dominio.venue.puerto.entrada.ObtenerVenueUseCase;
import com.codeup.catalogo.dominio.venue.puerto.salida.VenueRepositoryPort;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementación del caso de uso para obtener venues.
 */
@Transactional(readOnly = true)
public class ObtenerVenueUseCaseImpl implements ObtenerVenueUseCase {
    
    private final VenueRepositoryPort venueRepositoryPort;
    
    public ObtenerVenueUseCaseImpl(VenueRepositoryPort venueRepositoryPort) {
        this.venueRepositoryPort = venueRepositoryPort;
    }
    
    @Override
    public List<Venue> obtenerTodos() {
        return venueRepositoryPort.findAll();
    }
    
    @Override
    public Optional<Venue> obtenerPorId(Long id) {
        return venueRepositoryPort.findById(id);
    }
}

