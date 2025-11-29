package com.codeup.catalogo.infraestructura.persistencia.repository;

import com.codeup.catalogo.infraestructura.persistencia.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio JPA para RoleEntity.
 */
@Repository
public interface RoleJpaRepository extends JpaRepository<RoleEntity, Long> {
    
    Optional<RoleEntity> findByName(String name);
}

