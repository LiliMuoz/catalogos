package com.codeup.catalogo.infraestructura.config;

import com.codeup.catalogo.aplicacion.evento.usecase.*;
import com.codeup.catalogo.aplicacion.venue.usecase.*;
import com.codeup.catalogo.dominio.evento.puerto.entrada.*;
import com.codeup.catalogo.dominio.evento.puerto.salida.EventRepositoryPort;
import com.codeup.catalogo.dominio.venue.puerto.entrada.*;
import com.codeup.catalogo.dominio.venue.puerto.salida.VenueRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración para registrar los casos de uso como beans de Spring.
 */
@Configuration
public class UseCaseConfig {
    
    // Casos de uso de Evento
    @Bean
    public CrearEventoUseCase crearEventoUseCase(
            EventRepositoryPort eventRepositoryPort,
            VenueRepositoryPort venueRepositoryPort) {
        return new CrearEventoUseCaseImpl(eventRepositoryPort, venueRepositoryPort);
    }
    
    @Bean
    public ObtenerEventoUseCase obtenerEventoUseCase(EventRepositoryPort eventRepositoryPort) {
        return new ObtenerEventoUseCaseImpl(eventRepositoryPort);
    }
    
    @Bean
    public ActualizarEventoUseCase actualizarEventoUseCase(
            EventRepositoryPort eventRepositoryPort,
            VenueRepositoryPort venueRepositoryPort) {
        return new ActualizarEventoUseCaseImpl(eventRepositoryPort, venueRepositoryPort);
    }
    
    @Bean
    public EliminarEventoUseCase eliminarEventoUseCase(EventRepositoryPort eventRepositoryPort) {
        return new EliminarEventoUseCaseImpl(eventRepositoryPort);
    }
    
    // Casos de uso de Venue
    @Bean
    public CrearVenueUseCase crearVenueUseCase(VenueRepositoryPort venueRepositoryPort) {
        return new CrearVenueUseCaseImpl(venueRepositoryPort);
    }
    
    @Bean
    public ObtenerVenueUseCase obtenerVenueUseCase(VenueRepositoryPort venueRepositoryPort) {
        return new ObtenerVenueUseCaseImpl(venueRepositoryPort);
    }
    
    @Bean
    public ActualizarVenueUseCase actualizarVenueUseCase(VenueRepositoryPort venueRepositoryPort) {
        return new ActualizarVenueUseCaseImpl(venueRepositoryPort);
    }
    
    @Bean
    public EliminarVenueUseCase eliminarVenueUseCase(VenueRepositoryPort venueRepositoryPort) {
        return new EliminarVenueUseCaseImpl(venueRepositoryPort);
    }
}
