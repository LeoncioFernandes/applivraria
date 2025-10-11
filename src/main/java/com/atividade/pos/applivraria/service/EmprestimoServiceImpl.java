package com.atividade.pos.applivraria.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.atividade.pos.applivraria.dto.EmprestimoDto;
import com.atividade.pos.applivraria.enums.StatusLivro;
import com.atividade.pos.applivraria.exception.NotAvaliableException;
import com.atividade.pos.applivraria.exception.NotFoundException;
import com.atividade.pos.applivraria.model.Emprestimo;
import com.atividade.pos.applivraria.model.EmprestimoExemplar;
import com.atividade.pos.applivraria.model.ExemplarLivro;
import com.atividade.pos.applivraria.repository.EmprestimoExemplarRepository;
import com.atividade.pos.applivraria.repository.EmprestimoRepository;
import com.atividade.pos.applivraria.repository.ExemplarLivroRepository;
import com.atividade.pos.applivraria.repository.UsuarioBibliotecaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmprestimoServiceImpl implements EmprestimoService {
  
  private final EmprestimoRepository emprestimoRepository;
  private final UsuarioBibliotecaRepository usuarioRepository;
  private final ExemplarLivroRepository exemplarLivroRepository;
  private final EmprestimoExemplarRepository emprestimoExemplarRepository;
  
  @Override
	public Page<EmprestimoDto> findAll(Pageable pagination) {
		return emprestimoRepository.findAll(pagination).map(EmprestimoDto::fromEntity);
	}

	@Override
	public EmprestimoDto findById(UUID id) {
    return emprestimoRepository
      .findById(id)
      .map(EmprestimoDto::fromEntity)
      .orElseThrow(() -> new NotFoundException("Empréstimo não encontrado."));
	}

	@Override
	public Page<EmprestimoDto> findByDataEmprestimoInicioFim(
      LocalDateTime inicio,
      LocalDateTime fim,
			Pageable pagination) {
		return emprestimoRepository
      .findByDataHoraEmprestimoBetween(inicio, fim, pagination)
      .map(EmprestimoDto::fromEntity);
	}

  @Transactional
	@Override
	public EmprestimoDto save(EmprestimoDto emprestimoDto) {

    // Buscar Usuário
    var usuario = usuarioRepository
                  .findById(emprestimoDto.usuario_id())
                  .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

    var idsExemplares = emprestimoDto
      .exemplaresEmprestados()
      .stream()
      .map(a -> a.exemplarId())
      .toList();

    List<ExemplarLivro> exemplaresValidos = new ArrayList<>();

    for (UUID exemplarId : idsExemplares) {
        
      // Buscar ExemplarLivro
      ExemplarLivro exemplar = exemplarLivroRepository
        .findById(exemplarId)
        .orElseThrow(() -> new NotFoundException("Exemplar não encontrado"));

      // Verificar disponibilidade
      if (exemplar.getStatusLivro() != StatusLivro.DISPONIVEL) {
          throw new NotAvaliableException("Exemplar " + exemplarId + " não está disponível para empréstimo");
      }

      exemplaresValidos.add(exemplar);
    }

    // Se nenhum exemplar for válido, cancelar requisição
    if (exemplaresValidos.isEmpty()) {
      throw new NotAvaliableException("Nenhum exemplar válido encontrado para empréstimo");
    }


		var emprestimo = new Emprestimo();
    emprestimo.setDataHoraEmprestimo(LocalDateTime.now());
    emprestimo.setDataHoraDevolucao(LocalDateTime.now().plusDays(30));
    emprestimo.setStatusEmprestimo(emprestimoDto.statusEmprestimo());
    emprestimo.setUsuario(usuario);

    // Salva o Empréstimo
    emprestimoRepository.save(emprestimo);
    
    for (ExemplarLivro exemplar : exemplaresValidos) {
      exemplar.setStatusLivro(StatusLivro.EMPRESTADO);
      exemplarLivroRepository.save(exemplar);

      EmprestimoExemplar emprestimoExemplar = new EmprestimoExemplar();
      emprestimoExemplar.setEmprestimo(emprestimo);
      emprestimoExemplar.setExemplar(exemplar);
      emprestimoExemplar.setDataHoraEmprestimo(LocalDateTime.now());
      emprestimoExemplar.setDataHoraDevolucao(LocalDateTime.now().plusDays(30));

      // Salva o Empréstimo do Exemplar
      emprestimoExemplarRepository.save(emprestimoExemplar);
    }

    return EmprestimoDto.fromEntity(emprestimo);
	}

  @Transactional
	@Override
	public EmprestimoDto update(UUID id, EmprestimoDto emprestimoDto) {

    var emprestimo = emprestimoRepository
                    .findById(id)
                    .orElseThrow(() -> new NotFoundException("Empréstimo não encontrado"));

    // Buscar Usuário
    var usuario = usuarioRepository
                  .findById(emprestimoDto.usuario_id())
                  .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

    var idsExemplares = emprestimoDto
      .exemplaresEmprestados()
      .stream()
      .map(a -> a.exemplarId())
      .toList();

    List<ExemplarLivro> exemplaresValidos = new ArrayList<>();

    for (UUID exemplarId : idsExemplares) {
        
      // Buscar ExemplarLivro
      ExemplarLivro exemplar = exemplarLivroRepository
        .findById(exemplarId)
        .orElseThrow(() -> new NotFoundException("Exemplar não encontrado"));

      // Verificar disponibilidade
      if (exemplar.getStatusLivro() != StatusLivro.DISPONIVEL) {
          throw new NotAvaliableException("Exemplar " + exemplarId + " não está disponível para empréstimo");
      }

      exemplaresValidos.add(exemplar);
    }

    // Se nenhum exemplar for válido, cancelar requisição
    if (exemplaresValidos.isEmpty()) {
      throw new NotAvaliableException("Nenhum exemplar válido encontrado para empréstimo");
    }

    emprestimo.setDataHoraEmprestimo(LocalDateTime.now());
    emprestimo.setDataHoraDevolucao(LocalDateTime.now().plusDays(30));
    emprestimo.setStatusEmprestimo(emprestimoDto.statusEmprestimo());
    emprestimo.setUsuario(usuario);

    // Salva o Empréstimo
    emprestimoRepository.save(emprestimo);
    
    for (ExemplarLivro exemplar : exemplaresValidos) {
      exemplar.setStatusLivro(StatusLivro.EMPRESTADO);
      exemplarLivroRepository.save(exemplar);

      EmprestimoExemplar emprestimoExemplar = new EmprestimoExemplar();
      emprestimoExemplar.setEmprestimo(emprestimo);
      emprestimoExemplar.setExemplar(exemplar);
      emprestimoExemplar.setDataHoraEmprestimo(LocalDateTime.now());
      emprestimoExemplar.setDataHoraDevolucao(LocalDateTime.now().plusDays(30));

      // Salva o Empréstimo do Exemplar
      emprestimoExemplarRepository.save(emprestimoExemplar);
    }

    return EmprestimoDto.fromEntity(emprestimo);

	}

  @Transactional
	@Override
	public void deleteById(UUID id) {
		var emprestimo = emprestimoRepository
                    .findById(id)
                    .orElseThrow(() -> new NotFoundException("Emprestimo não encontrado"));
    emprestimoRepository.deleteById(id);
	}

}
