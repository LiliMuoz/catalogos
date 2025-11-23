package com.codeup.catalogo.infraestructura.adaptador.salida.persistencia;

import com.codeup.catalogo.dominio.venue.modelo.Venue;
import com.codeup.catalogo.dominio.venue.puerto.salida.VenueRepositoryPort;
import com.codeup.catalogo.infraestructura.mapper.VenueMapper;
import com.codeup.catalogo.infraestructura.persistencia.InMemoryVenueRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adaptador de salida para persistencia de Venue.
 * Implementa VenueRepositoryPort usando el repositorio en memoria.
 */
@Component
@Profile({"dev", "test"})
public class VenueJpaAdapter implements VenueRepositoryPort {
    
    private final InMemoryVenueRepository inMemoryVenueRepository;
    private final VenueMapper venueMapper;
    
    public VenueJpaAdapter(InMemoryVenueRepository inMemoryVenueRepository, VenueMapper venueMapper) {
        this.inMemoryVenueRepository = inMemoryVenueRepository;
        this.venueMapper = venueMapper;
    }
    
    @Override
    public List<Venue> findAll() {
        return inMemoryVenueRepository.findAll().stream()
                .map(venueMapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Venue> findById(Long id) {
        return inMemoryVenueRepository.findById(id)
                .map(venueMapper::toDomain);
    }
    
    @Override
    public Venue save(Venue venue) {
        var venueDTO = venueMapper.toDTO(venue);
        var savedDTO = inMemoryVenueRepository.save(venueDTO);
        return venueMapper.toDomain(savedDTO);
    }
    
    @Override
    public void deleteById(Long id) {
        inMemoryVenueRepository.deleteById(id);
    }
    
    @Override
    public boolean existsById(Long id) {
        return inMemoryVenueRepository.existsById(id);
    }
}

