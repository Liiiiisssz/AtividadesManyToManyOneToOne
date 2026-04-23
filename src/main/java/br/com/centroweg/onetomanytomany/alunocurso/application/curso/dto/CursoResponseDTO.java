package br.com.centroweg.onetomanytomany.alunocurso.application.curso.dto;

import java.util.List;

import br.com.centroweg.onetomanytomany.alunocurso.application.aluno.dto.AlunoCursoDTO;

public record CursoResponseDTO(
    Long id,
    String nome,
    List<AlunoCursoDTO> alunos
) {

}
