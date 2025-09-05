package br.com.autoescola.service;

import br.com.autoescola.exception.BusinessException;
import br.com.autoescola.exception.NotFoundException;
import br.com.autoescola.model.dto.aluno.AlunoCreateDTO;
import br.com.autoescola.model.dto.aluno.AlunoListDTO;
import br.com.autoescola.model.dto.aluno.AlunoUpdateDTO;
import br.com.autoescola.model.entity.Aluno;
import br.com.autoescola.repository.AlunoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class AlunoService {

    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository) { this.repository = repository; }

    @Transactional
    public UUID create(AlunoCreateDTO dto) {
        if (repository.existsByEmail(dto.email())) throw new BusinessException("E-mail já cadastrado");
        if (repository.existsByCpf(dto.cpf())) throw new BusinessException("CPF já cadastrado");
        var entity = Aluno.builder()
                .nome(dto.nome())
                .email(dto.email())
                .telefone(dto.telefone())
                .cpf(dto.cpf())
                .endereco(dto.endereco())
                .build();
        repository.save(entity);
        return entity.getId();
    }

    public Page<AlunoListDTO> list(Pageable pageable) {
        return repository.findAll(pageable)
                .map(a -> new AlunoListDTO(a.getId(), a.getNome(), a.getEmail(), a.getCpf()));
    }

    @Transactional
    public void update(UUID id, AlunoUpdateDTO dto) {
        var entity = repository.findById(id).orElseThrow(() -> new NotFoundException("Aluno não encontrado"));
        if (dto.nome() != null) entity.setNome(dto.nome());
        if (dto.telefone() != null) entity.setTelefone(dto.telefone());
        if (dto.endereco() != null) entity.setEndereco(dto.endereco());
        // Não permitir alterar email/cpf (regra atendida por não expor nos DTOs)
    }

    @Transactional
    public void inativar(UUID id) {
        var entity = repository.findById(id).orElseThrow(() -> new NotFoundException("Aluno não encontrado"));
        entity.setAtivo(false);
    }

    public Aluno getAtivo(UUID id) {
        var a = repository.findById(id).orElseThrow(() -> new NotFoundException("Aluno não encontrado"));
        if (Boolean.FALSE.equals(a.getAtivo())) throw new BusinessException("Aluno inativo");
        return a;
    }
}
