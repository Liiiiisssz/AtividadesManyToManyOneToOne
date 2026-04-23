package br.com.centroweg.onetomanytomany.playlistmusica.app.playlist.dto;

import jakarta.validation.constraints.NotBlank;

public record PlaylistRequestDTO(
    @NotBlank(message = "O nome deve ser preenchido")
    String nome
) {

}
