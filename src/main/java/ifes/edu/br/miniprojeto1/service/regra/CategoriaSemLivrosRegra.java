package ifes.edu.br.miniprojeto1.service.regra;

import ifes.edu.br.miniprojeto1.exception.CategoriaComLivrosException;
import ifes.edu.br.miniprojeto1.model.Categoria;
import ifes.edu.br.miniprojeto1.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CategoriaSemLivrosRegra implements RegraRemocaoCategoria {

    private final LivroRepository livroRepository;

    @Override
    public void validar(Categoria categoria) {
        if (livroRepository.existsByCategoriaId(categoria.getId())) {
            throw new CategoriaComLivrosException(categoria.getId());
        }
    }
}
