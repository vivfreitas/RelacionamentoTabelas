package org.com.programming.livros.service;

import jakarta.persistence.EntityNotFoundException;
import org.com.programming.livros.entities.DTOIdentificador;
import org.com.programming.livros.entities.categoriaEntity.CategoriaEntity;
import org.com.programming.livros.entities.categoriaEntity.DTOs.DTOCategorias;
import org.com.programming.livros.entities.livrosEntity.LivrosEntity;
import org.com.programming.livros.jpa.CategoriaJpa;
import org.com.programming.livros.jpa.LivrosJpa;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoriasService {

    private final CategoriaJpa categoriaJpa;
    private final LivrosJpa livrosJpa;


    public CategoriasService(CategoriaJpa categoriaJpa, LivrosJpa livrosJpa) {
        this.categoriaJpa = categoriaJpa;
        this.livrosJpa = livrosJpa;
    }

    CategoriaEntity createCategoria(DTOCategorias dtoCategorias){

        List<LivrosEntity> categoriaEntities = new ArrayList<>();

        for (DTOIdentificador entity: dtoCategorias.livrosList()){
            LivrosEntity elementosCategoria = livrosJpa.findById(entity.identificador())
                    .orElseThrow(() -> new EntityNotFoundException("Categoria não foi encontrada"));

            categoriaEntities.add(elementosCategoria);
        }

        CategoriaEntity categoria = new CategoriaEntity();
        categoria.setNameCategoria(dtoCategorias.nomeCategoria());
        categoria.setLivrosEntities(categoriaEntities);

        return categoria;
    }
}