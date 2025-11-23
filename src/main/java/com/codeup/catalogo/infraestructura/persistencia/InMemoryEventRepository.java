package com.codeup.catalogo.infraestructura.persistencia;

import com.codeup.catalogo.infraestructura.dto.EventDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio en memoria para EventDTO.
 * Implementación temporal de persistencia para desarrollo y pruebas.
 */
@Repository
@Profile({"dev", "test"})
public class InMemoryEventRepository {

    private final List<EventDTO> events = new ArrayList<>();
    private long nextId = 1L;

    public List<EventDTO> findAll() {
        return new ArrayList<>(events);
    }

    public Optional<EventDTO> findById(Long id) {
        if (id == null) return Optional.empty();
        return events.stream()
                .filter(event -> id.equals(event.getId()))
                .findFirst();
    }

    public EventDTO save(EventDTO event) {
        if (event.getId() == null) {
            event.setId(nextId++);
            events.add(event);
            return event;
        }
        events.removeIf(existing -> event.getId().equals(existing.getId()));
        events.add(event);
        return event;
    }

    public void deleteById(Long id) {
        events.removeIf(event -> id.equals(event.getId()));
    }

    public boolean existsById(Long id) {
        return events.stream().anyMatch(event -> id.equals(event.getId()));
    }
}

