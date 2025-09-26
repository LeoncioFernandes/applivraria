package com.atividade.pos.applivraria.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.atividade.pos.applivraria.dto.AutorDto;
import com.atividade.pos.applivraria.model.Autor;
import com.atividade.pos.applivraria.repository.AutorRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AutorServiceImpl implements AutorService {
  
  private final AutorRepository autorRepository;
  
  @Override
  public Page<AutorDto> findAll(Pageable pagination) {
    return autorRepository.findAll(pagination).map(AutorDto::new);
  }

  @Override
  public AutorDto findById(UUID id) {
    return autorRepository
      .findById(id)
      .map(AutorDto::new)
      .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado."));
  }

  @Override
  public Page<AutorDto> findByNome(String nome, Pageable pagination) {
    return autorRepository
      .findByNomeContaining(nome, pagination)
      .map(AutorDto::new);
  }

  @Transactional
  @Override
  public AutorDto save(AutorDto autorDto) {
    var autor = new Autor();
    autor.setNome(autorDto.nome());
    return new AutorDto(autorRepository.save(autor));
  }

  @Transactional
  @Override
  public AutorDto update(UUID id, AutorDto autorDto) {
    var autor = autorRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado."));
    autor.setNome(autorDto.nome());
    
    return new AutorDto(autorRepository.save(autor));
  }

  @Transactional
  @Override
  public void deleteById(UUID id) {
    var autor = autorRepository
                .findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Autor não encontrado."));
    autorRepository.deleteById(id);
  }

}
