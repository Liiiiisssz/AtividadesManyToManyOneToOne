package br.com.centroweg.onetomanytomany.pessoadocumento.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.centroweg.onetomanytomany.pessoadocumento.domain.entities.Documento;

@Repository
public interface DocumentoRepository extends JpaRepository<Documento, Long> {
    boolean existsByNumero(Integer numero);
}
