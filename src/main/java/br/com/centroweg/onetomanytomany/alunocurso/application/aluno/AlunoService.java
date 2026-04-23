package br.com.centroweg.onetomanytomany.alunocurso.application.aluno;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.centroweg.onetomanytomany.alunocurso.application.aluno.dto.AlunoRequestDTO;
import br.com.centroweg.onetomanytomany.alunocurso.application.aluno.dto.AlunoResponseDTO;
import br.com.centroweg.onetomanytomany.alunocurso.domain.entities.Aluno;
import br.com.centroweg.onetomanytomany.alunocurso.domain.entities.Curso;
import br.com.centroweg.onetomanytomany.alunocurso.domain.repository.AlunoRepository;
import br.com.centroweg.onetomanytomany.alunocurso.domain.repository.CursoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlunoService {
    private final AlunoRepository repository;
    private final CursoRepository cursoRepository;
    private final AlunoMapper mapper;

    public List<AlunoResponseDTO> findAll(){
        return mapper.toResponseList(repository.findAll());
    }

    public AlunoResponseDTO findById(Long id){
        return mapper.toResponse(repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Aluno não existe")));
    }

    @Transactional
    public AlunoResponseDTO save(AlunoRequestDTO dto){
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }

    @Transactional
    public AlunoResponseDTO matricular(Long alunoId, Long cursoId){
        Aluno aluno = repository.findById(alunoId)
            .orElseThrow(() -> new EntityNotFoundException("Aluno não existe"));
        Curso curso = cursoRepository.findById(cursoId)
            .orElseThrow(() -> new EntityNotFoundException("Curso não existe"));

        if(aluno.getCursos().contains(curso)){
            throw new IllegalArgumentException("Aluno já matriculado nesse curso");
        }
        aluno.getCursos().add(curso);
        curso.getAlunos().add(aluno);
        return mapper.toResponse(repository.save(aluno));
    }

    @Transactional
    public AlunoResponseDTO update(String nome, Long id){
        Aluno aluno = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Aluno não existe"));
        aluno.setNome(nome);
        return mapper.toResponse(repository.save(aluno));
    }

    @Transactional
    public void delete(Long id){
        Aluno aluno = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Aluno não existe"));
        aluno.getCursos().forEach(curso ->
            curso.getAlunos().remove(aluno)
        );
        aluno.getCursos().clear();
        repository.delete(aluno);
    }
}
