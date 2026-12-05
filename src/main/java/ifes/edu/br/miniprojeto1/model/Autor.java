package ifes.edu.br.miniprojeto1.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "autor")
@Getter
@Setter
@NoArgsConstructor
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "autor_id")
    private Long id;

    @Column(name = "nome_autor", nullable = false, length = 100)
    private String nome;

    @Column(name = "nacionalidade", length = 40)
    private String nacionalidade;

    @Column(name = "biografia_autor", length = 1500)
    private String biografia;
}
