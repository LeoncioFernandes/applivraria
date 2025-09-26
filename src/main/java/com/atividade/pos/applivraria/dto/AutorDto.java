package com.atividade.pos.applivraria.dto;

import java.util.UUID;

import com.atividade.pos.applivraria.model.Autor;

import jakarta.validation.constraints.NotBlank;

public record AutorDto(
  UUID id,
  @NotBlank String nome
) {

  public AutorDto (Autor autor){
    this(
      autor.getId(),
      autor.getNome()
    );
  }
}
