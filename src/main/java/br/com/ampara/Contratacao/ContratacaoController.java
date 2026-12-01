package br.com.ampara.Contratacao;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contratacoes")
public class ContratacaoController {

    private final ContratacaoService service;

    public ContratacaoController(ContratacaoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ContratacaoResponse> contratar(@Valid @RequestBody ContratacaoRequest request) {
        Contratacao criada = service.contratar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ContratacaoResponse(criada));
    }

    @GetMapping
    public ResponseEntity<List<ContratacaoResponse>> listar() {
        return ResponseEntity.ok(service.listar().stream().map(ContratacaoResponse::new).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContratacaoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(new ContratacaoResponse(service.buscarPorId(id)));
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<ContratacaoResponse> cancelar(@PathVariable Long id) {
        return ResponseEntity.ok(new ContratacaoResponse(service.cancelar(id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}