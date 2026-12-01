package br.com.ampara.Profissional;

public record ProfissionalResponse(Long id, String nome, String telefone, String tipoServico) {
    public ProfissionalResponse(Profissional p) {
        this(p.getId(), p.getNome(), p.getTelefone(), p.getTipoServico());
    }
}
