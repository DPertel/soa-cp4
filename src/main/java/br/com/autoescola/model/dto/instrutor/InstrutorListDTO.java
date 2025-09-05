package br.com.autoescola.model.dto.instrutor;

import br.com.autoescola.model.enums.Especialidade;
import java.util.UUID;

public record InstrutorListDTO(
        UUID id,
        String nome,
        String email,
        String cnh,
        Especialidade especialidade
) {}
