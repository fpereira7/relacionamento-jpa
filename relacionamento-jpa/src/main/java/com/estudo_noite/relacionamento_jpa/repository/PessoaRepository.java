package com.estudo_noite.relacionamento_jpa.repository;

import com.estudo_noite.relacionamento_jpa.domain.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {
}
