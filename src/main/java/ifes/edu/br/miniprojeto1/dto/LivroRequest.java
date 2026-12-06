package ifes.edu.br.miniprojeto1.dto;

import jakarta.validation.constraints.*;

import java.util.List;

public record LivroRequest(
        @NotBlank(message = "titulo é obrigatório")
        @Size(max = 150, message = "titulo deve ter no máximo 150 caracteres")
        String titulo,

        @NotNull(message = "categoriaId é obrigatório")
        Long categoriaId,

        @NotEmpty(message = "autoresIds deve ter ao menos um autor")
        List<@NotNull(message = "autoresIds não aceita valor nulo") Long> autoresIds,

        @NotBlank(message = "isbn é obrigatório")
        @Pattern(regexp = "\\d{13}", message = "isbn deve conter exatamente 13 dígitos numéricos")
        String isbn,

        @NotNull(message = "anoPublicacao é obrigatório")
        @Min(value = 1450, message = "anoPublicacao deve ser a partir de 1450")
        Integer anoPublicacao,

        @NotNull(message = "quantidadeTotal é obrigatória")
        @Positive(message = "quantidadeTotal deve ser maior que zero")
        Integer quantidadeTotal
) {
}
