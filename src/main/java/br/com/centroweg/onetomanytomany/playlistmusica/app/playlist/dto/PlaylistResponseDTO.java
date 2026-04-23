package br.com.centroweg.onetomanytomany.playlistmusica.app.playlist.dto;

import java.util.List;

import br.com.centroweg.onetomanytomany.playlistmusica.app.musica.dto.MusicaResponseDTO;

public record PlaylistResponseDTO(
    Long id,
    String nome,
    List<MusicaResponseDTO> musicas
) {

}
