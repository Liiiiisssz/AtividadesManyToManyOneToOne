package br.com.centroweg.onetomanytomany.playlistmusica.app.musica;

import java.util.List;

import org.springframework.stereotype.Component;

import br.com.centroweg.onetomanytomany.playlistmusica.app.musica.dto.MusicaRequestDTO;
import br.com.centroweg.onetomanytomany.playlistmusica.app.musica.dto.MusicaResponseDTO;
import br.com.centroweg.onetomanytomany.playlistmusica.domain.entities.Musica;

@Component
public class MusicaMapper {

    public Musica toEntity(MusicaRequestDTO dto){
        return Musica.builder()
            .nome(dto.nome())
            .artista(dto.artista())
            .build();
    }

    public MusicaResponseDTO toResponse(Musica musica){
        return new MusicaResponseDTO(
            musica.getId(),
            musica.getNome(),
            musica.getArtista()
        );
    }

    public List<MusicaResponseDTO> toResponseList(List<Musica> musicas){
        return musicas.stream()
            .map(this::toResponse)
            .toList();
    }
}
