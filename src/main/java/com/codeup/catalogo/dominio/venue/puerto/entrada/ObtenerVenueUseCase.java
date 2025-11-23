package com.codeup.catalogo.dominio.venue.puerto.entrada;

import com.codeup.catalogo.dominio.venue.modelo.Venue;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de entrada para obtener venues.
 * Define los casos de uso de consulta de venues.
 */
public interface ObtenerVenueUseCase {
    
    List<Venue> obtenerTodos();
    
    Optional<Venue> obtenerPorId(Long id);
}

