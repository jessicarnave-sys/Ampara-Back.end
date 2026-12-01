package br.com.ampara.Profissional;

import jakarta.validation.constraints.NotBlank;

public record ProfissionalRequest(
        @NotBlank(message = "O nome é obrigatório") String nome,
        String telefone,
        @NotBlank(message = "O tipo de serviço é obrigatório") String tipoServico
) {}