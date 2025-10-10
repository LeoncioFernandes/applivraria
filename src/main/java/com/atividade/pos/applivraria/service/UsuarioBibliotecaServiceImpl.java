package com.atividade.pos.applivraria.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.atividade.pos.applivraria.dto.UsuarioBibliotecaDto;
import com.atividade.pos.applivraria.model.UsuarioBiblioteca;
import com.atividade.pos.applivraria.repository.UsuarioBibliotecaRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioBibliotecaServiceImpl implements UsauarioBibliotecaService {

  private final UsuarioBibliotecaRepository usuarioBibliotecaRepository;

  @Override
  public Page<UsuarioBibliotecaDto> findAll(Pageable pagination) {
    return usuarioBibliotecaRepository.findAll(pagination).map(UsuarioBibliotecaDto::new);
  }

  @Override
  public UsuarioBibliotecaDto findById(UUID id) {
    return usuarioBibliotecaRepository
      .findById(id)
      .map(UsuarioBibliotecaDto::new)
      .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado."));
  }

  @Override
  public Page<UsuarioBibliotecaDto> findByNome(String nome, Pageable pagination) {
    return usuarioBibliotecaRepository
      .findByNomeContaining(nome, pagination)
      .map(UsuarioBibliotecaDto::new);
  }

  @Transactional
  @Override
  public UsuarioBibliotecaDto save(UsuarioBibliotecaDto usuarioBibliotecaDto) {
    var usuarioBiblioteca = UsuarioBiblioteca.fromDto(usuarioBibliotecaDto);
    return new UsuarioBibliotecaDto(usuarioBibliotecaRepository.save(usuarioBiblioteca));
  }

  @Transactional
  @Override
  public UsuarioBibliotecaDto update(UUID id, UsuarioBibliotecaDto usuarioBibliotecaDto) {
    var usuarioBiblioteca = usuarioBibliotecaRepository
                            .findById(id)
                            .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
  
    usuarioBiblioteca.setNome(usuarioBibliotecaDto.nome());
    usuarioBiblioteca.setEmail(usuarioBibliotecaDto.email());
    usuarioBiblioteca.setCpf(usuarioBibliotecaDto.cpf());

    return new UsuarioBibliotecaDto(usuarioBibliotecaRepository.save(usuarioBiblioteca));
  }

  @Transactional
  @Override
  public void deleteById(UUID id) {
    var usuarioBiblioteca = usuarioBibliotecaRepository
                            .findById(id)
                            .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado"));
  
    usuarioBibliotecaRepository.deleteById(id);
  }

  
}
