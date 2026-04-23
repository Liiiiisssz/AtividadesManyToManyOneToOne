package br.com.centroweg.onetomanytomany.playlistmusica.infra;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.centroweg.onetomanytomany.playlistmusica.app.playlist.PlaylistService;
import br.com.centroweg.onetomanytomany.playlistmusica.app.playlist.dto.PlaylistRequestDTO;
import br.com.centroweg.onetomanytomany.playlistmusica.app.playlist.dto.PlaylistResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/playlist")
@RequiredArgsConstructor
public class PlaylistController {
    private final PlaylistService service;

    @GetMapping
    private ResponseEntity<List<PlaylistResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    private ResponseEntity<PlaylistResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    private ResponseEntity<PlaylistResponseDTO> save(@RequestBody @Valid PlaylistRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }

    @PostMapping("/musica")
    private ResponseEntity<PlaylistResponseDTO> adicionarMusica(@RequestParam Long musicaId, @RequestParam Long playlistId){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.adicionarMusica(musicaId, playlistId));
    }

    @PutMapping("/{id}")
    private ResponseEntity<PlaylistResponseDTO> update(@RequestBody @Valid PlaylistRequestDTO dto, @PathVariable Long id){
        return ResponseEntity.ok(service.update(dto, id));
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
