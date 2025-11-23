package com.codeup.catalogo.dominio.venue.puerto.entrada;

/**
 * Puerto de entrada para eliminar un venue.
 * Define el caso de uso de eliminación de venues.
 */
public interface EliminarVenueUseCase {
    
    void ejecutar(Long id);
}

