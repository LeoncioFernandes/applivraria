package com.atividade.pos.applivraria.controller;

import java.net.URI;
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

import com.atividade.pos.applivraria.dto.ExemplarLivroDto;
import com.atividade.pos.applivraria.dto.ExemplarLivroQuantidadeDto;
import com.atividade.pos.applivraria.enums.StatusLivro;
import com.atividade.pos.applivraria.service.ExemplarLivroService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/exemplares-livros")
@RequiredArgsConstructor
public class ExemplarLivroControllerV1 {

  private final ExemplarLivroService exemplarLivroService;

  @GetMapping
  public ResponseEntity<Page<ExemplarLivroDto>> findAll(
    @PageableDefault(size = 5, sort = {"livro_id"}, direction = Sort.Direction.ASC)
    Pageable pagination
  ){
    return ResponseEntity.ok(exemplarLivroService.findAll(pagination));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ExemplarLivroDto> findById(
    @PathVariable("id") UUID id
  ){
    return ResponseEntity.ok(exemplarLivroService.findById(id));
  }

  @GetMapping("/by-titulo")
  public ResponseEntity<Page<ExemplarLivroDto>> findByTitulo(
    @RequestParam("titulo") String titulo,
    Pageable pagination
  ){
    return ResponseEntity.ok(exemplarLivroService.findByTitulo(titulo, pagination));
  }

  @GetMapping("/quantidade/{id}")
  public ResponseEntity<ExemplarLivroQuantidadeDto> qtdeByStatus(
    @PathVariable("id") UUID id,
    @RequestParam(name = "status", required = false) StatusLivro status
  ){
    return ResponseEntity.ok(exemplarLivroService.qtdeByStatus(id, status));
  }

  @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<ExemplarLivroDto> save (
    @Valid @RequestBody ExemplarLivroDto exemplarLivroDto,
    UriComponentsBuilder uBuilder
  ){
    var exemplarLivroDtoSaved = exemplarLivroService.save(exemplarLivroDto);
    URI uri = uBuilder
              .path("/api/v1/exemplares-livros/{id}")
              .buildAndExpand(exemplarLivroDtoSaved.id())
              .toUri();
    return ResponseEntity.created(uri).body(exemplarLivroDtoSaved);
  }

  @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<ExemplarLivroDto> update(
    @PathVariable("id") UUID id,
    @Valid @RequestBody ExemplarLivroDto exemplarLivroDto
  ){
    return ResponseEntity.ok(exemplarLivroService.update(id, exemplarLivroDto));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> deleteById(
    @PathVariable("id") UUID id
  ){
    exemplarLivroService.deleteById(id);
    return ResponseEntity.noContent().build();
  }

}
