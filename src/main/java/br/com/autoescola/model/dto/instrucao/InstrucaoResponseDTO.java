package br.com.autoescola.model.dto.instrucao;

import br.com.autoescola.model.enums.StatusInstrucao;

import java.time.LocalDateTime;
import java.util.UUID;

public record InstrucaoResponseDTO(
        UUID id,
        UUID alunoId,
        UUID instrutorId,
        LocalDateTime dataHora,
        StatusInstrucao status
) {}
