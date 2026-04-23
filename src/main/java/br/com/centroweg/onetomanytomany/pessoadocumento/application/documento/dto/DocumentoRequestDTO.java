package br.com.centroweg.onetomanytomany.pessoadocumento.application.documento.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record DocumentoRequestDTO(
    @NotEmpty(message = "O número deve estar preenchido")
    Integer numero,
    
    @NotBlank(message = "O tipo deve estar preenchido")
    String tipo
) {

}
