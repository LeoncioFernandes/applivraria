package com.atividade.pos.applivraria.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.atividade.pos.applivraria.model.EmprestimoExemplar;

public interface EmprestimoExemplarRepository extends JpaRepository<EmprestimoExemplar, UUID> {

}
