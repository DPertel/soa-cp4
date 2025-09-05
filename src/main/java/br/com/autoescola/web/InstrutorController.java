package br.com.autoescola.web;

import br.com.autoescola.model.dto.instrutor.InstrutorCreateDTO;
import br.com.autoescola.model.dto.instrutor.InstrutorListDTO;
import br.com.autoescola.model.dto.instrutor.InstrutorUpdateDTO;
import br.com.autoescola.service.InstrutorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/instrutores")
public class InstrutorController {

    private final InstrutorService service;

    public InstrutorController(InstrutorService service) { this.service = service; }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UUID create(@RequestBody @Valid InstrutorCreateDTO dto) {
        return service.create(dto);
    }

    @GetMapping
    public Page<InstrutorListDTO> list(@RequestParam(defaultValue = "0") int page) {
        var pageable = PageRequest.of(page, 10, Sort.by(Sort.Direction.ASC, "nome"));
        return service.list(pageable);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable UUID id, @RequestBody @Valid InstrutorUpdateDTO dto) {
        service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        service.inativar(id);
    }
}
