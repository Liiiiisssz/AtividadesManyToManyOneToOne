package br.com.centroweg.onetomanytomany.playlistmusica.app.musica.dto;

import jakarta.validation.constraints.NotBlank;

public record MusicaRequestDTO(
    @NotBlank(message = "O nome deve ser preenchido")
    String nome,

    @NotBlank(message = "O artista deve ser preenchido")
    String artista
) {

}
