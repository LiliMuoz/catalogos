package com.codeup.catalogo.infraestructura.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Future;
import java.time.LocalDateTime;

/**
 * DTO de request para crear/actualizar eventos con validaciones.
 */
public class EventRequestDTO {
    
    @NotBlank(message = "El nombre del evento es obligatorio")
    private String name;
    
    private String description;
    
    @NotNull(message = "El venue es obligatorio")
    private Long venueId;
    
    @NotNull(message = "La fecha programada es obligatoria")
    @Future(message = "La fecha programada debe ser en el futuro")
    private LocalDateTime scheduledAt;
    
    public EventRequestDTO() {
    }
    
    public EventRequestDTO(String name, String description, Long venueId, LocalDateTime scheduledAt) {
        this.name = name;
        this.description = description;
        this.venueId = venueId;
        this.scheduledAt = scheduledAt;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Long getVenueId() {
        return venueId;
    }
    
    public void setVenueId(Long venueId) {
        this.venueId = venueId;
    }
    
    public LocalDateTime getScheduledAt() {
        return scheduledAt;
    }
    
    public void setScheduledAt(LocalDateTime scheduledAt) {
        this.scheduledAt = scheduledAt;
    }
}

