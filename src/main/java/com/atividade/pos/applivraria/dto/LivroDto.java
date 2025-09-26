package com.atividade.pos.applivraria.dto;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.atividade.pos.applivraria.model.Livro;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record LivroDto(
  UUID id,
  @NotBlank String titulo,
  String descricao,
  @NotNull @Positive @Min(1) Integer qtdePaginas,
  @NotNull @Size(min = 1, message = "O livro deve ter pelo menos um autor.") List<UUID> autoresIds
) {

  public LivroDto (Livro livro){
    this(
      livro.getId(),
      livro.getTitulo(),
      livro.getDescricao(),
      livro.getQtdePaginas(),
      livro.getAutores().stream()
           .map(a -> a.getId())
           .collect(Collectors.toList())
    );
  }
  
}
