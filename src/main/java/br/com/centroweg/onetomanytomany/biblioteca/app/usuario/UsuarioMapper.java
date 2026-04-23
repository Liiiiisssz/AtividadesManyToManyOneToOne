package br.com.centroweg.onetomanytomany.biblioteca.app.usuario;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import br.com.centroweg.onetomanytomany.biblioteca.app.contato.dto.ContatoDTO;
import br.com.centroweg.onetomanytomany.biblioteca.app.livro.LivroMapper;
import br.com.centroweg.onetomanytomany.biblioteca.app.usuario.dto.UsuarioRequestDTO;
import br.com.centroweg.onetomanytomany.biblioteca.app.usuario.dto.UsuarioResponseDTO;
import br.com.centroweg.onetomanytomany.biblioteca.domain.entities.Contato;
import br.com.centroweg.onetomanytomany.biblioteca.domain.entities.Usuario;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UsuarioMapper {
    private final LivroMapper livroMapper;

    public Usuario toEntity(UsuarioRequestDTO dto){
        Contato contato = new Contato();
        contato.setEmail(dto.contato().email());
        contato.setTelefone(dto.contato().telefone());

        return Usuario.builder()
            .nome(dto.nome())
            .contato(contato)
            .build();
    }

    public UsuarioResponseDTO toResponse(Usuario usuario){
        var livrosDTO = usuario.getLivrosEmprestados().stream()
            .map(livroMapper::toResponse)
            .collect(Collectors.toList());
        
        return new UsuarioResponseDTO(
            usuario.getId(),
            usuario.getNome(),
            new ContatoDTO(
                usuario.getContato().getEmail(), 
                usuario.getContato().getTelefone()),
            livrosDTO
        );
    }

    public List<UsuarioResponseDTO> toResponseList(List<Usuario> usuarios){
        return usuarios.stream()
            .map(this::toResponse)
            .toList();
    }
}
