package ifes.edu.br.miniprojeto1.service.regra;

import ifes.edu.br.miniprojeto1.dto.LivroRequest;
import ifes.edu.br.miniprojeto1.exception.QuantidadeMenorQueEmprestimosAtivosException;
import ifes.edu.br.miniprojeto1.model.StatusEmprestimo;
import ifes.edu.br.miniprojeto1.repository.EmprestimoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
@RequiredArgsConstructor
public class QuantidadeMinimaRegra implements RegraCadastroLivro {

    private final EmprestimoRepository emprestimoRepository;

    @Override
    public void validarCadastro(LivroRequest request) {
    }

    @Override
    public void validarAtualizacao(Long id, LivroRequest request) {
        long ativos = emprestimoRepository.countByLivroIdAndStatus(id, StatusEmprestimo.ATIVO);
        if (request.quantidadeTotal() < ativos) {
            throw new QuantidadeMenorQueEmprestimosAtivosException(id, ativos);
        }
    }
}
