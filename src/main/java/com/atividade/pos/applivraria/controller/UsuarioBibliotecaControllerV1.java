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

import com.atividade.pos.applivraria.dto.UsuarioBibliotecaDto;
import com.atividade.pos.applivraria.service.UsauarioBibliotecaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioBibliotecaControllerV1 {

  private final UsauarioBibliotecaService usauarioBibliotecaService;

  @GetMapping
  public ResponseEntity<Page<UsuarioBibliotecaDto>> findAll(
    @PageableDefault(size = 5, sort = {"nome"}, direction = Sort.Direction.ASC)
    Pageable pagination
  ){
    return ResponseEntity.ok(usauarioBibliotecaService.findAll(pagination));
  }

  @GetMapping("/{id}")
  public ResponseEntity<UsuarioBibliotecaDto> findById(
    @PathVariable("id") UUID id
  ){
    return ResponseEntity.ok(usauarioBibliotecaService.findById(id));
  }

  @GetMapping("/by-nome")
  public ResponseEntity<Page<UsuarioBibliotecaDto>> findByNome(
    @RequestParam("nome") String nome,
    Pageable pagination
  ){
    return ResponseEntity.ok(usauarioBibliotecaService.findByNome(nome, pagination));
  }

  @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<UsuarioBibliotecaDto> save (
    @Valid @RequestBody UsuarioBibliotecaDto usuarioBibliotecaDto,
    UriComponentsBuilder uBuilder
  ){
    var usuarioBibliotecaSaved = usauarioBibliotecaService.save(usuarioBibliotecaDto);
    URI uri = uBuilder
              .path("/api/v1/usuarios/{id}")
              .buildAndExpand(usuarioBibliotecaSaved.id())
              .toUri();
    return ResponseEntity.created(uri).body(usuarioBibliotecaSaved);
  }

  @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<UsuarioBibliotecaDto> update(
    @PathVariable("id") UUID id,
    @Valid @RequestBody UsuarioBibliotecaDto usuarioBibliotecaDto
  ){
    return ResponseEntity.ok(usauarioBibliotecaService.update(id, usuarioBibliotecaDto));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<?> deleteById(
    @PathVariable("id") UUID id
  ){
    usauarioBibliotecaService.deleteById(id);
    return ResponseEntity.noContent().build();
  }

}
