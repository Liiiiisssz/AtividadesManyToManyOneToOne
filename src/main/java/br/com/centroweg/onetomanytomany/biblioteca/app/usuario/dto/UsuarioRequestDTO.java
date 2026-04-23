package br.com.centroweg.onetomanytomany.biblioteca.app.usuario.dto;

import br.com.centroweg.onetomanytomany.biblioteca.app.contato.dto.ContatoDTO;

public record UsuarioRequestDTO(
    String nome,
    ContatoDTO contato
) {

}
