package com.atividade.pos.applivraria.dto;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.atividade.pos.applivraria.model.UsuarioBiblioteca;

import jakarta.validation.constraints.NotBlank;

public record UsuarioBibliotecaDto(
  UUID id,
  @NotBlank String nome,
  @NotBlank String email,
  @NotBlank String cpf,
  List<EmprestimoResumoDto> emprestimos
) {

  public UsuarioBibliotecaDto (UsuarioBiblioteca usuarioBiblioteca){
    this(
      usuarioBiblioteca.getId(),
      usuarioBiblioteca.getNome(),
      usuarioBiblioteca.getEmail(),
      usuarioBiblioteca.getCpf(),
      usuarioBiblioteca.getEmprestimos() != null
                        ? usuarioBiblioteca.getEmprestimos().stream()
                            .map(EmprestimoResumoDto::fromEntity)
                            .collect(Collectors.toList())
                        : List.of()
    );
  }

  public static UsuarioBibliotecaDto fromEntity(UsuarioBiblioteca usuarioBiblioteca) {
    if (usuarioBiblioteca == null) return null;
    return new UsuarioBibliotecaDto(usuarioBiblioteca);
  }

}
