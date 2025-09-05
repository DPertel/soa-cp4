package br.com.autoescola.model.entity;

import br.com.autoescola.model.entity.base.BaseEntity;
import br.com.autoescola.model.enums.MotivoCancelamento;
import br.com.autoescola.model.enums.StatusInstrucao;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "instrucao")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Instrucao extends BaseEntity {

    @ManyToOne(optional = false)
    private Aluno aluno;

    @ManyToOne(optional = false)
    private Instrutor instrutor;

    @NotNull
    private LocalDateTime dataHora; // início da instrução (1h de duração)

    @Enumerated(EnumType.STRING)
    private StatusInstrucao status = StatusInstrucao.AGENDADA;

    @Enumerated(EnumType.STRING)
    private MotivoCancelamento motivoCancelamento;
}
