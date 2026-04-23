package br.com.centroweg.onetomanytomany.playlistmusica.app.playlist;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.centroweg.onetomanytomany.playlistmusica.app.playlist.dto.PlaylistRequestDTO;
import br.com.centroweg.onetomanytomany.playlistmusica.app.playlist.dto.PlaylistResponseDTO;
import br.com.centroweg.onetomanytomany.playlistmusica.domain.entities.Musica;
import br.com.centroweg.onetomanytomany.playlistmusica.domain.entities.Playlist;
import br.com.centroweg.onetomanytomany.playlistmusica.domain.repository.MusicaRepository;
import br.com.centroweg.onetomanytomany.playlistmusica.domain.repository.PlaylistRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlaylistService {
    private final PlaylistRepository repository;
    private final MusicaRepository musicaRepository;
    private final PlaylistMapper mapper;

    public List<PlaylistResponseDTO> findAll(){
        return mapper.toResponseList(repository.findAll());
    }

    public PlaylistResponseDTO findById(Long id){
        return mapper.toResponse(repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Playlist não existe")));
    }

    public PlaylistResponseDTO save(PlaylistRequestDTO dto){
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }

    public PlaylistResponseDTO adicionarMusica(Long idMusica, Long idPlaylist){
        Playlist playlist = repository.findById(idPlaylist)
            .orElseThrow(() -> new EntityNotFoundException("Playlist não existe"));
        Musica musica = musicaRepository.findById(idMusica)
            .orElseThrow(() -> new EntityNotFoundException("Musica não existe"));

        playlist.getMusicas().add(musica);
        musica.getPlaylists().add(playlist);
        return mapper.toResponse(repository.save(playlist));
    }

    public PlaylistResponseDTO update(PlaylistRequestDTO dto, Long id){
        Playlist playlist = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Playlist não existe"));
        playlist.setNome(dto.nome());
        return mapper.toResponse(repository.save(playlist));
    }

    public void delete(Long id){
        Playlist playlist = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Playlist não existe"));
        for(Musica musica : playlist.getMusicas()){
            musica.getPlaylists().remove(playlist);
        }
        playlist.getMusicas().clear();
        repository.deleteById(id);
    }
}
