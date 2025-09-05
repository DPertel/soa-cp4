package br.com.autoescola.model.dto.instrutor;

import br.com.autoescola.model.vo.EnderecoVO;

public record InstrutorUpdateDTO(
        String nome,
        String telefone,
        EnderecoVO endereco
) {}
