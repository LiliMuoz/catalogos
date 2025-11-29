package com.codeup.catalogo.infraestructura.adaptador.salida.persistencia;

import com.codeup.catalogo.dominio.evento.modelo.Event;
import com.codeup.catalogo.dominio.evento.puerto.salida.EventRepositoryPort;
import com.codeup.catalogo.infraestructura.mapper.EventEntityMapper;
import com.codeup.catalogo.infraestructura.persistencia.entity.EventEntity;
import com.codeup.catalogo.infraestructura.persistencia.entity.VenueEntity;
import com.codeup.catalogo.infraestructura.persistencia.repository.EventJpaRepository;
import com.codeup.catalogo.infraestructura.persistencia.repository.VenueJpaRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adaptador de salida para persistencia de Event usando JPA.
 * Implementa EventRepositoryPort usando repositorios JPA.
 */
@Component
@Primary
public class EventJpaAdapter implements EventRepositoryPort {
    
    private final EventJpaRepository eventJpaRepository;
    private final VenueJpaRepository venueJpaRepository;
    private final EventEntityMapper eventEntityMapper;
    
    public EventJpaAdapter(
            EventJpaRepository eventJpaRepository,
            VenueJpaRepository venueJpaRepository,
            EventEntityMapper eventEntityMapper) {
        this.eventJpaRepository = eventJpaRepository;
        this.venueJpaRepository = venueJpaRepository;
        this.eventEntityMapper = eventEntityMapper;
    }
    
    @Override
    public List<Event> findAll() {
        // Usar método optimizado que carga venue para evitar N+1
        return eventJpaRepository.findAllWithVenue().stream()
                .map(eventEntityMapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Event> findById(Long id) {
        return eventJpaRepository.findById(id)
                .map(eventEntityMapper::toDomain);
    }
    
    @Override
    public Event save(Event event) {
        // Buscar el venue por ID
        VenueEntity venue = venueJpaRepository.findById(event.getVenueId())
                .orElseThrow(() -> new RuntimeException("Venue no encontrado con id: " + event.getVenueId()));
        
        EventEntity entity;
        if (event.getId() != null) {
            // Actualizar evento existente
            entity = eventJpaRepository.findById(event.getId())
                    .orElseThrow(() -> new RuntimeException("Evento no encontrado con id: " + event.getId()));
            entity.setName(event.getName());
            entity.setDescription(event.getDescription());
            entity.setScheduledAt(event.getScheduledAt());
            entity.setVenue(venue);
        } else {
            // Crear nuevo evento
            entity = eventEntityMapper.toEntity(event, venue);
        }
        
        EventEntity savedEntity = eventJpaRepository.save(entity);
        return eventEntityMapper.toDomain(savedEntity);
    }
    
    @Override
    public void deleteById(Long id) {
        eventJpaRepository.deleteById(id);
    }
    
    @Override
    public boolean existsById(Long id) {
        return eventJpaRepository.existsById(id);
    }
}

