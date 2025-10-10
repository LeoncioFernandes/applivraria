package com.atividade.pos.applivraria.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.atividade.pos.applivraria.enums.StatusEmprestimo;
import com.atividade.pos.applivraria.model.Emprestimo;

public record EmprestimoResumoDto(
  UUID id,
  LocalDateTime dataHoraEmprestimo,
  LocalDateTime dataHoraDevolucao,
  StatusEmprestimo statusEmprestimo
) {

  public static EmprestimoResumoDto fromEntity(Emprestimo emprestimo) {
        if (emprestimo == null) return null;

        return new EmprestimoResumoDto(
            emprestimo.getId(),
            emprestimo.getDataHoraEmprestimo(),
            emprestimo.getDataHoraDevolucao(),
            emprestimo.getStatusEmprestimo()
        );
    }

}
