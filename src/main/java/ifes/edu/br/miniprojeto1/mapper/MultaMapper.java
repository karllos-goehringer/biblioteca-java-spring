package ifes.edu.br.miniprojeto1.mapper;

import ifes.edu.br.miniprojeto1.dto.MultaResponse;
import ifes.edu.br.miniprojeto1.model.Multa;
import ifes.edu.br.miniprojeto1.model.MultaAvaria;
import ifes.edu.br.miniprojeto1.model.NivelDegradacao;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class MultaMapper {

    public MultaResponse toResponse(Multa multa) {
        NivelDegradacao nivel = Optional.of(multa)
                .filter(MultaAvaria.class::isInstance)
                .map(MultaAvaria.class::cast)
                .map(MultaAvaria::getNivelDegradacao)
                .orElse(null);

        return new MultaResponse(multa.getId(), multa.getDataMulta(), multa.getDataPagamentoMulta(),
                multa.getValorMulta(), nivel);
    }

    public List<MultaResponse> toResponseList(List<Multa> multas) {
        return Optional.ofNullable(multas).orElse(List.of())
                .stream().map(this::toResponse).toList();
    }
}
