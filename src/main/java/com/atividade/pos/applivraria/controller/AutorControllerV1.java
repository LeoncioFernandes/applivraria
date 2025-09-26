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

import com.atividade.pos.applivraria.dto.AutorDto;
import com.atividade.pos.applivraria.service.AutorService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/autores")
@RequiredArgsConstructor
public class AutorControllerV1 {

  private final AutorService autorService;

  @GetMapping
  public ResponseEntity<Page<AutorDto>> findAll(
    @PageableDefault(size = 5, sort = {"nome"}, direction = Sort.Direction.ASC)
    Pageable pagination
  ){
    return ResponseEntity.ok(autorService.findAll(pagination));
  }

  @GetMapping("/{id}")
  public ResponseEntity<AutorDto> findById(
    @PathVariable("id") UUID id
  ){
    return ResponseEntity.ok(autorService.findById(id));
  }

  @GetMapping("/by-nome")
  public ResponseEntity<Page<AutorDto>> findByNome(
    @RequestParam("nome") String nome,
    Pageable pagination
  ){
    return ResponseEntity.ok(autorService.findByNome(nome, pagination));
  }

  @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<AutorDto> save (
    @Valid @RequestBody AutorDto autorDto,
    UriComponentsBuilder uBuilder
  ){
    var autorDtoSaved = autorService.save(autorDto);
    URI uri = uBuilder
              .path("/api/v1/autores/{id}")
              .buildAndExpand(autorDtoSaved.id())
              .toUri();
    return ResponseEntity.created(uri).body(autorDtoSaved);
  }

  @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<AutorDto> update(
    @PathVariable("id") UUID id,
    @Valid @RequestBody AutorDto autorDto
  ){
    return ResponseEntity.ok(autorService.update(id, autorDto));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> deleteById(
    @PathVariable("id") UUID id
  ){
    autorService.deleteById(id);
    return ResponseEntity.noContent().build();
  }

}
