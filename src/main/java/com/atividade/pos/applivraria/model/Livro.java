package com.atividade.pos.applivraria.model;

import java.util.List;
import java.util.UUID;

import com.atividade.pos.applivraria.dto.LivroDto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_livros")
public class Livro {

  @Id
  @GeneratedValue
  private UUID id;

  @Column
  private String titulo;

  @Lob
  @Column
  private String descricao;

  @Column(nullable = false)
  private Integer qtdePaginas;

  @ManyToMany
  @JoinTable(
    name = "tb_livros_autores",
    joinColumns = @JoinColumn(name = "livro_id"),
    inverseJoinColumns = @JoinColumn(name = "autor_id")
  )
  private List<Autor> autores;

  @OneToMany(mappedBy = "livro", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<ExemplarLivro> exemplares;

  public static Livro fromDto(LivroDto livroDto){
    var livro = new Livro();
    livro.setId(livroDto.id());
    livro.setTitulo(livroDto.titulo());
    livro.setDescricao(livroDto.descricao());
    livro.setQtdePaginas(livroDto.qtdePaginas());

    // livro.setAutores(livroDto.autores());
    // livro.setExemplares(livroDto.exemplares());
    
    return livro;
  }
  
}
