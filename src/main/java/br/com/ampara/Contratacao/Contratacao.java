package br.com.ampara.Contratacao;

import br.com.ampara.Pessoa.Pessoa;
import br.com.ampara.Profissional.Profissional;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "contratacoes")
public class Contratacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cliente_id")
    private Pessoa cliente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "profissional_id")
    private Profissional profissional;

    private LocalDateTime dataHora;
    private String observacao;

    @Enumerated(EnumType.STRING)
    private StatusContratacao status;
}