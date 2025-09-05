package br.com.autoescola.model.vo;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class EnderecoVO {
    @NotBlank private String logradouro;
    private String numero; // opcional
    private String complemento; // opcional
    @NotBlank private String bairro;
    @NotBlank private String cidade;
    @NotBlank private String uf;
    @NotBlank private String cep;
}
