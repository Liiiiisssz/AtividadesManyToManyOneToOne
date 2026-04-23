package br.com.centroweg.onetomanytomany.pessoadocumento.application.documento;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.centroweg.onetomanytomany.pessoadocumento.application.documento.dto.DocumentoResponseDTO;
import br.com.centroweg.onetomanytomany.pessoadocumento.domain.repository.DocumentoRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DocumentoService {
    private final DocumentoRepository repository;
    private final DocumentoMapper mapper;

    public List<DocumentoResponseDTO> findAll(){
        return mapper.toResponseList(repository.findAll());
    } 
}
