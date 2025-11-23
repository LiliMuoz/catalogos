package com.codeup.catalogo.dominio.evento.puerto.entrada;

import com.codeup.catalogo.dominio.evento.modelo.Event;

/**
 * Puerto de entrada para crear un evento.
 * Define el caso de uso de creación de eventos.
 */
public interface CrearEventoUseCase {
    
    Event ejecutar(Event event);
}

