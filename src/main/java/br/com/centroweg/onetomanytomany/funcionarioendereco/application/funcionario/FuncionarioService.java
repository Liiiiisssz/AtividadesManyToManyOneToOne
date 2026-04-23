package br.com.centroweg.onetomanytomany.funcionarioendereco.application.funcionario;

import java.util.List;

import org.springframework.stereotype.Service;

import br.com.centroweg.onetomanytomany.funcionarioendereco.application.endereco.EnderecoMapper;
import br.com.centroweg.onetomanytomany.funcionarioendereco.application.funcionario.dto.FuncionarioRequestDTO;
import br.com.centroweg.onetomanytomany.funcionarioendereco.application.funcionario.dto.FuncionarioResponseDTO;
import br.com.centroweg.onetomanytomany.funcionarioendereco.domain.entities.Funcionario;
import br.com.centroweg.onetomanytomany.funcionarioendereco.domain.repository.FuncionarioRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuncionarioService {
    private final FuncionarioRepository repository;
    private final FuncionarioMapper mapper;
    private final EnderecoMapper enderecoMapper;

    public List<FuncionarioResponseDTO> findAll(){
        return mapper.toResponseList(repository.findAll());
    }

    public FuncionarioResponseDTO findById(Long id){
        return mapper.toResponse(repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Funcionario não existe")));
    }

    public FuncionarioResponseDTO save(FuncionarioRequestDTO dto){
        return mapper.toResponse(repository.save(mapper.toEntity(dto)));
    }

    public FuncionarioResponseDTO update(FuncionarioRequestDTO dto, Long id){
        Funcionario funcionario = repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Funcionário não existe"));
        funcionario.setNome(dto.nome());
        funcionario.setEndereco(enderecoMapper.toEntity(dto.endereco()));
        return mapper.toResponse(repository.save(funcionario));
    }
}
