package ifes.edu.br.miniprojeto1.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@DiscriminatorValue("AVARIA")
@NoArgsConstructor
public class MultaAvaria extends Multa {
    @Enumerated(EnumType.STRING)
    @Column(name = "nivel_degradacao", nullable = true, length = 20)
    private NivelDegradacao nivelDegradacao;
}
