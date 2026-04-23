package br.com.centroweg.onetomanytomany.alunocurso.application.curso;

import org.springframework.stereotype.Component;

import br.com.centroweg.onetomanytomany.alunocurso.application.curso.dto.CursoRequestDTO;
import br.com.centroweg.onetomanytomany.alunocurso.application.curso.dto.CursoResponseDTO;
import br.com.centroweg.onetomanytomany.alunocurso.domain.entities.Curso;

@Component
public class CursoMapper {
    
    public Curso toEntity(CursoRequestDTO dto){
        return Curso.builder()
            .nome(dto.nome())
            .build();
    }

    public CursoResponseDTO toResponse(Curso curso){
        return new CursoResponseDTO(
            curso.getId(), 
            curso.getNome());
    }
}
