package br.com.centroweg.onetomanytomany.biblioteca.app.usuario.dto;

import java.util.List;

import br.com.centroweg.onetomanytomany.biblioteca.app.contato.dto.ContatoDTO;
import br.com.centroweg.onetomanytomany.biblioteca.app.livro.dto.LivroResponseDTO;

public record UsuarioResponseDTO(
    Long id,
    String nome,
    ContatoDTO contato,
    List<LivroResponseDTO> livros
) {

}
