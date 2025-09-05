package br.com.autoescola.model.dto.instrutor;

import br.com.autoescola.model.enums.Especialidade;
import br.com.autoescola.model.vo.EnderecoVO;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InstrutorCreateDTO(
        @NotBlank String nome,
        @Email @NotBlank String email,
        String telefone,
        @NotBlank String cnh,
        @NotNull Especialidade especialidade,
        @NotNull EnderecoVO endereco
) {}
