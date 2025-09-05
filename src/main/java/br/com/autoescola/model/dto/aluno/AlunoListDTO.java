package br.com.autoescola.model.dto.aluno;

import java.util.UUID;

public record AlunoListDTO(
        UUID id,
        String nome,
        String email,
        String cpf
) {}
