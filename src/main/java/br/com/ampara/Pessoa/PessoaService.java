package br.com.ampara.Pessoa;

import org.springframework.stereotype.Service;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


@Service
public class PessoaService {

    private final PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }

    public List<Pessoa> listarPessoas() {
        return pessoaRepository.findAll();
    }

    public Pessoa buscarPessoaPorId(Long id) {
        return pessoaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Pessoa não encontrada"));
    }

    public Pessoa cadastrarPessoa(PessoaRequest request) {
        Pessoa pessoa = new Pessoa();
        pessoa.setNome(request.nome());
        pessoa.setEmail(request.email());
        pessoa.setTelefone(request.telefone());
        return pessoaRepository.save(pessoa);
    }

    public Pessoa atualizarPessoa(Long id, PessoaRequest request) {
        Pessoa pessoaExistente = buscarPessoaPorId(id);

        pessoaExistente.setNome(request.nome());
        pessoaExistente.setEmail(request.email());
        pessoaExistente.setTelefone(request.telefone());

        return pessoaRepository.save(pessoaExistente);
    }


    public void excluirPessoa(Long id) {
        Pessoa pessoa = buscarPessoaPorId(id);
        pessoaRepository.delete(pessoa);
    }
}