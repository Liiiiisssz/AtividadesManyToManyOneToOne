package br.com.centroweg.onetomanytomany.pessoadocumento.infra;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.centroweg.onetomanytomany.pessoadocumento.application.documento.DocumentoService;
import br.com.centroweg.onetomanytomany.pessoadocumento.application.documento.dto.DocumentoResponseDTO;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/documento")
@RequiredArgsConstructor
public class DocumentoController {
    private final DocumentoService service;

    @GetMapping
    public List<DocumentoResponseDTO> findAll(){
        return service.findAll();
    }
}
