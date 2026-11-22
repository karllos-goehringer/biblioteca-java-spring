package ifes.edu.br.miniprojeto1.model;

import ifes.edu.br.miniprojeto1.exception.MultaJaPagaException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
@Entity
@Table(name="multas")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_multa", discriminatorType = DiscriminatorType.STRING, length = 20)
@Getter
@Setter
@NoArgsConstructor
public abstract class Multa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "emprestimo_id", nullable = false)
    private Emprestimo emprestimo;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "leitor_id", nullable = false)
    private Leitor leitor;

    @Column(name="data_multa",nullable = false)
    private LocalDate dataMulta;
    @Column(name="data_pagamento_multa",nullable = true)
    private LocalDate dataPagamentoMulta;
    @Column(name="valorMulta",nullable = false,precision = 10, scale = 2)
    private BigDecimal valorMulta;

    public void pagar(LocalDate dataPagamento) {
        if (dataPagamentoMulta != null) {
            throw new MultaJaPagaException(id);
        }
        this.dataPagamentoMulta = dataPagamento;
    }
}
