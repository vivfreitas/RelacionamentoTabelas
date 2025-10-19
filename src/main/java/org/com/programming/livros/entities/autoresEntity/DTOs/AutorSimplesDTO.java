package org.com.programming.livros.entities.autoresEntity.DTOs;

import org.com.programming.livros.entities.autoresEntity.AutorEntity;

public record AutorSimplesDTO(Long id, String nome){
    // Construtor "tradutor"
    public AutorSimplesDTO(AutorEntity autor) {
        this(autor.getIdAutor(), autor.getNomeAutor());
    }
}
