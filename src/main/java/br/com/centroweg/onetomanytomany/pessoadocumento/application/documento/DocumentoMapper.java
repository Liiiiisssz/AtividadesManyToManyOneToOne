package br.com.centroweg.onetomanytomany.pessoadocumento.application.documento;

import java.util.List;

import org.springframework.stereotype.Component;

import br.com.centroweg.onetomanytomany.pessoadocumento.application.documento.dto.DocumentoRequestDTO;
import br.com.centroweg.onetomanytomany.pessoadocumento.application.documento.dto.DocumentoResponseDTO;
import br.com.centroweg.onetomanytomany.pessoadocumento.domain.entities.Documento;

@Component
public class DocumentoMapper {

    public Documento toEntity(DocumentoRequestDTO dto){
        return Documento.builder()
            .numero(dto.numero())
            .tipo(dto.tipo())    
            .build();
    }

    public DocumentoResponseDTO toReponse(Documento documento){
        return new DocumentoResponseDTO(
            documento.getId(),
            documento.getNumero(),
            documento.getTipo()
        );
    }

    public List<DocumentoResponseDTO> toResponseList(List<Documento> documentos){
        return documentos.stream()
            .map(this::toReponse)
            .toList();
    }
}
