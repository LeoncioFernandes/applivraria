package com.atividade.pos.applivraria.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "tb_emprestimos_exemplares")
public class EmprestimoExemplar {

  @Id
  @GeneratedValue
  private UUID id;

  @ManyToOne
  @JoinColumn(name = "emprestimo_id", nullable = false)
  private Emprestimo emprestimo;

  @ManyToOne
  @JoinColumn(name = "exemplar_id", nullable = false)
  private ExemplarLivro exemplar;

  @Column(nullable = false)
  private LocalDateTime dataHoraEmprestimo;

  @Column
  private LocalDateTime dataHoraDevolucao;
  
}
