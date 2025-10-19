package org.com.programming.livros.jpa;

import org.com.programming.livros.entities.livrosEntity.LivrosEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivrosJpa extends JpaRepository<LivrosEntity, Long> {
}
