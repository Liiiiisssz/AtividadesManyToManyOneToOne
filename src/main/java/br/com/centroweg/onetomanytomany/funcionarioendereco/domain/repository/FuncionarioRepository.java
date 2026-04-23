package br.com.centroweg.onetomanytomany.funcionarioendereco.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.centroweg.onetomanytomany.funcionarioendereco.domain.entities.Funcionario;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

}
