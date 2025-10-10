package com.atividade.pos.applivraria.repository;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.atividade.pos.applivraria.model.Emprestimo;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, UUID> {

  Page<Emprestimo> findByDataHoraEmprestimoBetween(LocalDateTime inicio, LocalDateTime fim, Pageable pagination);

}
