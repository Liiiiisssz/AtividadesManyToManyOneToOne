package br.com.centroweg.onetomanytomany.funcionarioendereco.application.funcionario;

import java.util.List;

import org.springframework.stereotype.Component;

import br.com.centroweg.onetomanytomany.funcionarioendereco.application.endereco.EnderecoMapper;
import br.com.centroweg.onetomanytomany.funcionarioendereco.application.funcionario.dto.FuncionarioRequestDTO;
import br.com.centroweg.onetomanytomany.funcionarioendereco.application.funcionario.dto.FuncionarioResponseDTO;
import br.com.centroweg.onetomanytomany.funcionarioendereco.domain.entities.Funcionario;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class FuncionarioMapper {
    private final EnderecoMapper enderecoMapper;

    public Funcionario toEntity(FuncionarioRequestDTO dto){
        return Funcionario.builder()
            .nome(dto.nome())
            .endereco(enderecoMapper.toEntity(dto.endereco()))
            .build();
    }

    public FuncionarioResponseDTO toResponse(Funcionario funcionario){
        return new FuncionarioResponseDTO(
            funcionario.getId(),
            funcionario.getNome(), 
            enderecoMapper.toReponse(funcionario.getEndereco()));
    }

    public List<FuncionarioResponseDTO> toResponseList(List<Funcionario> funcionarios){
        return funcionarios.stream()
            .map(this::toResponse)
            .toList();
    }
}
