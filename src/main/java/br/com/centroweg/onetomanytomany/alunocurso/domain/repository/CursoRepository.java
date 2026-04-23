package br.com.centroweg.onetomanytomany.alunocurso.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.centroweg.onetomanytomany.alunocurso.domain.entities.Curso;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    boolean existsByNome(String nome);
} 
