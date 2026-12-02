package br.com.ampara.Profissional;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profissionais")
public class ProfissionalController {

    private final ProfissionalService service;

    public ProfissionalController(ProfissionalService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ProfissionalResponse>> listar() {
        return ResponseEntity.ok(
                service.listarProfissionais().stream().map(ProfissionalResponse::new).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProfissionalResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(new ProfissionalResponse(service.buscarProfissionalPorId(id)));
    }

    @PostMapping
    public ResponseEntity<ProfissionalResponse> cadastrar(@Valid @RequestBody ProfissionalRequest request) {
        Profissional criado = service.cadastrarProfissional(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ProfissionalResponse(criado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProfissionalResponse> atualizar(@PathVariable Long id,
                                                          @Valid @RequestBody ProfissionalRequest request) {
        return ResponseEntity.ok(new ProfissionalResponse(service.atualizarProfissional(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluirProfissional(id);
        return ResponseEntity.noContent().build();
    }
}