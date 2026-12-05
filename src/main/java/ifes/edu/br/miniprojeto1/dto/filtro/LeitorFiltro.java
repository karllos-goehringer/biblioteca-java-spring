package ifes.edu.br.miniprojeto1.dto.filtro;

import ifes.edu.br.miniprojeto1.model.TipoPessoa;

public record LeitorFiltro(
        String nome,
        TipoPessoa tipo
) {
}
