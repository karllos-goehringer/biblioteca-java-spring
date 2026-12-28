package ifes.edu.br.miniprojeto1.service.regra;

import ifes.edu.br.miniprojeto1.dto.LeitorRequest;

public interface RegraCadastroLeitor {
    void validarCadastro(LeitorRequest request);

    void validarAtualizacao(Long id, LeitorRequest request);
}
