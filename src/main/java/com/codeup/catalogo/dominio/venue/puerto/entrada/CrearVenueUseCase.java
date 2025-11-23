package com.codeup.catalogo.dominio.venue.puerto.entrada;

import com.codeup.catalogo.dominio.venue.modelo.Venue;

/**
 * Puerto de entrada para crear un venue.
 * Define el caso de uso de creación de venues.
 */
public interface CrearVenueUseCase {
    
    Venue ejecutar(Venue venue);
}

