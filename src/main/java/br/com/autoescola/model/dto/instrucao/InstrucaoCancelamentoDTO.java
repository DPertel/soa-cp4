package br.com.autoescola.model.dto.instrucao;

import br.com.autoescola.model.enums.MotivoCancelamento;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record InstrucaoCancelamentoDTO(
        @NotNull UUID instrucaoId,
        @NotNull MotivoCancelamento motivo
) {}
