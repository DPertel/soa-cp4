package br.com.autoescola.model.dto.instrucao;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public record InstrucaoAgendarDTO(
        @NotNull UUID alunoId,
        UUID instrutorId,
        @NotNull LocalDateTime dataHora
) {}
