package br.com.autoescola.model.entity;

import br.com.autoescola.model.entity.base.BaseEntity;
import br.com.autoescola.model.enums.Especialidade;
import br.com.autoescola.model.vo.EnderecoVO;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "instrutor", uniqueConstraints = {
        @UniqueConstraint(name = "uk_instrutor_email", columnNames = "email"),
        @UniqueConstraint(name = "uk_instrutor_cnh", columnNames = "cnh")
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Instrutor extends BaseEntity {
    @NotBlank
    private String nome;

    @Email
    @NotBlank
    private String email;

    private String telefone; // inicialmente oculto

    @NotBlank
    private String cnh;

    @Enumerated(EnumType.STRING)
    private Especialidade especialidade;

    @Embedded
    private EnderecoVO endereco;
}
