package br.com.centroweg.onetomanytomany.funcionarioendereco.infra;

import java.util.List;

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
    public List<FuncionarioResponseDTO> findAll(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public FuncionarioResponseDTO findById(@PathVariable Long id){
        return service.findById(id);
    }

    @PostMapping
    public FuncionarioResponseDTO save(@RequestBody @Valid FuncionarioRequestDTO dto){
        return service.save(dto);
    }

    @PutMapping("/{id}")
    public FuncionarioResponseDTO update(@RequestBody @Valid FuncionarioRequestDTO dto, @PathVariable Long id){
        return service.update(dto, id);
    }
}
