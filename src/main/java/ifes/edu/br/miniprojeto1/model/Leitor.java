package ifes.edu.br.miniprojeto1.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name="leitor")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Leitor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nome", nullable = false)
    private String nome;
    @Column(name = "email", nullable = false)
    private String email;
    @Enumerated(EnumType.STRING)
    @Column(name="tipo_pessoa", nullable = false)
    private TipoPessoa tipoPessoa;
}
