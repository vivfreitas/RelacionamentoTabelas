package org.com.programming.livros.entities.categoriaEntity.DTOs;

import org.com.programming.livros.entities.categoriaEntity.CategoriaEntity;

public record CategoriaSimplesDTO(Long id, String nome) {
    // Este construtor "traduz" a Entidade para este DTO
    public CategoriaSimplesDTO(CategoriaEntity categoria) {
        this(categoria.getIdCategorias(), categoria.getNameCategoria());
    }
}
