package br.com.centroweg.onetomanytomany.funcionarioendereco.application.endereco.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EnderecoRequestDTO(
    @NotBlank(message = "A rua deve ser preenchida")
    String rua,

    @NotNull(message = "O numero deve ser preenchido")
    Integer numero
) {

}
