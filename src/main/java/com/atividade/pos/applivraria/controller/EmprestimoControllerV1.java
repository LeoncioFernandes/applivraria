package com.atividade.pos.applivraria.controller;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import com.atividade.pos.applivraria.dto.EmprestimoDto;
import com.atividade.pos.applivraria.service.EmprestimoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/emprestimos")
@RequiredArgsConstructor
public class EmprestimoControllerV1 {

  private final EmprestimoService emprestimoService;

  @GetMapping
  public ResponseEntity<Page<EmprestimoDto>> findAll(
    @PageableDefault(size = 5, sort = {"nome"}, direction = Sort.Direction.ASC)
    Pageable pagination
  ){
    return ResponseEntity.ok(emprestimoService.findAll(pagination));
  }

  @GetMapping("/{id}")
  public ResponseEntity<EmprestimoDto> findById(
    @PathVariable("id") UUID id
  ){
    return ResponseEntity.ok(emprestimoService.findById(id));
  }

  @GetMapping("/by-date")
  public ResponseEntity<Page<EmprestimoDto>> findByDataEmprestimoInicioFim(
    @PageableDefault(size = 5, sort = {"dataHoraEmprestimo"}, direction = Sort.Direction.ASC)
    @RequestParam("inicio") LocalDateTime inicio,
    @RequestParam("fim") LocalDateTime fim,
    Pageable pagination
  ){
    return ResponseEntity.ok(emprestimoService.findByDataEmprestimoInicioFim(inicio, fim, pagination));
  }

  @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<EmprestimoDto> save (
    @Valid @RequestBody EmprestimoDto emprestimoDto,
    UriComponentsBuilder uBuilder
  ){
    var emprestimoDtoSaved = emprestimoService.save(emprestimoDto);
    URI uri = uBuilder
              .path("/api/v1/emprestimos/{id}")
              .buildAndExpand(emprestimoDtoSaved.id())
              .toUri();
    return ResponseEntity.created(uri).body(emprestimoDtoSaved);
  }

  @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<EmprestimoDto> update(
    @PathVariable("id") UUID id,
    @Valid @RequestBody EmprestimoDto emprestimoDto
  ){
    return ResponseEntity.ok(emprestimoService.update(id, emprestimoDto));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> deleteById(
    @PathVariable("id") UUID id
  ){
    emprestimoService.deleteById(id);
    return ResponseEntity.noContent().build();
  }

}
