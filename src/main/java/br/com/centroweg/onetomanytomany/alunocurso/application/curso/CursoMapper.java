package br.com.centroweg.onetomanytomany.alunocurso.application.curso;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import br.com.centroweg.onetomanytomany.alunocurso.application.aluno.dto.AlunoCursoDTO;
import br.com.centroweg.onetomanytomany.alunocurso.application.curso.dto.CursoRequestDTO;
import br.com.centroweg.onetomanytomany.alunocurso.application.curso.dto.CursoResponseDTO;
import br.com.centroweg.onetomanytomany.alunocurso.domain.entities.Aluno;
import br.com.centroweg.onetomanytomany.alunocurso.domain.entities.Curso;

@Component
public class CursoMapper {
    
    public Curso toEntity(CursoRequestDTO dto){
        return Curso.builder()
            .nome(dto.nome())
            .alunos(new ArrayList<>())
            .build();
    }

    public CursoResponseDTO toResponse(Curso curso){
        return new CursoResponseDTO(
            curso.getId(), 
            curso.getNome(),
            Optional.ofNullable(curso.getAlunos())
                .orElse(List.of())
                .stream()
                .map(this::toAlunoCursoDTO)
                .toList()
        );
    }

    public AlunoCursoDTO toAlunoCursoDTO(Aluno aluno){
        return new AlunoCursoDTO(
            aluno.getId(),
            aluno.getNome()
        );
    }

    public List<CursoResponseDTO> toResponseList(List<Curso> cursos){
        return cursos.stream()
            .map(this::toResponse)
            .toList();
    }
}
