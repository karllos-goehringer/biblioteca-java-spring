package ifes.edu.br.miniprojeto1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaRequest(
        @NotBlank(message = "nome é obrigatório")
        @Size(max = 60, message = "nome deve ter no máximo 60 caracteres")
        String nome,

        @Size(max = 255, message = "descricao deve ter no máximo 255 caracteres")
        String descricao
) {
}
