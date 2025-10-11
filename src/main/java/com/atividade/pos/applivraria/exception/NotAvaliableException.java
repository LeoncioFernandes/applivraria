package com.atividade.pos.applivraria.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NO_CONTENT)
public class NotAvaliableException extends RuntimeException {

  public NotAvaliableException(String message){
    super(message);
  }
  
}
