package com.atividade.pos.applivraria.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.atividade.pos.applivraria.dto.LivroDto;
import com.atividade.pos.applivraria.model.Livro;
import com.atividade.pos.applivraria.repository.AutorRepository;
import com.atividade.pos.applivraria.repository.LivroRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LivroServiceImpl implements LivroService {

  private final LivroRepository livroRepository;
  private final AutorRepository autorRepository;

  @Override
  public Page<LivroDto> findAll(Pageable pagination) {
    return livroRepository.findAll(pagination).map(LivroDto::new);
  }

  @Override
  public LivroDto findById(UUID id) {
    return livroRepository
      .findById(id)
      .map(LivroDto::new)
      .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado."));
  }

  @Override
  public Page<LivroDto> findByTitulo(String titulo, Pageable pagination) {
    return livroRepository
      .findByTituloContaining(titulo, pagination)
      .map(LivroDto::new);
  }

  @Transactional
  @Override
  public LivroDto save(LivroDto livroDto) {
    var livro = new Livro();
    livro.setTitulo(livroDto.titulo());
    livro.setDescricao(livroDto.descricao());
    livro.setQtdePaginas(livroDto.qtdePaginas());

    var autores = autorRepository.findAllById(livroDto.autoresIds());

    if(autores.size() != livroDto.autoresIds().size()){
      throw new EntityNotFoundException("Um ou mais autores não existem no sistema.");
    }

    livro.setAutores(autores);
    return new LivroDto(livroRepository.save(livro));
  }

  @Transactional
  @Override
  public LivroDto update(UUID id, LivroDto livroDto) {
    var livro = livroRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));
    livro.setTitulo(livroDto.titulo());
    livro.setDescricao(livroDto.descricao());
    livro.setQtdePaginas(livroDto.qtdePaginas());

    var autores = autorRepository.findAllById(livroDto.autoresIds());

    if(autores.size() != livroDto.autoresIds().size()){
      throw new EntityNotFoundException("Um ou mais autores não existem no sistema.");
    }
    
    livro.setAutores(autores);

    return new LivroDto(livroRepository.save(livro));
  }

  @Transactional
  @Override
  public void deleteById(UUID id) {
    var livro = livroRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));
    livroRepository.deleteById(id);
  }
  
}
