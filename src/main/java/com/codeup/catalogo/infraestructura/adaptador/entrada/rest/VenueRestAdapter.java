package com.codeup.catalogo.infraestructura.adaptador.entrada.rest;

import com.codeup.catalogo.dominio.comun.excepcion.DominioExcepcion;
import com.codeup.catalogo.dominio.venue.modelo.Venue;
import com.codeup.catalogo.dominio.venue.puerto.entrada.ActualizarVenueUseCase;
import com.codeup.catalogo.dominio.venue.puerto.entrada.CrearVenueUseCase;
import com.codeup.catalogo.dominio.venue.puerto.entrada.EliminarVenueUseCase;
import com.codeup.catalogo.dominio.venue.puerto.entrada.ObtenerVenueUseCase;
import com.codeup.catalogo.infraestructura.dto.VenueDTO;
import com.codeup.catalogo.infraestructura.dto.VenueRequestDTO;
import com.codeup.catalogo.infraestructura.mapper.VenueMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Adaptador de entrada REST para Venue.
 * Expone los casos de uso como endpoints HTTP.
 */
@RestController
@RequestMapping("/venues")
public class VenueRestAdapter {
    
    private final CrearVenueUseCase crearVenueUseCase;
    private final ObtenerVenueUseCase obtenerVenueUseCase;
    private final ActualizarVenueUseCase actualizarVenueUseCase;
    private final EliminarVenueUseCase eliminarVenueUseCase;
    private final VenueMapper venueMapper;
    
    public VenueRestAdapter(
            CrearVenueUseCase crearVenueUseCase,
            ObtenerVenueUseCase obtenerVenueUseCase,
            ActualizarVenueUseCase actualizarVenueUseCase,
            EliminarVenueUseCase eliminarVenueUseCase,
            VenueMapper venueMapper) {
        this.crearVenueUseCase = crearVenueUseCase;
        this.obtenerVenueUseCase = obtenerVenueUseCase;
        this.actualizarVenueUseCase = actualizarVenueUseCase;
        this.eliminarVenueUseCase = eliminarVenueUseCase;
        this.venueMapper = venueMapper;
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<VenueDTO> createVenue(@Valid @RequestBody VenueRequestDTO request) {
        VenueDTO venueDTO = new VenueDTO(null, request.getName(), request.getAddress(), request.getCapacity());
        Venue venue = venueMapper.toDomain(venueDTO);
        Venue created = crearVenueUseCase.ejecutar(venue);
        VenueDTO createdDTO = venueMapper.toDTO(created);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDTO);
    }
    
    @GetMapping
    public ResponseEntity<List<VenueDTO>> getVenues() {
        List<Venue> venues = obtenerVenueUseCase.obtenerTodos();
        List<VenueDTO> venueDTOs = venues.stream()
                .map(venueMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(venueDTOs);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<VenueDTO> getVenue(@PathVariable Long id) {
        return obtenerVenueUseCase.obtenerPorId(id)
                .map(venueMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new DominioExcepcion("NOT_FOUND", "Venue no encontrado con id " + id));
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<VenueDTO> updateVenue(@PathVariable Long id, @Valid @RequestBody VenueRequestDTO request) {
        VenueDTO venueDTO = new VenueDTO(id, request.getName(), request.getAddress(), request.getCapacity());
        Venue venue = venueMapper.toDomain(venueDTO);
        Venue updated = actualizarVenueUseCase.ejecutar(id, venue);
        VenueDTO updatedDTO = venueMapper.toDTO(updated);
        return ResponseEntity.ok(updatedDTO);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteVenue(@PathVariable Long id) {
        eliminarVenueUseCase.ejecutar(id);
        return ResponseEntity.noContent().build();
    }
}

