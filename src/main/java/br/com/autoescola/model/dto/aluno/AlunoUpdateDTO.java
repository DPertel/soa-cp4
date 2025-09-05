package br.com.autoescola.model.dto.aluno;

import br.com.autoescola.model.vo.EnderecoVO;

public record AlunoUpdateDTO(
        String nome,
        String telefone,
        EnderecoVO endereco
) {}
