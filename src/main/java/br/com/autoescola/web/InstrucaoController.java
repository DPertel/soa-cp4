package br.com.autoescola.web;

import br.com.autoescola.model.dto.instrucao.InstrucaoAgendarDTO;
import br.com.autoescola.model.dto.instrucao.InstrucaoCancelamentoDTO;
import br.com.autoescola.model.dto.instrucao.InstrucaoResponseDTO;
import br.com.autoescola.service.InstrucaoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/instrucoes")
public class InstrucaoController {

    private final InstrucaoService service;

    public InstrucaoController(InstrucaoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InstrucaoResponseDTO agendar(@RequestBody @Valid InstrucaoAgendarDTO dto) {
        return service.agendar(dto);
    }

    @PostMapping("/cancelar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void cancelar(@RequestBody @Valid InstrucaoCancelamentoDTO dto) {
        service.cancelar(dto);
    }
}
