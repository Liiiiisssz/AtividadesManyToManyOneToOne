package br.com.centroweg.onetomanytomany.playlistmusica.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.centroweg.onetomanytomany.playlistmusica.domain.entities.Musica;

@Repository
public interface MusicaRepository extends JpaRepository<Musica, Long> {

}
