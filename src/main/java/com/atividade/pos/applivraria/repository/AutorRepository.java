package com.atividade.pos.applivraria.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.atividade.pos.applivraria.model.Autor;

public interface AutorRepository extends JpaRepository<Autor, UUID> {

  Page<Autor> findByNomeContaining(String nome, Pageable pagination);

}
