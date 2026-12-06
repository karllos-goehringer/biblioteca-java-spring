package ifes.edu.br.miniprojeto1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record EnderecoRequest(
        @NotBlank(message = "logradouro é obrigatório")
        @Size(max = 150, message = "logradouro deve ter no máximo 150 caracteres")
        String logradouro,

        @NotBlank(message = "cidade é obrigatória")
        @Size(max = 100, message = "cidade deve ter no máximo 100 caracteres")
        String cidade,

        @NotNull(message = "uf é obrigatória")
        @Pattern(regexp = "[A-Z]{2}", message = "uf deve ter 2 letras maiúsculas")
        String uf,

        @NotNull(message = "cep é obrigatório")
        @Pattern(regexp = "\\d{5}-?\\d{3}", message = "cep deve estar no formato 00000-000 ou 00000000")
        String cep
) {
}
