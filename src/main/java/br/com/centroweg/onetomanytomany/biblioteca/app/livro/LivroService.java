package br.com.centroweg.onetomanytomany.biblioteca.app.livro;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.centroweg.onetomanytomany.biblioteca.app.livro.dto.LivroRequestDTO;
import br.com.centroweg.onetomanytomany.biblioteca.app.livro.dto.LivroResponseDTO;
import br.com.centroweg.onetomanytomany.biblioteca.domain.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LivroService {
    private final LivroRepository repository;
    private final LivroMapper mapper;

    public List<LivroResponseDTO> findAll(){
        return mapper.toResponseList(repository.findAll());
    }

    public LivroResponseDTO findById(Long id){
        return mapper.toResponse(repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Livro não existe")));
    }

    public LivroResponseDTO save(LivroRequestDTO dto){
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }
}
