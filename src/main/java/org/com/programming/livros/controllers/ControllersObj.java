package org.com.programming.livros.controllers;

import org.com.programming.livros.entities.livrosEntity.DTOs.DTOlivros;
import org.com.programming.livros.entities.livrosEntity.DTOs.LivrosRespostaDTO;
import org.com.programming.livros.entities.livrosEntity.LivrosEntity;
import org.com.programming.livros.service.AutoresService;
import org.com.programming.livros.service.CategoriasService;
import org.com.programming.livros.service.LivrosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("estudo")
@RestController
public  class ControllersObj {

    private final LivrosService livrosService;
    private final CategoriasService categoriasService;
    private final AutoresService autoresService;


    public ControllersObj(LivrosService livrosService, CategoriasService categoriasService, AutoresService autoresService) {
        this.livrosService = livrosService;
        this.categoriasService = categoriasService;
        this.autoresService = autoresService;
    }

    @PostMapping("createLivros")
    public ResponseEntity<LivrosRespostaDTO> criarLivros( @RequestBody DTOlivros livrosEntity){
        LivrosRespostaDTO obj = livrosService.createLivros(livrosEntity);
        return ResponseEntity.ok(obj);
    }
}