package com.codeup.catalogo.infraestructura.dto;

import java.time.LocalDateTime;

/**
 * DTO para transporte de datos de Event.
 * Usado en la capa de infraestructura para comunicación HTTP.
 */
public class EventDTO {

    private Long id;

    private String name;

    private String description;

    private Long venueId;

    private LocalDateTime scheduledAt;

    public EventDTO() {
    }

    public EventDTO(
            Long id,
            String name,
            String description,
            Long venueId,
            LocalDateTime scheduledAt
    ) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.venueId = venueId;
        this.scheduledAt = scheduledAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

