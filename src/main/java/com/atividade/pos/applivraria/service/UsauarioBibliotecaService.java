package com.atividade.pos.applivraria.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.atividade.pos.applivraria.dto.UsuarioBibliotecaDto;

public interface UsauarioBibliotecaService {

  Page<UsuarioBibliotecaDto> findAll(Pageable pagination);
  UsuarioBibliotecaDto findById(UUID id);
  Page<UsuarioBibliotecaDto> findByNome(String nome, Pageable pagination);
  UsuarioBibliotecaDto save(UsuarioBibliotecaDto usuarioBibliotecaDto);
  UsuarioBibliotecaDto update(UUID id, UsuarioBibliotecaDto usuarioBibliotecaDto);
  void deleteById(UUID id);

}
