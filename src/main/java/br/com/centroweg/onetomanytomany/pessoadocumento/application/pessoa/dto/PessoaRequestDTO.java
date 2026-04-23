package br.com.centroweg.onetomanytomany.pessoadocumento.application.pessoa.dto;

import br.com.centroweg.onetomanytomany.pessoadocumento.application.documento.dto.DocumentoRequestDTO;

public record PessoaRequestDTO(
    String nome,
    DocumentoRequestDTO documento
) {

}
