package com.atividade.pos.applivraria.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.atividade.pos.applivraria.dto.LivroDto;

public interface LivroService {

  Page<LivroDto> findAll(Pageable pagination);
  LivroDto findById(UUID id);
  Page<LivroDto> findByTitulo(String titulo, Pageable pagination);
  LivroDto save(LivroDto livroDto);
  LivroDto update(UUID id, LivroDto livroDto);
  void deleteById(UUID id);

}
