package com.codeup.catalogo.infraestructura.dto;

/**
 * DTO para transporte de datos de Venue.
 * Usado en la capa de infraestructura para comunicación HTTP.
 */
public class VenueDTO {

    private Long id;

    private String name;

    private String address;

    private Integer capacity;

    public VenueDTO() {
    }

    public VenueDTO(Long id, String name, String address, Integer capacity) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.capacity = capacity;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }
}

