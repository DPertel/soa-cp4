package br.com.autoescola.service;

import br.com.autoescola.exception.BusinessException;
import br.com.autoescola.exception.NotFoundException;
import br.com.autoescola.model.dto.instrucao.InstrucaoAgendarDTO;
import br.com.autoescola.model.dto.instrucao.InstrucaoCancelamentoDTO;
import br.com.autoescola.model.dto.instrucao.InstrucaoResponseDTO;
import br.com.autoescola.model.entity.Aluno;
import br.com.autoescola.model.entity.Instrucao;
import br.com.autoescola.model.entity.Instrutor;
import br.com.autoescola.model.enums.MotivoCancelamento;
import br.com.autoescola.model.enums.StatusInstrucao;
import br.com.autoescola.repository.InstrucaoRepository;
import br.com.autoescola.repository.InstrutorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
public class InstrucaoService {

    private final InstrucaoRepository instrucaoRepository;
    private final InstrutorRepository instrutorRepository;
    private final AlunoService alunoService;
    private final InstrutorService instrutorService;

    public InstrucaoService(InstrucaoRepository instrucaoRepository,
                            InstrutorRepository instrutorRepository,
                            AlunoService alunoService,
                            InstrutorService instrutorService) {
        this.instrucaoRepository = instrucaoRepository;
        this.instrutorRepository = instrutorRepository;
        this.alunoService = alunoService;
        this.instrutorService = instrutorService;
    }

    private void validarRegrasAgendamento(Aluno aluno, Instrutor instrutor, LocalDateTime dataHora) {
        // Horário de funcionamento: seg a sáb, 06:00–21:00
        DayOfWeek dow = dataHora.getDayOfWeek();
        if (dow == DayOfWeek.SUNDAY) throw new BusinessException("Autoescola não funciona aos domingos");
        LocalTime t = dataHora.toLocalTime();
        if (t.isBefore(LocalTime.of(6,0)) || !t.isBefore(LocalTime.of(21,0)))
            throw new BusinessException("Horário permitido: 06:00 às 21:00");

        // Antecedência mínima de 30 minutos
        if (Duration.between(LocalDateTime.now(), dataHora).toMinutes() < 30)
            throw new BusinessException("Agende com antecedência mínima de 30 minutos");

        // Máximo 2 instruções por dia por aluno
        LocalDate d = dataHora.toLocalDate();
        LocalDateTime start = d.atStartOfDay();
        LocalDateTime end = d.atTime(23,59,59);
        long countAlunoDia = instrucaoRepository.countByAlunoAndDataHoraBetweenAndStatus(aluno, start, end, StatusInstrucao.AGENDADA);
        if (countAlunoDia >= 2) throw new BusinessException("Aluno já possui 2 instruções no dia");

        // Instrutor não pode ter agendamento no mesmo horário
        if (instrucaoRepository.existsByInstrutorAndDataHoraAndStatus(instrutor, dataHora, StatusInstrucao.AGENDADA))
            throw new BusinessException("Instrutor indisponível nesse horário");
    }

    private Instrutor escolherInstrutorAleatorioDisponivel(LocalDateTime dataHora) {
        List<Instrutor> todos = instrutorRepository.findAll();
        // filtra apenas ativos e sem conflito no horário
        List<Instrutor> disponiveis = todos.stream()
                .filter(i -> Boolean.TRUE.equals(i.getAtivo()))
                .filter(i -> !instrucaoRepository.existsByInstrutorAndDataHoraAndStatus(i, dataHora, StatusInstrucao.AGENDADA))
                .toList();
        if (disponiveis.isEmpty()) throw new BusinessException("Nenhum instrutor disponível nesse horário");
        return disponiveis.get(new Random().nextInt(disponiveis.size()));
    }

    @Transactional
    public InstrucaoResponseDTO agendar(InstrucaoAgendarDTO dto) {
        var aluno = alunoService.getAtivo(dto.alunoId());
        Instrutor instrutor;
        if (dto.instrutorId() == null) {
            instrutor = escolherInstrutorAleatorioDisponivel(dto.dataHora());
        } else {
            instrutor = instrutorService.getAtivo(dto.instrutorId());
        }

        validarRegrasAgendamento(aluno, instrutor, dto.dataHora());

        var entity = Instrucao.builder()
                .aluno(aluno)
                .instrutor(instrutor)
                .dataHora(dto.dataHora())
                .status(StatusInstrucao.AGENDADA)
                .build();
        instrucaoRepository.save(entity);
        return new InstrucaoResponseDTO(entity.getId(), aluno.getId(), instrutor.getId(), entity.getDataHora(), entity.getStatus());
    }

    @Transactional
    public void cancelar(InstrucaoCancelamentoDTO dto) {
        var instrucao = instrucaoRepository.findById(dto.instrucaoId())
                .orElseThrow(() -> new NotFoundException("Instrução não encontrada"));
        if (instrucao.getStatus() == StatusInstrucao.CANCELADA)
            throw new BusinessException("Instrução já cancelada");

        // Cancelamento com 24h de antecedência
        if (Duration.between(LocalDateTime.now(), instrucao.getDataHora()).toHours() < 24)
            throw new BusinessException("Cancelamento permitido apenas com 24h de antecedência");

        instrucao.setStatus(StatusInstrucao.CANCELADA);
        instrucao.setMotivoCancelamento(dto.motivo());
    }
}
