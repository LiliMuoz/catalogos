package com.codeup.catalogo.infraestructura.adaptador.entrada.rest;

import com.codeup.catalogo.dominio.comun.excepcion.DominioExcepcion;
import com.codeup.catalogo.dominio.evento.modelo.Event;
import com.codeup.catalogo.dominio.evento.puerto.entrada.ActualizarEventoUseCase;
import com.codeup.catalogo.dominio.evento.puerto.entrada.CrearEventoUseCase;
import com.codeup.catalogo.dominio.evento.puerto.entrada.EliminarEventoUseCase;
import com.codeup.catalogo.dominio.evento.puerto.entrada.ObtenerEventoUseCase;
import com.codeup.catalogo.infraestructura.dto.EventDTO;
import com.codeup.catalogo.infraestructura.dto.EventRequestDTO;
import com.codeup.catalogo.infraestructura.mapper.EventMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Adaptador de entrada REST para Event.
 * Expone los casos de uso como endpoints HTTP.
 */
@RestController
@RequestMapping("/events")
public class EventRestAdapter {
    
    private final CrearEventoUseCase crearEventoUseCase;
    private final ObtenerEventoUseCase obtenerEventoUseCase;
    private final ActualizarEventoUseCase actualizarEventoUseCase;
    private final EliminarEventoUseCase eliminarEventoUseCase;
    private final EventMapper eventMapper;
    
    public EventRestAdapter(
            CrearEventoUseCase crearEventoUseCase,
            ObtenerEventoUseCase obtenerEventoUseCase,
            ActualizarEventoUseCase actualizarEventoUseCase,
            EliminarEventoUseCase eliminarEventoUseCase,
            EventMapper eventMapper) {
        this.crearEventoUseCase = crearEventoUseCase;
        this.obtenerEventoUseCase = obtenerEventoUseCase;
        this.actualizarEventoUseCase = actualizarEventoUseCase;
        this.eliminarEventoUseCase = eliminarEventoUseCase;
        this.eventMapper = eventMapper;
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EventDTO> createEvent(@Valid @RequestBody EventRequestDTO request) {
        EventDTO eventDTO = new EventDTO(null, request.getName(), request.getDescription(), 
                request.getVenueId(), request.getScheduledAt());
        Event event = eventMapper.toDomain(eventDTO);
        Event created = crearEventoUseCase.ejecutar(event);
        EventDTO createdDTO = eventMapper.toDTO(created);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdDTO);
    }
    
    @GetMapping
    public ResponseEntity<List<EventDTO>> getEvents() {
        List<Event> events = obtenerEventoUseCase.obtenerTodos();
        List<EventDTO> eventDTOs = events.stream()
                .map(eventMapper::toDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(eventDTOs);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<EventDTO> getEvent(@PathVariable Long id) {
        return obtenerEventoUseCase.obtenerPorId(id)
                .map(eventMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new DominioExcepcion("NOT_FOUND", "Evento no encontrado con id " + id));
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<EventDTO> updateEvent(@PathVariable Long id, @Valid @RequestBody EventRequestDTO request) {
        EventDTO eventDTO = new EventDTO(id, request.getName(), request.getDescription(), 
                request.getVenueId(), request.getScheduledAt());
        Event event = eventMapper.toDomain(eventDTO);
        Event updated = actualizarEventoUseCase.ejecutar(id, event);
        EventDTO updatedDTO = eventMapper.toDTO(updated);
        return ResponseEntity.ok(updatedDTO);
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        eliminarEventoUseCase.ejecutar(id);
        return ResponseEntity.noContent().build();
    }
}

