package br.com.centroweg.onetomanytomany.biblioteca.app.livro;

import java.util.List;

import org.springframework.stereotype.Component;

import br.com.centroweg.onetomanytomany.biblioteca.app.livro.dto.LivroRequestDTO;
import br.com.centroweg.onetomanytomany.biblioteca.app.livro.dto.LivroResponseDTO;
import br.com.centroweg.onetomanytomany.biblioteca.domain.entities.Livro;

@Component
public class LivroMapper {

    public Livro toEntity(LivroRequestDTO dto){
        return Livro.builder()
            .titulo(dto.titulo())
            .autor(dto.autor())
            .build();
    }

    public LivroResponseDTO toResponse(Livro livro){
        return new LivroResponseDTO(
            livro.getId(),
            livro.getTitulo(),
            livro.getAutor()
        );
    }

    public List<LivroResponseDTO> toResponseList(List<Livro> livros){
        return livros.stream()
            .map(this::toResponse)
            .toList();
    }
}
