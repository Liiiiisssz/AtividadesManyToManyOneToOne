package br.com.centroweg.onetomanytomany.alunocurso.infra;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.centroweg.onetomanytomany.alunocurso.application.aluno.AlunoService;
import br.com.centroweg.onetomanytomany.alunocurso.application.aluno.dto.AlunoRequestDTO;
import br.com.centroweg.onetomanytomany.alunocurso.application.aluno.dto.AlunoResponseDTO;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/aluno")
@RequiredArgsConstructor
public class AlunoController {
    private final AlunoService service;

    @GetMapping
    public ResponseEntity<List<AlunoResponseDTO>> findAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlunoResponseDTO> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<AlunoResponseDTO> save(@RequestBody AlunoRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.save(dto));
    }

    @PostMapping("/matricula")
    public ResponseEntity<AlunoResponseDTO> matricular(@RequestParam Long alunoId, @RequestParam Long cursoId){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(service.matricular(alunoId, cursoId));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<AlunoResponseDTO> atualizarNome(
        @PathVariable Long id,
        @RequestParam(required = false) String nome
    ){
        return ResponseEntity.ok(service.update(nome, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
