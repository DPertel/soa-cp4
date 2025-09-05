package br.com.autoescola.model.entity;

import br.com.autoescola.model.entity.base.BaseEntity;
import br.com.autoescola.model.vo.EnderecoVO;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "aluno", uniqueConstraints = {
        @UniqueConstraint(name = "uk_aluno_email", columnNames = "email"),
        @UniqueConstraint(name = "uk_aluno_cpf", columnNames = "cpf")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Aluno extends BaseEntity {
    @NotBlank
    private String nome;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String telefone;

    @NotBlank
    private String cpf;

    @Embedded
    private EnderecoVO endereco;
}
