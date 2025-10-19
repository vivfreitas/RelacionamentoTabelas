package org.com.programming.livros.entities.categoriaEntity;

import jakarta.persistence.*;
import org.com.programming.livros.entities.livrosEntity.LivrosEntity;

import java.util.List;

@Entity
@Table(name = "tb_categorias")
public class CategoriaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCategorias;

    private String nameCategoria;

    @ManyToMany(mappedBy = "catetoriaEntities")
    List<LivrosEntity> livrosEntities;

    public CategoriaEntity(){}

    public CategoriaEntity(Long idCategorias, String nameCategoria, List<LivrosEntity> livrosEntities) {
        this.idCategorias = idCategorias;
        this.nameCategoria = nameCategoria;
        this.livrosEntities = livrosEntities;
    }

    public Long getIdCategorias() {
        return idCategorias;
    }

    public void setIdCategorias(Long idCategorias) {
        this.idCategorias = idCategorias;
    }

    public String getNameCategoria() {
        return nameCategoria;
    }

    public void setNameCategoria(String nameCategoria) {
        this.nameCategoria = nameCategoria;
    }

    public List<LivrosEntity> getLivrosEntities() {
        return livrosEntities;
    }

    public void setLivrosEntities(List<LivrosEntity> livrosEntities) {
        this.livrosEntities = livrosEntities;
    }
}