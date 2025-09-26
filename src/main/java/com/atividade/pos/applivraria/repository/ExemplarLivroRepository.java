package com.atividade.pos.applivraria.repository;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.atividade.pos.applivraria.enums.StatusLivro;
import com.atividade.pos.applivraria.model.ExemplarLivro;

public interface ExemplarLivroRepository extends JpaRepository<ExemplarLivro, UUID> {

  Long countByLivroId(UUID livroId);
  Long countByLivroIdAndStatusLivro(UUID livroId, StatusLivro statusLivro);
  Page<ExemplarLivro> findByLivroTituloContaining(String titulo, Pageable pagination);

}
