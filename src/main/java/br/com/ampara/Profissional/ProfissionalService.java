package br.com.ampara.Profissional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProfissionalService {

    private final ProfissionalRepository repository;

    public ProfissionalService(ProfissionalRepository repository) {
        this.repository = repository;
    }

    public List<Profissional> listarProfissionais() {
        return repository.findAll();
    }

    public Profissional buscarProfissionalPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Profissional não encontrado"));
    }

    public Profissional cadastrarProfissional(ProfissionalRequest request) {
        Profissional profissional = new Profissional();
        profissional.setNome(request.nome());
        profissional.setTelefone(request.telefone());
        profissional.setTipoServico(request.tipoServico());
        return repository.save(profissional);
    }

    public Profissional atualizarProfissional(Long id, ProfissionalRequest request) {
        Profissional existente = buscarProfissionalPorId(id);
        existente.setNome(request.nome());
        existente.setTelefone(request.telefone());
        existente.setTipoServico(request.tipoServico());
        return repository.save(existente);
    }

    public void excluirProfissional(Long id) {
        repository.delete(buscarProfissionalPorId(id));
    }
}