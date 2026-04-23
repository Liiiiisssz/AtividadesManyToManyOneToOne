package br.com.centroweg.onetomanytomany.biblioteca.domain.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.centroweg.onetomanytomany.biblioteca.domain.entities.Usuario;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    @Query("""
            SELECT u 
            FROM Usuario u 
            JOIN FETCH u.contato 
            LEFT JOIN FETCH u.livrosEmprestados 
            WHERE u.id = :id
    """)
    Optional<Usuario> findByIdWithDetails(@Param("id") Long id);
}
