package org.com.programming.livros.entities.autoresEntity.DTOs;

import org.com.programming.livros.entities.DTOIdentificador;

import java.util.List;

public record DTOlivros_auth(String nomeAutor, List<DTOIdentificador>  idLivros) {
}
