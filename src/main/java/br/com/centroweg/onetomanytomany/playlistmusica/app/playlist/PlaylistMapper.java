package br.com.centroweg.onetomanytomany.playlistmusica.app.playlist;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import br.com.centroweg.onetomanytomany.playlistmusica.app.musica.MusicaMapper;
import br.com.centroweg.onetomanytomany.playlistmusica.app.playlist.dto.PlaylistRequestDTO;
import br.com.centroweg.onetomanytomany.playlistmusica.app.playlist.dto.PlaylistResponseDTO;
import br.com.centroweg.onetomanytomany.playlistmusica.domain.entities.Playlist;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PlaylistMapper {
    private final MusicaMapper musicaMapper;

    public Playlist toEntity(PlaylistRequestDTO dto){
        return Playlist.builder()
            .nome(dto.nome())
            .build();
    }

    public PlaylistResponseDTO toResponse(Playlist playlist){
        return new PlaylistResponseDTO(
            playlist.getId(),
            playlist.getNome(),
            Optional.ofNullable(playlist.getMusicas())
                .orElse(List.of())
                .stream()
                .map(musicaMapper::toResponse)
                .toList()
        );
    }

    public List<PlaylistResponseDTO> toResponseList(List<Playlist> playlists){
        return playlists.stream()
            .map(this::toResponse)
            .toList();
    }
}
