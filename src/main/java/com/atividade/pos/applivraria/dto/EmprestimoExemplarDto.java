package com.atividade.pos.applivraria.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import com.atividade.pos.applivraria.model.EmprestimoExemplar;

public record EmprestimoExemplarDto(
    UUID id,
    UUID emprestimoId,
    UUID exemplarId,
    LocalDateTime dataHoraEmprestimo,
    LocalDateTime dataHoraDevolucao
) {

    public static EmprestimoExemplarDto fromEntity(EmprestimoExemplar emprestimoExemplar) {
        return new EmprestimoExemplarDto(
            emprestimoExemplar.getId(),
            emprestimoExemplar.getEmprestimo().getId(),
            emprestimoExemplar.getExemplar().getId(),
            emprestimoExemplar.getDataHoraEmprestimo(),
            emprestimoExemplar.getDataHoraDevolucao()
    );
}
}
