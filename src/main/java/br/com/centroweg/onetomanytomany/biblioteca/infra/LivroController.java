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

import br.com.centroweg.onetomanytomany.biblioteca.app.livro.LivroService;
import br.com.centroweg.onetomanytomany.biblioteca.app.livro.dto.LivroRequestDTO;
import br.com.centroweg.onetomanytomany.biblioteca.app.livro.dto.LivroResponseDTO;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/livro")
@RequiredArgsConstructor
public class LivroController {
    private final LivroService service;

    @GetMapping
    public ResponseEntity<List<LivroResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<LivroResponseDTO> save(@RequestBody LivroRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }
}
