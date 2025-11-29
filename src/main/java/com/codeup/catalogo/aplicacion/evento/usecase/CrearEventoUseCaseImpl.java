package com.codeup.catalogo.aplicacion.evento.usecase;

import com.codeup.catalogo.dominio.comun.excepcion.DominioExcepcion;
import com.codeup.catalogo.dominio.evento.modelo.Event;
import com.codeup.catalogo.dominio.evento.puerto.entrada.CrearEventoUseCase;
import com.codeup.catalogo.dominio.evento.puerto.salida.EventRepositoryPort;
import com.codeup.catalogo.dominio.venue.puerto.salida.VenueRepositoryPort;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementación del caso de uso para crear un evento.
 */
@Transactional(propagation = Propagation.REQUIRED)
public class CrearEventoUseCaseImpl implements CrearEventoUseCase {
    
    private final EventRepositoryPort eventRepositoryPort;
    private final VenueRepositoryPort venueRepositoryPort;
    
    public CrearEventoUseCaseImpl(
            EventRepositoryPort eventRepositoryPort,
            VenueRepositoryPort venueRepositoryPort) {
        this.eventRepositoryPort = eventRepositoryPort;
        this.venueRepositoryPort = venueRepositoryPort;
    }
    
    @Override
    public Event ejecutar(Event event) {
        validarNombre(event.getName());
        validarVenueId(event.getVenueId());
        
        event.setId(null);
        return eventRepositoryPort.save(event);
    }
    
    private void validarNombre(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new DominioExcepcion("VALIDACION_ERROR", "El nombre del evento es obligatorio.");
        }
    }
    
    private void validarVenueId(Long venueId) {
        if (venueId == null) {
            throw new DominioExcepcion("VALIDACION_ERROR", "El identificador del venue es obligatorio.");
        }
        if (!venueRepositoryPort.existsById(venueId)) {
            throw new DominioExcepcion("VALIDACION_ERROR", "El venue con id " + venueId + " no existe.");
        }
    }
}

