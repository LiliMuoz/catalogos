package com.codeup.catalogo.infraestructura.persistencia.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA para Category.
 * Representa la tabla category en la base de datos.
 */
@Entity
@Table(name = "category")
public class CategoryEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true, length = 100)
    private String name;
    
    // Relación ManyToMany con EventEntity
    @ManyToMany(mappedBy = "categories", fetch = FetchType.LAZY)
    private List<EventEntity> events = new ArrayList<>();
    
    public CategoryEntity() {
    }
    
    public CategoryEntity(Long id, String name) {
        this.id = id;
        this.name = name;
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
    
    public List<EventEntity> getEvents() {
        return events;
    }
    
    public void setEvents(List<EventEntity> events) {
        this.events = events;
    }
}

