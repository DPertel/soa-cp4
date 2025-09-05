package br.com.autoescola.web;

import br.com.autoescola.model.dto.aluno.AlunoCreateDTO;
import br.com.autoescola.model.dto.aluno.AlunoListDTO;
import br.com.autoescola.model.dto.aluno.AlunoUpdateDTO;
import br.com.autoescola.service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(AlunoService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UUID create(@RequestBody @Valid AlunoCreateDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public Page<AlunoListDTO> list(@RequestParam(defaultValue = "0") int page) {
        var pageable = PageRequest.of(page, 10, Sort.by(Sort.Direction.ASC, "nome"));
        return service.list(pageable);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable UUID id, @RequestBody @Valid AlunoUpdateDTO dto) {
        service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        service.inativar(id);
    }
}
