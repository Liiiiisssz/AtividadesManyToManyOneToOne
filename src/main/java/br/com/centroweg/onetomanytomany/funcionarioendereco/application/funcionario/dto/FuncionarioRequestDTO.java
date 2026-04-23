package br.com.centroweg.onetomanytomany.funcionarioendereco.application.funcionario.dto;

import br.com.centroweg.onetomanytomany.funcionarioendereco.application.endereco.dto.EnderecoRequestDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public record FuncionarioRequestDTO(
    @NotBlank(message = "O nome deve ser preenchido")
    String nome,

    @Valid
    EnderecoRequestDTO endereco
) {

}
