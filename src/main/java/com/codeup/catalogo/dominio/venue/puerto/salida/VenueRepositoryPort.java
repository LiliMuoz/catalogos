package com.codeup.catalogo.dominio.venue.puerto.salida;

import com.codeup.catalogo.dominio.venue.modelo.Venue;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para persistencia de Venue.
 * Define las operaciones que el dominio necesita para persistir venues.
 */
public interface VenueRepositoryPort {
    
    List<Venue> findAll();
    
    Optional<Venue> findById(Long id);
    
    Venue save(Venue venue);
    
    void deleteById(Long id);
    
    boolean existsById(Long id);
}

