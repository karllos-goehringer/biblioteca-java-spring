package ifes.edu.br.miniprojeto1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AutorRequest(
        @NotBlank(message = "nome é obrigatório")
        @Size(max = 100, message = "nome deve ter no máximo 100 caracteres")
        String nome,

        @Size(max = 40, message = "nacionalidade deve ter no máximo 40 caracteres")
        String nacionalidade,

        @Size(max = 1500, message = "biografia deve ter no máximo 1500 caracteres")
        String biografia
) {
}
