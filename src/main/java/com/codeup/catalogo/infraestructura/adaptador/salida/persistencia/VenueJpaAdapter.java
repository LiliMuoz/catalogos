package com.codeup.catalogo.infraestructura.adaptador.salida.persistencia;

import com.codeup.catalogo.dominio.venue.modelo.Venue;
import com.codeup.catalogo.dominio.venue.puerto.salida.VenueRepositoryPort;
import com.codeup.catalogo.infraestructura.mapper.VenueEntityMapper;
import com.codeup.catalogo.infraestructura.persistencia.entity.VenueEntity;
import com.codeup.catalogo.infraestructura.persistencia.repository.VenueJpaRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adaptador de salida para persistencia de Venue usando JPA.
 * Implementa VenueRepositoryPort usando repositorios JPA.
 */
@Component
@Primary
public class VenueJpaAdapter implements VenueRepositoryPort {
    
    private final VenueJpaRepository venueJpaRepository;
    private final VenueEntityMapper venueEntityMapper;
    
    public VenueJpaAdapter(VenueJpaRepository venueJpaRepository, VenueEntityMapper venueEntityMapper) {
        this.venueJpaRepository = venueJpaRepository;
        this.venueEntityMapper = venueEntityMapper;
    }
    
    @Override
    public List<Venue> findAll() {
        return venueJpaRepository.findAll().stream()
                .map(venueEntityMapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Venue> findById(Long id) {
        return venueJpaRepository.findById(id)
                .map(venueEntityMapper::toDomain);
    }
    
    @Override
    public Venue save(Venue venue) {
        VenueEntity entity = venueEntityMapper.toEntity(venue);
        VenueEntity savedEntity = venueJpaRepository.save(entity);
        return venueEntityMapper.toDomain(savedEntity);
    }
    
    @Override
    public void deleteById(Long id) {
        venueJpaRepository.deleteById(id);
    }
    
    @Override
    public boolean existsById(Long id) {
        return venueJpaRepository.existsById(id);
    }
}

