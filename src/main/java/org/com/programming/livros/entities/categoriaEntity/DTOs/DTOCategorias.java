package org.com.programming.livros.entities.categoriaEntity.DTOs;

import org.com.programming.livros.entities.DTOIdentificador;

import java.util.List;

public record DTOCategorias(String nomeCategoria, List<DTOIdentificador> livrosList) {
}
