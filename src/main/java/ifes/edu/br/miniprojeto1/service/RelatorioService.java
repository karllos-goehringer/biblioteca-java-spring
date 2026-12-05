package ifes.edu.br.miniprojeto1.service;

import ifes.edu.br.miniprojeto1.dto.LivroRanking;
import ifes.edu.br.miniprojeto1.repository.EmprestimoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RelatorioService {

    private final EmprestimoRepository emprestimoRepository;

    public List<LivroRanking> livrosMaisEmprestados(int limite) {
        return emprestimoRepository.buscarMaisEmprestados(PageRequest.of(0, limite));
    }
}
