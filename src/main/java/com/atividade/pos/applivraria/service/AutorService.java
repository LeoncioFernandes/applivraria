package com.atividade.pos.applivraria.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.atividade.pos.applivraria.dto.AutorDto;

public interface AutorService {

  Page<AutorDto> findAll(Pageable pagination);
  AutorDto findById(UUID id);
  Page<AutorDto> findByNome(String nome, Pageable pagination);
  AutorDto save(AutorDto autorDto);
  AutorDto update(UUID id, AutorDto autorDto);
  void deleteById(UUID id);
  
}
