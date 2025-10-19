package org.com.programming.livros.entities.livrosEntity.DTOs;

import org.com.programming.livros.entities.autoresEntity.DTOs.AutorSimplesDTO;
import org.com.programming.livros.entities.categoriaEntity.DTOs.CategoriaSimplesDTO;
import org.com.programming.livros.entities.livrosEntity.LivrosEntity;

import java.util.List;
import java.util.stream.Collectors;

public record LivrosRespostaDTO(Long id, String nome, AutorSimplesDTO autor, List<CategoriaSimplesDTO> categorias) {
    public LivrosRespostaDTO(LivrosEntity livro){
        this(
                livro.getIdLivros(),
                livro.getNomeLivros(),
                new AutorSimplesDTO(livro.getAutorEntity()),
                livro.getCatetoriaEntities().stream()
                        .map(CategoriaSimplesDTO::new) // Para cada entidade, cria um DTO simples
                        .collect(Collectors.toList())
        );
    }
}
