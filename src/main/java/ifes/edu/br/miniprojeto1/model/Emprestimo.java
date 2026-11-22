package ifes.edu.br.miniprojeto1.model;

import ifes.edu.br.miniprojeto1.exception.EmprestimoJaDevolvidoException;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.List;
import java.util.Optional;
@Entity
@Table(name = "emprestimo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Emprestimo implements IEmprestavel  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "livro_id", nullable = false)
    private Livro livro;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "leitor_id", nullable = false)
    private Leitor leitor;

    @Column(name = "data_emprestimo",nullable = false)
    private LocalDate dataEmprestimo;
    @Column(name = "data_prevista_devolucao",nullable = false)
    private LocalDate dataPrevistaDevolucao;
    @Column(name = "data_devolucao",nullable = true)
    private LocalDate dataDevolucao;
    @OneToMany(mappedBy = "emprestimo", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Multa> multas = new ArrayList<>();

    public void devolver(LocalDate data) {
        if (dataDevolucao != null) {
            throw new EmprestimoJaDevolvidoException(id);
        }
        this.dataDevolucao = data;
    }

    public long diasAtraso(LocalDate hoje) {
        LocalDate referencia = Optional.ofNullable(dataDevolucao).orElse(hoje);
        return Math.max(0, ChronoUnit.DAYS.between(dataPrevistaDevolucao, referencia));
    }

    public void adicionarMulta(Multa multa) {
        multas.add(multa);
    }
}
