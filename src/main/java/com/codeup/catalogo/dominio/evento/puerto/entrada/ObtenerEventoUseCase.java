package com.codeup.catalogo.dominio.evento.puerto.entrada;

import com.codeup.catalogo.dominio.evento.modelo.Event;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de entrada para obtener eventos.
 * Define los casos de uso de consulta de eventos.
 */
public interface ObtenerEventoUseCase {
    
    List<Event> obtenerTodos();
    
    Optional<Event> obtenerPorId(Long id);
}

