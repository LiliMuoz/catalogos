package com.codeup.catalogo.aplicacion.evento.usecase;

import com.codeup.catalogo.dominio.evento.modelo.Event;
import com.codeup.catalogo.dominio.evento.puerto.entrada.ObtenerEventoUseCase;
import com.codeup.catalogo.dominio.evento.puerto.salida.EventRepositoryPort;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementación del caso de uso para obtener eventos.
 */
@Transactional(readOnly = true)
public class ObtenerEventoUseCaseImpl implements ObtenerEventoUseCase {
    
    private final EventRepositoryPort eventRepositoryPort;
    
    public ObtenerEventoUseCaseImpl(EventRepositoryPort eventRepositoryPort) {
        this.eventRepositoryPort = eventRepositoryPort;
    }
    
    @Override
    public List<Event> obtenerTodos() {
        return eventRepositoryPort.findAll();
    }
    
    @Override
    public Optional<Event> obtenerPorId(Long id) {
        return eventRepositoryPort.findById(id);
    }
}

