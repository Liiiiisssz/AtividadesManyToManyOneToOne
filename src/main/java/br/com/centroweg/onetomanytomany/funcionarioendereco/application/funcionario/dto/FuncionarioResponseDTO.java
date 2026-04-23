package br.com.centroweg.onetomanytomany.funcionarioendereco.application.funcionario.dto;

import br.com.centroweg.onetomanytomany.funcionarioendereco.application.endereco.dto.EnderecoResponseDTO;

public record FuncionarioResponseDTO(
    Long id,
    String nome,
    EnderecoResponseDTO endereco
) {

}
