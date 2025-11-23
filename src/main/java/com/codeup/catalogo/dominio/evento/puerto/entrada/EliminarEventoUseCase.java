package com.codeup.catalogo.dominio.evento.puerto.entrada;

/**
 * Puerto de entrada para eliminar un evento.
 * Define el caso de uso de eliminación de eventos.
 */
public interface EliminarEventoUseCase {
    
    void ejecutar(Long id);
}

