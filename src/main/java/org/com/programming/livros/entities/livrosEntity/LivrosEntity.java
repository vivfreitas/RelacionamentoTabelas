package org.com.programming.livros.entities.livrosEntity;

import jakarta.persistence.*;
import org.com.programming.livros.entities.autoresEntity.AutorEntity;
import org.com.programming.livros.entities.categoriaEntity.CategoriaEntity;

import java.util.List;

@Entity
@Table(name = "tb_livros")
public class LivrosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLivros;

    private String nomeLivros;

    /* UM LIVRO PODE TER UM AUTOR */
    @ManyToOne
    @JoinColumn(name = "livros_id") /* SERÁ O NOME DA NOSSA COLUNA QUE VAI SUPORTAR A CHAVE ESTRANGEIRA. */
    private AutorEntity autorEntity;

    /* MUITOS LIVRO PODEM TER VÁRIAS CATEGORIAS */
    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "categorias_livros",
            joinColumns = @JoinColumn(name = "livros_id"), /* NOME DOS IDs DAS COLUNAS. */
            inverseJoinColumns = @JoinColumn(name = "categoria_id")
    )
    private List<CategoriaEntity> catetoriaEntities;

    public LivrosEntity(){}

    public LivrosEntity(Long idLivros, String nomeLivros, AutorEntity autorEntity, List<CategoriaEntity> catetoriaEntities) {
        this.idLivros = idLivros;
        this.nomeLivros = nomeLivros;
        this.autorEntity = autorEntity;
        this.catetoriaEntities = catetoriaEntities;
    }

    public Long getIdLivros() {
        return idLivros;
    }

    public void setIdLivros(Long idLivros) {
        this.idLivros = idLivros;
    }

    public String getNomeLivros() {
        return nomeLivros;
    }

    public void setNomeLivros(String nomeLivros) {
        this.nomeLivros = nomeLivros;
    }

    public AutorEntity getAutorEntity() {
        return autorEntity;
    }

    public void setAutorEntity(AutorEntity autorEntity) {
        this.autorEntity = autorEntity;
    }

    public List<CategoriaEntity> getCatetoriaEntities() {
        return catetoriaEntities;
    }

    public void setCatetoriaEntities(List<CategoriaEntity> catetoriaEntities) {
        this.catetoriaEntities = catetoriaEntities;
    }
}