package com.codeup.catalogo.dominio.evento.puerto.entrada;

import com.codeup.catalogo.dominio.evento.modelo.Event;

/**
 * Puerto de entrada para actualizar un evento.
 * Define el caso de uso de actualización de eventos.
 */
public interface ActualizarEventoUseCase {
    
    Event ejecutar(Long id, Event event);
}

