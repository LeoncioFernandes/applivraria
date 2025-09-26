package com.atividade.pos.applivraria.dto;

import java.util.UUID;

import com.atividade.pos.applivraria.enums.StatusConservacao;
import com.atividade.pos.applivraria.enums.StatusLivro;
import com.atividade.pos.applivraria.model.ExemplarLivro;

import jakarta.validation.constraints.NotNull;

public record ExemplarLivroDto(
  UUID id,
  @NotNull UUID livroId,
  @NotNull StatusLivro statusLivro,
  @NotNull StatusConservacao statusConservacao
) {

  public ExemplarLivroDto (ExemplarLivro exemplarLivro){
    this(
      exemplarLivro.getId(),
      exemplarLivro.getLivro().getId(),
      exemplarLivro.getStatusLivro(),
      exemplarLivro.getStatusConservacao()
    );
  }

}
