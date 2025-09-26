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

import com.atividade.pos.applivraria.dto.LivroDto;
import com.atividade.pos.applivraria.service.LivroService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/livros")
@RequiredArgsConstructor
public class LivroControllerV1 {

  private final LivroService livroService;

  @GetMapping
  public ResponseEntity<Page<LivroDto>> findAll(
    @PageableDefault(size = 5, sort = {"titulo"}, direction = Sort.Direction.ASC)
    Pageable pagination
  ){
    return ResponseEntity.ok(livroService.findAll(pagination));
  }

  @GetMapping("/{id}")
  public ResponseEntity<LivroDto> findById(
    @PathVariable("id") UUID id
  ){
    return ResponseEntity.ok(livroService.findById(id));
  }

  @GetMapping("/by-titulo")
  public ResponseEntity<Page<LivroDto>> findByTitulo(
    @RequestParam("titulo") String titulo,
    Pageable pagination
  ){
    return ResponseEntity.ok(livroService.findByTitulo(titulo, pagination));
  }

  @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<LivroDto> save (
    @Valid @RequestBody LivroDto livroDto,
    UriComponentsBuilder uBuilder
  ){
    var livroDtoSaved = livroService.save(livroDto);
    URI uri = uBuilder
              .path("/api/v1/livros/{id}")
              .buildAndExpand(livroDtoSaved.id())
              .toUri();
    return ResponseEntity.created(uri).body(livroDtoSaved);
  }

  @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<LivroDto> update(
    @PathVariable("id") UUID id,
    @Valid @RequestBody LivroDto livroDto
  ){
    return ResponseEntity.ok(livroService.update(id, livroDto));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> deleteById(
    @PathVariable("id") UUID id
  ){
    livroService.deleteById(id);
    return ResponseEntity.noContent().build();
  }

}
