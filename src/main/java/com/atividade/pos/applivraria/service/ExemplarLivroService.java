package com.atividade.pos.applivraria.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.atividade.pos.applivraria.dto.ExemplarLivroDto;
import com.atividade.pos.applivraria.dto.ExemplarLivroQuantidadeDto;
import com.atividade.pos.applivraria.enums.StatusLivro;

public interface ExemplarLivroService {

  Page<ExemplarLivroDto> findAll(Pageable pagination);
  ExemplarLivroDto findById(UUID id);
  Page<ExemplarLivroDto> findByTitulo(String titulo, Pageable pagination);
  ExemplarLivroQuantidadeDto qtdeByStatus(UUID livroId, StatusLivro statusLivro);
  ExemplarLivroDto save(ExemplarLivroDto livroDto);
  ExemplarLivroDto update(UUID id, ExemplarLivroDto livroDto);
  void deleteById(UUID id);

}
