package ifes.edu.br.miniprojeto1.service.regra;

import ifes.edu.br.miniprojeto1.dto.LeitorRequest;
import ifes.edu.br.miniprojeto1.exception.EmailJaCadastradoException;
import ifes.edu.br.miniprojeto1.repository.LeitorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmailUnicoRegra implements RegraCadastroLeitor {

    private final LeitorRepository leitorRepository;

    @Override
    public void validarCadastro(LeitorRequest request) {
        if (leitorRepository.existsByEmailIgnoreCase(request.email())) {
            throw new EmailJaCadastradoException(request.email());
        }
    }

    @Override
    public void validarAtualizacao(Long id, LeitorRequest request) {
        if (leitorRepository.existsByEmailIgnoreCaseAndIdNot(request.email(), id)) {
            throw new EmailJaCadastradoException(request.email());
        }
    }
}
