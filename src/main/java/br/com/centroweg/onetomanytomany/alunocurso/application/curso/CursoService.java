package br.com.centroweg.onetomanytomany.alunocurso.application.curso;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.centroweg.onetomanytomany.alunocurso.application.curso.dto.CursoRequestDTO;
import br.com.centroweg.onetomanytomany.alunocurso.application.curso.dto.CursoResponseDTO;
import br.com.centroweg.onetomanytomany.alunocurso.domain.entities.Curso;
import br.com.centroweg.onetomanytomany.alunocurso.domain.repository.CursoRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CursoService {
    private final CursoRepository repository;
    private final CursoMapper mapper;

    public List<CursoResponseDTO> findAll(){
        return mapper.toResponseList(repository.findAll());
    }

    public CursoResponseDTO findById(Long id){
        return mapper.toResponse(repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Curso não existe")));
    }

    @Transactional
    public CursoResponseDTO save(CursoRequestDTO dto){
        if(repository.existsByNome(dto.nome())){
            throw new IllegalArgumentException("Curso já cadastrado");
        }
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }

    @Transactional
    public CursoResponseDTO update(CursoRequestDTO dto, Long id){
        Curso curso = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Curso não existe"));

        if(repository.existsByNome(dto.nome()) && !curso.getNome().equals(dto.nome())){
            throw new IllegalArgumentException("Curso já cadastrado");
        }
        curso.setNome(dto.nome());
        return mapper.toResponse(repository.save(curso));
    }

    @Transactional
    public void delete(Long id){
        Curso curso = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Curso não existe"));
        curso.getAlunos().forEach(aluno -> aluno.getCursos().remove(curso));
        curso.getAlunos().clear();
        repository.deleteById(id);
    }
}
