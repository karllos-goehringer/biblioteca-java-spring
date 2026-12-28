package ifes.edu.br.miniprojeto1.service.regra;

import ifes.edu.br.miniprojeto1.exception.LivroComEmprestimoAtivoException;
import ifes.edu.br.miniprojeto1.model.Livro;
import ifes.edu.br.miniprojeto1.model.StatusEmprestimo;
import ifes.edu.br.miniprojeto1.repository.EmprestimoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LivroSemEmprestimoAtivoRegra implements RegraRemocaoLivro {

    private final EmprestimoRepository emprestimoRepository;

    @Override
    public void validar(Livro livro) {
        if (emprestimoRepository.existsByLivroIdAndStatus(livro.getId(), StatusEmprestimo.ATIVO)) {
            throw new LivroComEmprestimoAtivoException(livro.getId());
        }
    }
}
