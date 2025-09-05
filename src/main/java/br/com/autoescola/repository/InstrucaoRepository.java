package br.com.autoescola.repository;

import br.com.autoescola.model.entity.Instrucao;
import br.com.autoescola.model.entity.Aluno;
import br.com.autoescola.model.entity.Instrutor;
import br.com.autoescola.model.enums.StatusInstrucao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface InstrucaoRepository extends JpaRepository<Instrucao, UUID> {
    boolean existsByInstrutorAndDataHoraAndStatus(Instrutor instrutor, LocalDateTime dataHora, StatusInstrucao status);
    long countByAlunoAndDataHoraBetweenAndStatus(Aluno aluno, LocalDateTime start, LocalDateTime end, StatusInstrucao status);
    List<Instrucao> findByInstrutorAndDataHoraBetweenAndStatus(Instrutor instrutor, LocalDateTime start, LocalDateTime end, StatusInstrucao status);
}
