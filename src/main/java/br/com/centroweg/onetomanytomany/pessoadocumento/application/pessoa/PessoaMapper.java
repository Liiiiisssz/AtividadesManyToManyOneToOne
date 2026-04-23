package br.com.centroweg.onetomanytomany.pessoadocumento.application.pessoa;

import java.util.List;

import org.springframework.stereotype.Component;

import br.com.centroweg.onetomanytomany.pessoadocumento.application.documento.DocumentoMapper;
import br.com.centroweg.onetomanytomany.pessoadocumento.application.pessoa.dto.PessoaRequestDTO;
import br.com.centroweg.onetomanytomany.pessoadocumento.application.pessoa.dto.PessoaResponseDTO;
import br.com.centroweg.onetomanytomany.pessoadocumento.domain.entities.Pessoa;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class PessoaMapper {
    private final DocumentoMapper docMapper;

    public Pessoa toEntity(PessoaRequestDTO dto){
        return Pessoa.builder()
            .nome(dto.nome())
            .documento(docMapper.toEntity(dto.documento()))
            .build();
    }

    public PessoaResponseDTO toResponse(Pessoa pessoa){
        return new PessoaResponseDTO(
            pessoa.getId(), 
            pessoa.getNome(), 
            docMapper.toReponse(pessoa.getDocumento())
        );
    }

    public List<PessoaResponseDTO> toResponseList(List<Pessoa> pessoas){
        return pessoas.stream()
            .map(this::toResponse)
            .toList();
    }
}
