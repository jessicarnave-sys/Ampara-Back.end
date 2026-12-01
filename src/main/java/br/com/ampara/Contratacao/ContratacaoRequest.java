package br.com.ampara.Contratacao;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record ContratacaoRequest(
        @NotNull(message = "O cliente é obrigatório") Long clienteId,
        @NotNull(message = "O profissional é obrigatório") Long profissionalId,
        @NotNull(message = "A data e hora são obrigatórias")
        @Future(message = "A data e hora devem estar no futuro") LocalDateTime dataHora,
        @Size(max = 500, message = "A observação deve ter no máximo 500 caracteres") String observacao
) {}