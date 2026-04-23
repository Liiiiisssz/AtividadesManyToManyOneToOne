package br.com.centroweg.onetomanytomany.biblioteca.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.centroweg.onetomanytomany.biblioteca.domain.entities.Livro;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
   
}
