package com.codeup.catalogo.infraestructura.persistencia.repository;

import com.codeup.catalogo.infraestructura.persistencia.entity.EventEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para EventEntity.
 * Proporciona métodos de consulta optimizados con JPQL y EntityGraph.
 */
@Repository
public interface EventJpaRepository extends JpaRepository<EventEntity, Long>, JpaSpecificationExecutor<EventEntity> {
    
    /**
     * Buscar eventos por venue usando JPQL.
     */
    @Query("SELECT e FROM EventEntity e WHERE e.venue.id = :venueId ORDER BY e.scheduledAt ASC")
    List<EventEntity> findByVenueId(@Param("venueId") Long venueId);
    
    /**
     * Buscar eventos por venue con venue cargado (evita N+1).
     */
    @Query("SELECT e FROM EventEntity e JOIN FETCH e.venue WHERE e.venue.id = :venueId ORDER BY e.scheduledAt ASC")
    List<EventEntity> findByVenueIdWithVenue(@Param("venueId") Long venueId);
    
    /**
     * Buscar eventos por rango de fechas usando JPQL.
     */
    @Query("SELECT e FROM EventEntity e WHERE e.scheduledAt BETWEEN :startDate AND :endDate ORDER BY e.scheduledAt ASC")
    List<EventEntity> findByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    /**
     * Buscar eventos por estado.
     */
    @Query("SELECT e FROM EventEntity e WHERE e.status = :status ORDER BY e.scheduledAt ASC")
    List<EventEntity> findByStatus(@Param("status") String status);
    
    /**
     * Buscar eventos por fecha específica.
     * Busca eventos del mismo día usando rango de fechas.
     */
    @Query("SELECT e FROM EventEntity e WHERE e.scheduledAt >= :startOfDay AND e.scheduledAt < :endOfDay ORDER BY e.scheduledAt ASC")
    List<EventEntity> findByDate(@Param("startOfDay") LocalDateTime startOfDay, @Param("endOfDay") LocalDateTime endOfDay);
    
    /**
     * Buscar evento por ID con venue y categorías cargadas (evita N+1).
     * Usa EntityGraph para optimizar la carga.
     */
    @EntityGraph(attributePaths = {"venue", "categories"})
    @Query("SELECT e FROM EventEntity e WHERE e.id = :id")
    Optional<EventEntity> findByIdWithRelations(@Param("id") Long id);
    
    /**
     * Buscar todos los eventos con venue cargado (evita N+1).
     */
    @Query("SELECT DISTINCT e FROM EventEntity e JOIN FETCH e.venue ORDER BY e.scheduledAt ASC")
    List<EventEntity> findAllWithVenue();
    
    /**
     * Buscar eventos activos por venue.
     */
    @Query("SELECT e FROM EventEntity e JOIN FETCH e.venue WHERE e.venue.id = :venueId AND e.status = 'ACTIVO' ORDER BY e.scheduledAt ASC")
    List<EventEntity> findActiveEventsByVenueId(@Param("venueId") Long venueId);
}

