package com.codeup.catalogo.infraestructura.persistencia.repository;

import com.codeup.catalogo.infraestructura.persistencia.entity.VenueEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para VenueEntity.
 * Proporciona métodos de consulta optimizados con JPQL.
 */
@Repository
public interface VenueJpaRepository extends JpaRepository<VenueEntity, Long>, JpaSpecificationExecutor<VenueEntity> {
    
    /**
     * Buscar venues por capacidad mínima usando JPQL.
     */
    @Query("SELECT v FROM VenueEntity v WHERE v.capacity >= :minCapacity ORDER BY v.capacity ASC")
    List<VenueEntity> findByMinCapacity(@Param("minCapacity") Integer minCapacity);
    
    /**
     * Buscar venues por dirección (búsqueda parcial).
     */
    @Query("SELECT v FROM VenueEntity v WHERE v.address LIKE %:address%")
    List<VenueEntity> findByAddressContaining(@Param("address") String address);
    
    /**
     * Buscar venue por ID con eventos cargados (evita N+1).
     */
    @Query("SELECT DISTINCT v FROM VenueEntity v LEFT JOIN FETCH v.events WHERE v.id = :id")
    Optional<VenueEntity> findByIdWithEvents(@Param("id") Long id);
    
    /**
     * Buscar todos los venues con eventos cargados (evita N+1).
     */
    @Query("SELECT DISTINCT v FROM VenueEntity v LEFT JOIN FETCH v.events")
    List<VenueEntity> findAllWithEvents();
}

