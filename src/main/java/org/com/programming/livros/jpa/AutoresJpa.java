package org.com.programming.livros.jpa;

import org.com.programming.livros.entities.autoresEntity.AutorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutoresJpa extends JpaRepository<AutorEntity, Long> {
}
