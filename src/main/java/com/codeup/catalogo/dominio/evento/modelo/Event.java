package com.codeup.catalogo.dominio.evento.modelo;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Modelo de dominio para Event.
 * No contiene anotaciones de frameworks (JPA, Spring, etc.)
 */
public class Event {
    
    private Long id;
    private String name;
    private String description;
    private Long venueId;
    private LocalDateTime scheduledAt;
    
    public Event() {
    }
    
    public Event(Long id, String name, String description, Long venueId, LocalDateTime scheduledAt) {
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
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Event event = (Event) o;
        return Objects.equals(id, event.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Event{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", venueId=" + venueId +
                ", scheduledAt=" + scheduledAt +
                '}';
    }
}

