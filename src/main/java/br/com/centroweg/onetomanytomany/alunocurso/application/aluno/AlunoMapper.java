package br.com.centroweg.onetomanytomany.alunocurso.application.aluno;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import br.com.centroweg.onetomanytomany.alunocurso.application.aluno.dto.AlunoRequestDTO;
import br.com.centroweg.onetomanytomany.alunocurso.application.aluno.dto.AlunoResponseDTO;
import br.com.centroweg.onetomanytomany.alunocurso.application.curso.dto.CursoAlunoDTO;
import br.com.centroweg.onetomanytomany.alunocurso.domain.entities.Aluno;
import br.com.centroweg.onetomanytomany.alunocurso.domain.entities.Curso;

@Component
public class AlunoMapper {

    public Aluno toEntity(AlunoRequestDTO dto){
        return Aluno.builder()
            .nome(dto.nome())
            .cursos(new ArrayList<>())
            .build();
    }

    public AlunoResponseDTO toResponse(Aluno aluno){
        return new AlunoResponseDTO(
            aluno.getId(), 
            aluno.getNome(), 
            Optional.ofNullable(aluno.getCursos())
                .orElse(List.of())
                .stream()
                .map(this::toCursoAlunoDTO)
                .toList()
            );
    }

    public CursoAlunoDTO toCursoAlunoDTO(Curso curso){
        return new CursoAlunoDTO(
            curso.getId(),
            curso.getNome()
        );
    }

    public List<AlunoResponseDTO> toResponseList(List<Aluno> alunos){
        return alunos.stream()
            .map(this::toResponse)
            .toList();
    }
}
