package org.com.programming.livros.entities.livrosEntity.DTOs;

import org.com.programming.livros.entities.DTOIdentificador;

import java.util.List;

public record DTOlivros(String nomeLivro, Long idAutor, List<DTOIdentificador> categoriaLista) {
}
