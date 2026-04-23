package br.com.centroweg.onetomanytomany.funcionarioendereco.application.endereco;

import java.util.List;

import org.springframework.stereotype.Component;

import br.com.centroweg.onetomanytomany.funcionarioendereco.application.endereco.dto.EnderecoRequestDTO;
import br.com.centroweg.onetomanytomany.funcionarioendereco.application.endereco.dto.EnderecoResponseDTO;
import br.com.centroweg.onetomanytomany.funcionarioendereco.domain.entities.Endereco;

@Component
public class EnderecoMapper {

    public Endereco toEntity(EnderecoRequestDTO dto){
        return Endereco.builder()
            .rua(dto.rua())
            .numero(dto.numero())
            .build();
    }

    public EnderecoResponseDTO toReponse(Endereco endereco){
        return new EnderecoResponseDTO(
            endereco.getId(), 
            endereco.getRua(), 
            endereco.getNumero());
    }

    public List<EnderecoResponseDTO> toResponseList(List<Endereco> enderecos){
        return enderecos.stream()
            .map(this::toReponse)
            .toList();
    }
}
