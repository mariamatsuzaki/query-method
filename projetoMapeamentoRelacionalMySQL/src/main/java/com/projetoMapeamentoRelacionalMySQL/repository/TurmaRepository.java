package com.projetoMapeamentoRelacionalMySQL.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projetoMapeamentoRelacionalMySQL.entity.Turma;

public interface TurmaRepository extends JpaRepository <Turma, Long> {

}
