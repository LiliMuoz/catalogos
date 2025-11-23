package com.codeup.catalogo.dominio.evento.puerto.salida;

import com.codeup.catalogo.dominio.evento.modelo.Event;
import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para persistencia de Event.
 * Define las operaciones que el dominio necesita para persistir eventos.
 */
public interface EventRepositoryPort {
    
    List<Event> findAll();
    
    Optional<Event> findById(Long id);
    
    Event save(Event event);
    
    void deleteById(Long id);
    
    boolean existsById(Long id);
}

