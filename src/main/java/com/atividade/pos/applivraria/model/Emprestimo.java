package com.atividade.pos.applivraria.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.atividade.pos.applivraria.enums.StatusEmprestimo;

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
@Table(name = "tb_emprestimos")
public class Emprestimo {

  @Id
  @GeneratedValue
  private UUID id;

  @Column(nullable = false)
  private LocalDateTime dataHoraEmprestimo;

  @Column(nullable = false)
  private LocalDateTime dataHoraDevolucao;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private StatusEmprestimo statusEmprestimo;

  @ManyToOne
  @JoinColumn(name = "usuario_id", nullable = false)
  private UsuarioBiblioteca usuario;

  @OneToMany(mappedBy = "emprestimo", cascade = CascadeType.ALL)
  private List<EmprestimoExemplar> exemplaresEmprestados;

}
