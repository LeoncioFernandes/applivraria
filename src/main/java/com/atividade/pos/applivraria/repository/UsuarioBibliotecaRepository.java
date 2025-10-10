package com.atividade.pos.applivraria.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.atividade.pos.applivraria.model.UsuarioBiblioteca;

public interface UsuarioBibliotecaRepository extends JpaRepository<UsuarioBiblioteca, UUID> {

  Page<UsuarioBiblioteca> findByNomeContaining(String nome, Pageable pagination);

}
