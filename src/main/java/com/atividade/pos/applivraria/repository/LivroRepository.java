package com.atividade.pos.applivraria.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.atividade.pos.applivraria.model.Livro;

@Repository
public interface LivroRepository extends JpaRepository<Livro, UUID> {

  Page<Livro> findByTituloContaining(String titulo, Pageable pagination);

}
