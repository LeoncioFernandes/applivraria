package com.atividade.pos.applivraria.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.atividade.pos.applivraria.enums.StatusEmprestimo;
import com.atividade.pos.applivraria.model.Emprestimo;

import jakarta.validation.constraints.NotNull;

public record EmprestimoDto(
  UUID id,
  @NotNull LocalDateTime dataHoraEmprestimo,
  @NotNull LocalDateTime dataHoraDevolucao,
  @NotNull StatusEmprestimo statusEmprestimo,
  @NotNull UUID usuario_id,
  List<EmprestimoExemplarDto> exemplaresEmprestados
) {

  public static EmprestimoDto fromEntity(Emprestimo emprestimo) {
    return new EmprestimoDto(
        emprestimo.getId(),
        emprestimo.getDataHoraEmprestimo(),
        emprestimo.getDataHoraDevolucao(),
        emprestimo.getStatusEmprestimo(),
        emprestimo.getUsuario().getId(),
        emprestimo.getExemplaresEmprestados()
                  .stream()
                  .map(EmprestimoExemplarDto::fromEntity)
                  .toList()
    );
  }
}
