package br.com.centroweg.onetomanytomany.pessoadocumento.application.pessoa;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.centroweg.onetomanytomany.pessoadocumento.application.pessoa.dto.PessoaRequestDTO;
import br.com.centroweg.onetomanytomany.pessoadocumento.application.pessoa.dto.PessoaResponseDTO;
import br.com.centroweg.onetomanytomany.pessoadocumento.domain.repository.DocumentoRepository;
import br.com.centroweg.onetomanytomany.pessoadocumento.domain.repository.PessoaRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PessoaService {
    private final PessoaRepository repository;
    private final DocumentoRepository docRepository;
    private final PessoaMapper mapper;

    public List<PessoaResponseDTO> findAll(){
        return mapper.toResponseList(repository.findAll());
    }

    public PessoaResponseDTO findById(Long id){
        return mapper.toResponse(repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Pessoa não existe")));
    }

    public PessoaResponseDTO save(PessoaRequestDTO dto){
        if(docRepository.existsByNumero(dto.documento().numero())){
            throw new IllegalArgumentException("Documento já vinculado");
        }
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }
}
