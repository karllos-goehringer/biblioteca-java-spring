package ifes.edu.br.miniprojeto1.dto;

public record EnderecoResponse(
        String logradouro,
        String cidade,
        String uf,
        String cep
) {
}
