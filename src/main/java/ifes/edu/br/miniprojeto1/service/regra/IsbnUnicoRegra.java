package ifes.edu.br.miniprojeto1.service.regra;

import ifes.edu.br.miniprojeto1.dto.LivroRequest;
import ifes.edu.br.miniprojeto1.exception.IsbnJaCadastradoException;
import ifes.edu.br.miniprojeto1.repository.LivroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(1)
@RequiredArgsConstructor
public class IsbnUnicoRegra implements RegraCadastroLivro {

    private final LivroRepository livroRepository;

    @Override
    public void validarCadastro(LivroRequest request) {
        if (livroRepository.existsByIsbn(request.isbn())) {
            throw new IsbnJaCadastradoException(request.isbn());
        }
    }

    @Override
    public void validarAtualizacao(Long id, LivroRequest request) {
        if (livroRepository.existsByIsbnAndIdNot(request.isbn(), id)) {
            throw new IsbnJaCadastradoException(request.isbn());
        }
    }
}
