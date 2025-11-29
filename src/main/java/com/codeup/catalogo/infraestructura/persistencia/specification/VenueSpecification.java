package com.codeup.catalogo.infraestructura.persistencia.specification;

import com.codeup.catalogo.infraestructura.persistencia.entity.VenueEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

/**
 * Specifications para filtros dinámicos de VenueEntity.
 */
public class VenueSpecification {
    
    /**
     * Filtro por capacidad mínima.
     */
    public static Specification<VenueEntity> hasMinCapacity(Integer minCapacity) {
        return (root, query, cb) -> {
            if (minCapacity == null) {
                return cb.conjunction();
            }
            return cb.greaterThanOrEqualTo(root.get("capacity"), minCapacity);
        };
    }
    
    /**
     * Filtro por capacidad máxima.
     */
    public static Specification<VenueEntity> hasMaxCapacity(Integer maxCapacity) {
        return (root, query, cb) -> {
            if (maxCapacity == null) {
                return cb.conjunction();
            }
            return cb.lessThanOrEqualTo(root.get("capacity"), maxCapacity);
        };
    }
    
    /**
     * Filtro por rango de capacidad.
     */
    public static Specification<VenueEntity> capacityBetween(Integer minCapacity, Integer maxCapacity) {
        return (root, query, cb) -> {
            if (minCapacity == null && maxCapacity == null) {
                return cb.conjunction();
            }
            Predicate minPredicate = minCapacity != null 
                    ? cb.greaterThanOrEqualTo(root.get("capacity"), minCapacity) 
                    : cb.conjunction();
            Predicate maxPredicate = maxCapacity != null 
                    ? cb.lessThanOrEqualTo(root.get("capacity"), maxCapacity) 
                    : cb.conjunction();
            return cb.and(minPredicate, maxPredicate);
        };
    }
    
    /**
     * Filtro por dirección (búsqueda parcial).
     */
    public static Specification<VenueEntity> addressContains(String address) {
        return (root, query, cb) -> {
            if (address == null || address.isEmpty()) {
                return cb.conjunction();
            }
            return cb.like(cb.lower(root.get("address")), "%" + address.toLowerCase() + "%");
        };
    }
}

