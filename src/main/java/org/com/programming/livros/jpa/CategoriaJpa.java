package org.com.programming.livros.jpa;

import org.com.programming.livros.entities.categoriaEntity.CategoriaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaJpa extends JpaRepository<CategoriaEntity, Long> {
}
