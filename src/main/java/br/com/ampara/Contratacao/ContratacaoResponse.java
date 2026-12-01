package br.com.ampara.Contratacao;

import java.time.LocalDateTime;

public record ContratacaoResponse(
        Long id,
        Long clienteId,
        String clienteNome,
        Long profissionalId,
        String profissionalNome,
        String tipoServico,
        LocalDateTime dataHora,
        String observacao,
        StatusContratacao status
) {
    public ContratacaoResponse(Contratacao c) {
        this(c.getId(),
                c.getCliente().getId(), c.getCliente().getNome(),
                c.getProfissional().getId(), c.getProfissional().getNome(),
                c.getProfissional().getTipoServico(),
                c.getDataHora(), c.getObservacao(), c.getStatus());
    }
}