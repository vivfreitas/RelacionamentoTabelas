package org.com.programming.livros.service;

import jakarta.persistence.EntityNotFoundException;
import org.com.programming.livros.entities.DTOIdentificador;
import org.com.programming.livros.entities.autoresEntity.AutorEntity;
import org.com.programming.livros.entities.autoresEntity.DTOs.DTOlivros_auth;
import org.com.programming.livros.entities.livrosEntity.LivrosEntity;
import org.com.programming.livros.jpa.AutoresJpa;
import org.com.programming.livros.jpa.LivrosJpa;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AutoresService {

    private final AutoresJpa autoresJpa;
    private final LivrosJpa livrosJpa;

    public AutoresService(AutoresJpa autoresJpa, LivrosJpa livrosJpa) {
        this.autoresJpa = autoresJpa;
        this.livrosJpa = livrosJpa;
    }

    public AutorEntity autorEntity(DTOlivros_auth autorEntity){

        List<LivrosEntity> livrosEntities = new ArrayList<>();

        for (DTOIdentificador entity: autorEntity.idLivros()){
            LivrosEntity livroEncontrado = livrosJpa.findById(entity.identificador())
                    .orElseThrow(() -> new EntityNotFoundException("Livro não localizado"));
            livrosEntities.add(livroEncontrado);
        }

        AutorEntity entity = new AutorEntity();
        entity.setNomeAutor(autorEntity.nomeAutor());
        entity.setLivros(livrosEntities);

        return entity;
    }
}