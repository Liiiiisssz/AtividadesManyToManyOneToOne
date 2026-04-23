package br.com.centroweg.onetomanytomany.funcionarioendereco.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.centroweg.onetomanytomany.funcionarioendereco.domain.entities.Endereco;

@Repository
public interface EnderecoRepository extends JpaRepository<Endereco, Long> {

}
