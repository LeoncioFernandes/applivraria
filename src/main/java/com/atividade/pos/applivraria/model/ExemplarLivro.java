package com.atividade.pos.applivraria.model;

import java.util.List;
import java.util.UUID;

import com.atividade.pos.applivraria.dto.ExemplarLivroDto;
import com.atividade.pos.applivraria.enums.StatusConservacao;
import com.atividade.pos.applivraria.enums.StatusLivro;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "tb_exemplares_livros")
public class ExemplarLivro {

  @Id
  @GeneratedValue
  private UUID id;

  @ManyToOne
  @JoinColumn(name = "livro_id", nullable = false)
  private Livro livro;

  @OneToMany(mappedBy = "exemplar", cascade = CascadeType.ALL)
  private List<EmprestimoExemplar> historicoEmprestimos;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private StatusLivro statusLivro;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private StatusConservacao statusConservacao;

  public static ExemplarLivro fromDto(ExemplarLivroDto exemplarLivroDto){

    var exemplarLivro = new ExemplarLivro();

    exemplarLivro.setId(exemplarLivroDto.id());
    exemplarLivro.setStatusLivro(exemplarLivroDto.statusLivro());
    exemplarLivro.setStatusConservacao(exemplarLivroDto.statusConservacao());

    return exemplarLivro;
  }
  
}
