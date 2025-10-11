package com.atividade.pos.applivraria.exception;

import java.time.LocalDateTime;
import java.util.Arrays;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.atividade.pos.applivraria.dto.ResponseExceptionDto;

import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;

@ControllerAdvice
@Slf4j
public class GlobalHandlerException {

  @ExceptionHandler(EntityNotFoundException.class)
  public ResponseEntity<ResponseExceptionDto> handleEntityNotFound(EntityNotFoundException ex){
    log.error(Arrays.toString(ex.getStackTrace()));
    return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(new ResponseExceptionDto(
                    LocalDateTime.now(),
                    HttpStatus.NOT_FOUND.value(),
                    "Not Found",
                    ex.getMessage()
            ));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ResponseExceptionDto> handleGenericException(Exception ex){
    
    return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(new ResponseExceptionDto(
                    LocalDateTime.now(),
                    HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    "Internal Server Error",
                    ex.getMessage()
            ));
  }
}
