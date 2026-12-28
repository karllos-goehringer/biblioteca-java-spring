package ifes.edu.br.miniprojeto1.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@DiscriminatorValue("ATRASO")
@NoArgsConstructor
public class MultaAtraso extends Multa {
    @Column(name = "dias_atraso", nullable = true)
    private Long diasAtraso;
}
