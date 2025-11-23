package com.codeup.catalogo.infraestructura.persistencia;

import com.codeup.catalogo.infraestructura.dto.VenueDTO;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio en memoria para VenueDTO.
 * Implementación temporal de persistencia para desarrollo y pruebas.
 */
@Repository
@Profile({"dev", "test"})
public class InMemoryVenueRepository {

    private final List<VenueDTO> venues = new ArrayList<>();
    private long nextId = 1L;

    public List<VenueDTO> findAll() {
        return new ArrayList<>(venues);
    }

    public Optional<VenueDTO> findById(Long id) {
        if (id == null) return Optional.empty();
        return venues.stream()
                .filter(venue -> id.equals(venue.getId()))
                .findFirst();
    }

    public VenueDTO save(VenueDTO venue) {
        if (venue.getId() == null) {
            venue.setId(nextId++);
            venues.add(venue);
            return venue;
        }
        venues.removeIf(existing -> venue.getId().equals(existing.getId()));
        venues.add(venue);
        return venue;
    }

    public void deleteById(Long id) {
        venues.removeIf(venue -> id.equals(venue.getId()));
    }

    public boolean existsById(Long id) {
        return venues.stream().anyMatch(venue -> id.equals(venue.getId()));
    }
}

