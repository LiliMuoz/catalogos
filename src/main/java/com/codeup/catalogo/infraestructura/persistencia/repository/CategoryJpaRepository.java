package com.codeup.catalogo.infraestructura.persistencia.repository;

import com.codeup.catalogo.infraestructura.persistencia.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio JPA para CategoryEntity.
 */
@Repository
public interface CategoryJpaRepository extends JpaRepository<CategoryEntity, Long> {
    
    Optional<CategoryEntity> findByName(String name);
}

