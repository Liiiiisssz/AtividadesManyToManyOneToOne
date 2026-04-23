package br.com.centroweg.onetomanytomany.alunocurso.application.aluno.dto;

import java.util.List;

import br.com.centroweg.onetomanytomany.alunocurso.application.curso.dto.CursoAlunoDTO;

public record AlunoResponseDTO(
    Long id,
    String nome,
    List<CursoAlunoDTO> cursos
) {

}
