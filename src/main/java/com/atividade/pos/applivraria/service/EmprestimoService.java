package com.atividade.pos.applivraria.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.atividade.pos.applivraria.dto.EmprestimoDto;

public interface EmprestimoService {

  Page<EmprestimoDto> findAll(Pageable pagination);
  EmprestimoDto findById(UUID id);
  Page<EmprestimoDto> findByDataEmprestimoInicioFim(LocalDateTime inicio, LocalDateTime fim, Pageable pagination);
  EmprestimoDto save(EmprestimoDto emprestimoDto);
  EmprestimoDto update(UUID id, EmprestimoDto emprestimoDto);
  void deleteById(UUID id);
  
}
