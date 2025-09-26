package com.atividade.pos.applivraria.service;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.atividade.pos.applivraria.dto.ExemplarLivroDto;
import com.atividade.pos.applivraria.dto.ExemplarLivroQuantidadeDto;
import com.atividade.pos.applivraria.enums.StatusLivro;
import com.atividade.pos.applivraria.model.ExemplarLivro;
import com.atividade.pos.applivraria.repository.ExemplarLivroRepository;
import com.atividade.pos.applivraria.repository.LivroRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExemplarLivroServiceImpl implements ExemplarLivroService {

  private final ExemplarLivroRepository exemplarLivroRepository;
  private final LivroRepository livroRepository;
  
  @Override
  public Page<ExemplarLivroDto> findAll(Pageable pagination) {
    return exemplarLivroRepository.findAll(pagination).map(ExemplarLivroDto::new);
  }

  @Override
  public ExemplarLivroDto findById(UUID id) {
    return exemplarLivroRepository
      .findById(id)
      .map(ExemplarLivroDto::new)
      .orElseThrow(() -> new EntityNotFoundException("Exemplar de Livro não encontrado."));
  }

  @Override
  public Page<ExemplarLivroDto> findByTitulo(String titulo, Pageable pagination) {
    return exemplarLivroRepository
      .findByLivroTituloContaining(titulo, pagination)
      .map(ExemplarLivroDto::new);
  }

  @Transactional
  @Override
  public ExemplarLivroDto save(ExemplarLivroDto exemplarLivroDto) {

    var livro = livroRepository
                .findById(exemplarLivroDto.livroId())
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));

    var exemplarLivro = new ExemplarLivro();
    exemplarLivro.setLivro(livro);
    exemplarLivro.setStatusLivro(exemplarLivroDto.statusLivro());
    exemplarLivro.setStatusConservacao(exemplarLivroDto.statusConservacao());

    return new ExemplarLivroDto(exemplarLivroRepository.save(exemplarLivro));
  }

  @Transactional
  @Override
  public ExemplarLivroDto update(UUID id, ExemplarLivroDto exemplarLivroDto) {

    var exemplarLivro = exemplarLivroRepository
                        .findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Exemplar de Livro não encontrado."));
    
    var livro = livroRepository
                .findById(exemplarLivroDto.livroId())
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));

    exemplarLivro.setLivro(livro);
    exemplarLivro.setStatusLivro(exemplarLivroDto.statusLivro());
    exemplarLivro.setStatusConservacao(exemplarLivroDto.statusConservacao());

    return new ExemplarLivroDto(exemplarLivroRepository.save(exemplarLivro));
  }

  @Transactional
  @Override
  public void deleteById(UUID id) {
    var exemplarLivro = exemplarLivroRepository
                        .findById(id)
                        .orElseThrow(() -> new EntityNotFoundException("Exemplar de Livro não encontrado."));
    exemplarLivroRepository.deleteById(id);
  }

  @Override
  public ExemplarLivroQuantidadeDto qtdeByStatus(UUID livroId, StatusLivro statusLivro) {
    var livro = livroRepository
                .findById(livroId)
                .orElseThrow(() -> new EntityNotFoundException("Livro não encontrado"));
    
    List<ExemplarLivroQuantidadeDto.StatusQuantidadeDto> resumo;
    Long totalExemplares;

    if (statusLivro != null) {
        Long qtde = exemplarLivroRepository.countByLivroIdAndStatusLivro(livroId, statusLivro);
        resumo = List.of(new ExemplarLivroQuantidadeDto.StatusQuantidadeDto(statusLivro, qtde));
        totalExemplares = qtde;
    }else{
        resumo = Arrays.stream(StatusLivro.values())
                .map(st -> new ExemplarLivroQuantidadeDto.StatusQuantidadeDto(
                  st,
                  exemplarLivroRepository.countByLivroIdAndStatusLivro(livroId, st)
                ))
                .toList();
        totalExemplares = exemplarLivroRepository.countByLivroId(livroId);
    }

    return new ExemplarLivroQuantidadeDto(livroId, livro.getTitulo(), resumo, totalExemplares);
  }


}
