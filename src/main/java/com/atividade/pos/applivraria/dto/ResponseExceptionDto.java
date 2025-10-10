package com.atividade.pos.applivraria.dto;

import java.time.LocalDateTime;

public record ResponseExceptionDto(
  LocalDateTime dataHoraExcecao,
  Integer status,
  String error,
  String message
) {

}
