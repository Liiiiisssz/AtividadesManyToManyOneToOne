package br.com.centroweg.onetomanytomany.pessoadocumento.infra;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.centroweg.onetomanytomany.pessoadocumento.application.pessoa.PessoaService;
import br.com.centroweg.onetomanytomany.pessoadocumento.application.pessoa.dto.PessoaRequestDTO;
import br.com.centroweg.onetomanytomany.pessoadocumento.application.pessoa.dto.PessoaResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/pessoa")
@RequiredArgsConstructor
public class PessoaController {
    private final PessoaService service;

    @GetMapping
    public ResponseEntity<List<PessoaResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PessoaResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<PessoaResponseDTO> save(@RequestBody @Valid PessoaRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }
}
