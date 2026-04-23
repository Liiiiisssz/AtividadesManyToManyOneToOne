package br.com.centroweg.onetomanytomany.pessoadocumento.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.centroweg.onetomanytomany.pessoadocumento.domain.entities.Pessoa;

@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

}
