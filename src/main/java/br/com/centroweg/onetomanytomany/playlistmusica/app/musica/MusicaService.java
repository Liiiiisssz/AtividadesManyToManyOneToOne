package br.com.centroweg.onetomanytomany.playlistmusica.app.musica;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.centroweg.onetomanytomany.playlistmusica.app.musica.dto.MusicaRequestDTO;
import br.com.centroweg.onetomanytomany.playlistmusica.app.musica.dto.MusicaResponseDTO;
import br.com.centroweg.onetomanytomany.playlistmusica.domain.entities.Musica;
import br.com.centroweg.onetomanytomany.playlistmusica.domain.entities.Playlist;
import br.com.centroweg.onetomanytomany.playlistmusica.domain.repository.MusicaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MusicaService {
    private final MusicaRepository repository;
    private final MusicaMapper mapper;

    public List<MusicaResponseDTO> findAll(){
        return mapper.toResponseList(repository.findAll());
    }

    public MusicaResponseDTO findById(Long id){
        return mapper.toResponse(repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Musica não existe")));
    }

    public MusicaResponseDTO save(MusicaRequestDTO dto){
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }

    public MusicaResponseDTO update(MusicaRequestDTO dto, Long id){
        Musica musica = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Musica não existe"));
        musica.setNome(dto.nome());
        musica.setArtista(dto.artista());
        return mapper.toResponse(repository.save(musica));
    }

    public void delete(Long id){
        Musica musica = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Musica não existe"));
        for(Playlist playlist : musica.getPlaylists()){
            playlist.getMusicas().remove(musica);
        }
        musica.getPlaylists().clear();
        repository.delete(musica);
    }
}
