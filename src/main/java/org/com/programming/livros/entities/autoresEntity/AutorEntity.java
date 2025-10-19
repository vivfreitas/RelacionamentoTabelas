package org.com.programming.livros.entities.autoresEntity;

import jakarta.persistence.*;
import org.com.programming.livros.entities.livrosEntity.LivrosEntity;

import java.util.List;

@Entity
@Table(name = "tb_autor")
public class AutorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAutor;

    private String nomeAutor;

    @OneToMany(mappedBy = "autorEntity")
    List<LivrosEntity> livros;

    public AutorEntity(){}

    public AutorEntity(Long idAutor, String nomeAutor, List<LivrosEntity> livros) {
        this.idAutor = idAutor;
        this.nomeAutor = nomeAutor;
        this.livros = livros;
    }

    public Long getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(Long idAutor) {
        this.idAutor = idAutor;
    }

    public String getNomeAutor() {
        return nomeAutor;
    }

    public void setNomeAutor(String nomeAutor) {
        this.nomeAutor = nomeAutor;
    }

    public List<LivrosEntity> getLivros() {
        return livros;
    }

    public void setLivros(List<LivrosEntity> livros) {
        this.livros = livros;
    }
}