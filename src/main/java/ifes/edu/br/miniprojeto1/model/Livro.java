package ifes.edu.br.miniprojeto1.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name="livros")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="titulo",nullable = false)
    private String titulo;
    @Column(name="autor",nullable = false)
    private String autor;
    @Column(name="isbn",nullable = false, unique = true, length = 13)
    private String isbn; //13 digitos e unico
    @Column(name="ano_publicacao",nullable = false)
    private Integer anoPublicacao;
    @Column(name = "quantidade_total", nullable = false)
    private Integer quantidadeTotal;

}
