package br.com.ampara.Contratacao;

import br.com.ampara.Pessoa.Pessoa;
import br.com.ampara.Pessoa.PessoaService;
import br.com.ampara.Profissional.Profissional;
import br.com.ampara.Profissional.ProfissionalService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ContratacaoService {

    private final ContratacaoRepository repository;
    private final PessoaService pessoaService;
    private final ProfissionalService profissionalService;

    public ContratacaoService(ContratacaoRepository repository,
                              PessoaService pessoaService,
                              ProfissionalService profissionalService) {
        this.repository = repository;
        this.pessoaService = pessoaService;
        this.profissionalService = profissionalService;
    }

    public Contratacao contratar(ContratacaoRequest request) {
        Pessoa cliente = pessoaService.buscarPessoaPorId(request.clienteId());
        Profissional profissional = profissionalService.buscarProfissionalPorId(request.profissionalId());

        boolean ocupado = repository.existsByProfissionalIdAndDataHoraAndStatus(
                profissional.getId(), request.dataHora(), StatusContratacao.CONFIRMADA);
        if (ocupado) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "O profissional já está contratado nesse horário");
        }

        Contratacao contratacao = new Contratacao();
        contratacao.setCliente(cliente);
        contratacao.setProfissional(profissional);
        contratacao.setDataHora(request.dataHora());
        contratacao.setObservacao(request.observacao());
        contratacao.setStatus(StatusContratacao.CONFIRMADA);
        return repository.save(contratacao);
    }

    public List<Contratacao> listar() {
        return repository.findAll();
    }

    public Contratacao buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Contratação não encontrada"));
    }

    public Contratacao cancelar(Long id) {
        Contratacao contratacao = buscarPorId(id);
        if (contratacao.getStatus() == StatusContratacao.CANCELADA) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "A contratação já está cancelada");
        }
        contratacao.setStatus(StatusContratacao.CANCELADA);
        return repository.save(contratacao);
    }

    public void excluir(Long id) {
        repository.delete(buscarPorId(id));
    }
}