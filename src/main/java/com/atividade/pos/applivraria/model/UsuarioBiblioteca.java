package com.atividade.pos.applivraria.model;

import java.util.List;
import java.util.UUID;

import com.atividade.pos.applivraria.dto.UsuarioBibliotecaDto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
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
@Table(name = "tb_biblioteca_usuarios")
public class UsuarioBiblioteca {

  @Id
  @GeneratedValue
  private UUID id;

  @Column(length = 100, nullable = false)
  private String nome;

  @Column(length = 100, nullable = false)
  private String email;

  @Column(length = 11, unique = true, nullable = false)
  private String cpf;

  @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL)
  private List<Emprestimo> emprestimos;

  public static UsuarioBiblioteca fromDto(UsuarioBibliotecaDto usuarioBibliotecaDto){
    return new UsuarioBiblioteca(
      usuarioBibliotecaDto.id(),
      usuarioBibliotecaDto.nome(),
      usuarioBibliotecaDto.email(),
      usuarioBibliotecaDto.cpf(),
      null
    );
  }

}
