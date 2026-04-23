package br.com.centroweg.onetomanytomany.pessoadocumento.application.pessoa.dto;

import br.com.centroweg.onetomanytomany.pessoadocumento.application.documento.dto.DocumentoResponseDTO;

public record PessoaResponseDTO(
    Long id,
    String nome,
    DocumentoResponseDTO documento
) {

}
