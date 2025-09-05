package br.com.autoescola.service;

import br.com.autoescola.exception.BusinessException;
import br.com.autoescola.exception.NotFoundException;
import br.com.autoescola.model.dto.instrutor.InstrutorCreateDTO;
import br.com.autoescola.model.dto.instrutor.InstrutorListDTO;
import br.com.autoescola.model.dto.instrutor.InstrutorUpdateDTO;
import br.com.autoescola.model.entity.Instrutor;
import br.com.autoescola.repository.InstrutorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class InstrutorService {

    private final InstrutorRepository repository;

    public InstrutorService(InstrutorRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public UUID create(InstrutorCreateDTO dto) {
        if (repository.existsByEmail(dto.email())) throw new BusinessException("E-mail já cadastrado");
        if (repository.existsByCnh(dto.cnh())) throw new BusinessException("CNH já cadastrada");
        var entity = Instrutor.builder()
                .nome(dto.nome())
                .email(dto.email())
                .telefone(dto.telefone())
                .cnh(dto.cnh())
                .especialidade(dto.especialidade())
                .endereco(dto.endereco())
                .build();
        repository.save(entity);
        return entity.getId();
    }

    public Page<InstrutorListDTO> list(Pageable pageable) {
        return repository.findAll(pageable)
                .map(i -> new InstrutorListDTO(i.getId(), i.getNome(), i.getEmail(), i.getCnh(), i.getEspecialidade()));
    }

    @Transactional
    public void update(UUID id, InstrutorUpdateDTO dto) {
        var entity = repository.findById(id).orElseThrow(() -> new NotFoundException("Instrutor não encontrado"));
        if (dto.nome() != null) entity.setNome(dto.nome());
        if (dto.telefone() != null) entity.setTelefone(dto.telefone());
        if (dto.endereco() != null) entity.setEndereco(dto.endereco());
        // Não permitir alterar email, cnh, especialidade (regra já atendida por não expor nos DTOs)
    }

    @Transactional
    public void inativar(UUID id) {
        var entity = repository.findById(id).orElseThrow(() -> new NotFoundException("Instrutor não encontrado"));
        entity.setAtivo(false);
    }

    public Instrutor getAtivo(UUID id) {
        var i = repository.findById(id).orElseThrow(() -> new NotFoundException("Instrutor não encontrado"));
        if (Boolean.FALSE.equals(i.getAtivo())) throw new BusinessException("Instrutor inativo");
        return i;
    }
}
