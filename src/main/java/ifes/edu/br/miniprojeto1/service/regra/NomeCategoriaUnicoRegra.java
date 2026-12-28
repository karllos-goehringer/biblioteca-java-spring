package ifes.edu.br.miniprojeto1.service.regra;

import ifes.edu.br.miniprojeto1.dto.CategoriaRequest;
import ifes.edu.br.miniprojeto1.exception.CategoriaJaCadastradaException;
import ifes.edu.br.miniprojeto1.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NomeCategoriaUnicoRegra implements RegraCadastroCategoria {

    private final CategoriaRepository categoriaRepository;

    @Override
    public void validar(CategoriaRequest request) {
        if (categoriaRepository.existsByNomeIgnoreCase(request.nome())) {
            throw new CategoriaJaCadastradaException(request.nome());
        }
    }
}
