package com.atividade.pos.applivraria.dto;

import java.util.List;
import java.util.UUID;

import com.atividade.pos.applivraria.enums.StatusLivro;

public record ExemplarLivroQuantidadeDto(
  UUID livroId,
  String titulo,
  List<StatusQuantidadeDto> resumo,
  Long totalExemplares
) {

  public record StatusQuantidadeDto(
    StatusLivro statusLivro,
    Long quantidade
  ) {}

}
