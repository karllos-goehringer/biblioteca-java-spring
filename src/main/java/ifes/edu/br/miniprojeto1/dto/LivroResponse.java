package ifes.edu.br.miniprojeto1.dto;

import java.util.List;

public record LivroResponse(
        Long id,
        String titulo,
        String isbn,
        String categoria,
        List<String> autores,
        Integer anoPublicacao,
        Integer quantidadeTotal,
        Integer quantidadeDisponivel
) {
}
