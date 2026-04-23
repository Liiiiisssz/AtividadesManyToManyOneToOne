package br.com.centroweg.onetomanytomany.biblioteca.infra;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.centroweg.onetomanytomany.biblioteca.app.usuario.UsuarioService;
import br.com.centroweg.onetomanytomany.biblioteca.app.usuario.dto.UsuarioRequestDTO;
import br.com.centroweg.onetomanytomany.biblioteca.app.usuario.dto.UsuarioResponseDTO;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioService service;

    @GetMapping
    public ResponseEntity<List<UsuarioResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> save(@RequestBody UsuarioRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }

    @PostMapping("/{id}/emprestar/{livroId}")
    public ResponseEntity<UsuarioResponseDTO> emprestarLivro(@PathVariable Long id, @PathVariable Long livroId){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.emprestarLivro(id, livroId));
    }
}
