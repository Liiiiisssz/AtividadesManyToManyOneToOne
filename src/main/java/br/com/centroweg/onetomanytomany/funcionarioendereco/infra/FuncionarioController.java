package br.com.centroweg.onetomanytomany.funcionarioendereco.infra;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.centroweg.onetomanytomany.funcionarioendereco.application.funcionario.FuncionarioService;
import br.com.centroweg.onetomanytomany.funcionarioendereco.application.funcionario.dto.FuncionarioRequestDTO;
import br.com.centroweg.onetomanytomany.funcionarioendereco.application.funcionario.dto.FuncionarioResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/funcionario")
@RequiredArgsConstructor
public class FuncionarioController {
    private final FuncionarioService service;

    @GetMapping
    public ResponseEntity<List<FuncionarioResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<FuncionarioResponseDTO> save(@RequestBody @Valid FuncionarioRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FuncionarioResponseDTO> update(@RequestBody @Valid FuncionarioRequestDTO dto, @PathVariable Long id){
        return ResponseEntity.ok(service.update(dto, id));
    }
}
