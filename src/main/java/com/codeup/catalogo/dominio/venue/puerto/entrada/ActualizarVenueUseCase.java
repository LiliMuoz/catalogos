package com.codeup.catalogo.dominio.venue.puerto.entrada;

import com.codeup.catalogo.dominio.venue.modelo.Venue;

/**
 * Puerto de entrada para actualizar un venue.
 * Define el caso de uso de actualización de venues.
 */
public interface ActualizarVenueUseCase {
    
    Venue ejecutar(Long id, Venue venue);
}

