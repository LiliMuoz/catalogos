package com.codeup.catalogo.infraestructura.persistencia.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA para Event.
 * Representa la tabla event en la base de datos.
 */
@Entity
@Table(name = "event")
public class EventEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 200)
    private String name;
    
    @Column(length = 1000)
    private String description;
    
    @Column(name = "scheduled_at", nullable = false)
    private LocalDateTime scheduledAt;
    
    @Column(name = "status", length = 50)
    private String status = "ACTIVO"; // ACTIVO, CANCELADO
    
    // Relación ManyToOne con VenueEntity
    // Eager solo cuando sea necesario, normalmente Lazy
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "venue_id", nullable = false, foreignKey = @ForeignKey(name = "fk_event_venue"))
    private VenueEntity venue;
    
    // Relación ManyToMany con CategoryEntity
    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "event_category",
        joinColumns = @JoinColumn(name = "event_id", foreignKey = @ForeignKey(name = "fk_event_category_event")),
        inverseJoinColumns = @JoinColumn(name = "category_id", foreignKey = @ForeignKey(name = "fk_event_category_category"))
    )
    private List<CategoryEntity> categories = new ArrayList<>();
    
    public EventEntity() {
    }
    
    public EventEntity(Long id, String name, String description, LocalDateTime scheduledAt, VenueEntity venue) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.scheduledAt = scheduledAt;
        this.venue = venue;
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
    
    public LocalDateTime getScheduledAt() {
        return scheduledAt;
    }
    
    public void setScheduledAt(LocalDateTime scheduledAt) {
        this.scheduledAt = scheduledAt;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public VenueEntity getVenue() {
        return venue;
    }
    
    public void setVenue(VenueEntity venue) {
        this.venue = venue;
    }
    
    public List<CategoryEntity> getCategories() {
        return categories;
    }
    
    public void setCategories(List<CategoryEntity> categories) {
        this.categories = categories;
    }
}

