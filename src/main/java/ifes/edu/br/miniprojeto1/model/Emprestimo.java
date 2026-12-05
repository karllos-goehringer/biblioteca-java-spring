package ifes.edu.br.miniprojeto1.model;

import ifes.edu.br.miniprojeto1.exception.EmprestimoJaDevolvidoException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Entity
@Table(name = "emprestimo")
@Getter
@Setter
@NoArgsConstructor
public class Emprestimo implements IEmprestavel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "livro_id", nullable = false)
    private Livro livro;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "leitor_id", nullable = false)
    private Leitor leitor;

    @Column(name = "data_emprestimo", nullable = false)
    private LocalDate dataEmprestimo;

    @Column(name = "data_prevista_devolucao", nullable = false)
    private LocalDate dataPrevistaDevolucao;

    @Column(name = "data_devolucao")
    private LocalDate dataDevolucao;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StatusEmprestimo status = StatusEmprestimo.ATIVO;

    @OneToMany(mappedBy = "emprestimo", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Multa> multas = new ArrayList<>();

    public void devolver(LocalDate data) {
        if (status == StatusEmprestimo.DEVOLVIDO) {
            throw new EmprestimoJaDevolvidoException(id);
        }
        this.dataDevolucao = data;
        this.status = StatusEmprestimo.DEVOLVIDO;
    }

    public long diasAtraso(LocalDate hoje) {
        LocalDate referencia = Optional.ofNullable(dataDevolucao).orElse(hoje);
        return Math.max(0, ChronoUnit.DAYS.between(dataPrevistaDevolucao, referencia));
    }

    // Atrasado = ATIVO com prazo vencido; calculado, nunca gravado
    public boolean estaAtrasado(LocalDate hoje) {
        return status == StatusEmprestimo.ATIVO && dataPrevistaDevolucao.isBefore(hoje);
    }
}
