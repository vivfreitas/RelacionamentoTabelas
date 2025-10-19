package org.com.programming.livros.service;

import jakarta.persistence.EntityNotFoundException;
import org.com.programming.livros.entities.DTOIdentificador;
import org.com.programming.livros.entities.autoresEntity.AutorEntity;
import org.com.programming.livros.entities.categoriaEntity.CategoriaEntity;
import org.com.programming.livros.entities.livrosEntity.DTOs.DTOlivros;
import org.com.programming.livros.entities.livrosEntity.DTOs.LivrosRespostaDTO;
import org.com.programming.livros.entities.livrosEntity.LivrosEntity;
import org.com.programming.livros.jpa.AutoresJpa;
import org.com.programming.livros.jpa.CategoriaJpa;
import org.com.programming.livros.jpa.LivrosJpa;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LivrosService {

    public LivrosService(AutoresJpa autoresJpa, CategoriaJpa categoriaJpa, LivrosJpa livrosJpa) {
        this.autoresJpa = autoresJpa;
        this.categoriaJpa = categoriaJpa;
        this.livrosJpa = livrosJpa;
    }

    private final AutoresJpa autoresJpa;
    private final CategoriaJpa categoriaJpa;
    private final LivrosJpa livrosJpa;


    /* CRIAR O LIVRO */
    public LivrosRespostaDTO createLivros(DTOlivros dtOlivros){

        AutorEntity autorEntity = autoresJpa.findById(dtOlivros.idAutor())
                .orElseThrow(()-> new EntityNotFoundException("Autor não encontrado"));

        List<CategoriaEntity> categoriaEntities = new ArrayList<>();

        for (DTOIdentificador entity: dtOlivros.categoriaLista()){
                CategoriaEntity elementosCategoria = categoriaJpa.findById(entity.identificador())
                        .orElseThrow(() -> new EntityNotFoundException("Categoria não foi encontrada"));

                categoriaEntities.add(elementosCategoria);
        }

        LivrosEntity livrosEntity = new LivrosEntity();
        livrosEntity.setNomeLivros(dtOlivros.nomeLivro());
        livrosEntity.setAutorEntity(autorEntity);
        livrosEntity.setCatetoriaEntities(categoriaEntities);

        LivrosEntity livroSalvo = livrosJpa.save(livrosEntity);

        return new LivrosRespostaDTO(livroSalvo);
    }
}