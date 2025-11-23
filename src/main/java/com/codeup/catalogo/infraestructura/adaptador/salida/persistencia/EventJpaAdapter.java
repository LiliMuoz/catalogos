package com.codeup.catalogo.infraestructura.adaptador.salida.persistencia;

import com.codeup.catalogo.dominio.evento.modelo.Event;
import com.codeup.catalogo.dominio.evento.puerto.salida.EventRepositoryPort;
import com.codeup.catalogo.infraestructura.mapper.EventMapper;
import com.codeup.catalogo.infraestructura.persistencia.InMemoryEventRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adaptador de salida para persistencia de Event.
 * Implementa EventRepositoryPort usando el repositorio en memoria.
 */
@Component
@Profile({"dev", "test"})
public class EventJpaAdapter implements EventRepositoryPort {
    
    private final InMemoryEventRepository inMemoryEventRepository;
    private final EventMapper eventMapper;
    
    public EventJpaAdapter(InMemoryEventRepository inMemoryEventRepository, EventMapper eventMapper) {
        this.inMemoryEventRepository = inMemoryEventRepository;
        this.eventMapper = eventMapper;
    }
    
    @Override
    public List<Event> findAll() {
        return inMemoryEventRepository.findAll().stream()
                .map(eventMapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Event> findById(Long id) {
        return inMemoryEventRepository.findById(id)
                .map(eventMapper::toDomain);
    }
    
    @Override
    public Event save(Event event) {
        var eventDTO = eventMapper.toDTO(event);
        var savedDTO = inMemoryEventRepository.save(eventDTO);
        return eventMapper.toDomain(savedDTO);
    }
    
    @Override
    public void deleteById(Long id) {
        inMemoryEventRepository.deleteById(id);
    }
    
    @Override
    public boolean existsById(Long id) {
        return inMemoryEventRepository.existsById(id);
    }
}

