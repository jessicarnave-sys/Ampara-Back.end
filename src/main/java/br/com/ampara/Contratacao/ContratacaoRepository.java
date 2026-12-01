package br.com.ampara.Contratacao;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface ContratacaoRepository extends JpaRepository<Contratacao, Long> {

    boolean existsByProfissionalIdAndDataHoraAndStatus(
            Long profissionalId, LocalDateTime dataHora, StatusContratacao status);
}