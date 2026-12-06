package ifes.edu.br.miniprojeto1.dto.filtro;

public record LivroFiltro(
        String titulo,
        String autor,
        Long categoriaId,
        Integer ano,
        Boolean disponivel
) {
}
