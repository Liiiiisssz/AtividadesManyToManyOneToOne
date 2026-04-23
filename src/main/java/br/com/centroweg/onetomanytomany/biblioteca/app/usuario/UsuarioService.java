package br.com.centroweg.onetomanytomany.biblioteca.app.usuario;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.centroweg.onetomanytomany.biblioteca.app.usuario.dto.UsuarioRequestDTO;
import br.com.centroweg.onetomanytomany.biblioteca.app.usuario.dto.UsuarioResponseDTO;
import br.com.centroweg.onetomanytomany.biblioteca.domain.entities.Livro;
import br.com.centroweg.onetomanytomany.biblioteca.domain.entities.Usuario;
import br.com.centroweg.onetomanytomany.biblioteca.domain.repository.LivroRepository;
import br.com.centroweg.onetomanytomany.biblioteca.domain.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository repository;
    private final LivroRepository livroRepository;
    private final UsuarioMapper mapper;

    public List<UsuarioResponseDTO> findAll(){
        return mapper.toResponseList(repository.findAll());
    }

    public UsuarioResponseDTO findById(Long id){
        return mapper.toResponse(repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Usuário não existe")));
    }

    @Transactional
    public UsuarioResponseDTO save(UsuarioRequestDTO dto){
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }

    @Transactional
    public UsuarioResponseDTO emprestarLivro(Long userId, Long livroId){
        Usuario usuario = repository.findById(userId)
            .orElseThrow(() -> new EntityNotFoundException("Usuário não existe"));
        Livro livro = livroRepository.findById(livroId)
            .orElseThrow(() -> new EntityNotFoundException("Livro não existe"));
        
        usuario.getLivrosEmprestados().add(livro);
        return mapper.toResponse(repository.save(usuario));
    }
}
