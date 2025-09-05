package br.com.autoescola.model.dto.aluno;

import br.com.autoescola.model.vo.EnderecoVO;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AlunoCreateDTO(
        @NotBlank String nome,
        @Email @NotBlank String email,
        @NotBlank String telefone,
        @NotBlank String cpf,
        @NotNull EnderecoVO endereco
) {}
