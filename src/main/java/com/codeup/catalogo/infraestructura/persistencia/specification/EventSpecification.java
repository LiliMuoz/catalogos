package com.codeup.catalogo.infraestructura.persistencia.specification;

import com.codeup.catalogo.infraestructura.persistencia.entity.EventEntity;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Specifications para filtros dinámicos de EventEntity.
 * Permite construir consultas dinámicas sin escribir múltiples métodos.
 */
public class EventSpecification {
    
    /**
     * Filtro por estado del evento.
     */
    public static Specification<EventEntity> hasStatus(String status) {
        return (root, query, cb) -> {
            if (status == null || status.isEmpty()) {
                return cb.conjunction();
            }
            return cb.equal(root.get("status"), status);
        };
    }
    
    /**
     * Filtro por venue específico.
     */
    public static Specification<EventEntity> hasVenueId(Long venueId) {
        return (root, query, cb) -> {
            if (venueId == null) {
                return cb.conjunction();
            }
            return cb.equal(root.get("venue").get("id"), venueId);
        };
    }
    
    /**
     * Filtro por fecha de inicio (eventos después de esta fecha).
     */
    public static Specification<EventEntity> scheduledAfter(LocalDateTime startDate) {
        return (root, query, cb) -> {
            if (startDate == null) {
                return cb.conjunction();
            }
            return cb.greaterThanOrEqualTo(root.get("scheduledAt"), startDate);
        };
    }
    
    /**
     * Filtro por fecha de fin (eventos antes de esta fecha).
     */
    public static Specification<EventEntity> scheduledBefore(LocalDateTime endDate) {
        return (root, query, cb) -> {
            if (endDate == null) {
                return cb.conjunction();
            }
            return cb.lessThanOrEqualTo(root.get("scheduledAt"), endDate);
        };
    }
    
    /**
     * Filtro por rango de fechas.
     */
    public static Specification<EventEntity> scheduledBetween(LocalDateTime startDate, LocalDateTime endDate) {
        return (root, query, cb) -> {
            if (startDate == null && endDate == null) {
                return cb.conjunction();
            }
            List<Predicate> predicates = new ArrayList<>();
            if (startDate != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("scheduledAt"), startDate));
            }
            if (endDate != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("scheduledAt"), endDate));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
    
    /**
     * Filtro combinado: permite combinar múltiples filtros.
     */
    public static Specification<EventEntity> withFilters(
            String status, 
            Long venueId, 
            LocalDateTime startDate, 
            LocalDateTime endDate) {
        return Specification
                .where(hasStatus(status))
                .and(hasVenueId(venueId))
                .and(scheduledBetween(startDate, endDate));
    }
}

