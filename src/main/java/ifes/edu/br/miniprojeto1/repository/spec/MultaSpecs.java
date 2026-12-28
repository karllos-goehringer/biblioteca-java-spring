package ifes.edu.br.miniprojeto1.repository.spec;

import ifes.edu.br.miniprojeto1.model.Multa;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

public final class MultaSpecs {

    private MultaSpecs() {
    }

    public static Specification<Multa> emprestimoIgual(Long emprestimoId) {
        return (raiz, consulta, cb) -> Objects.isNull(emprestimoId)
                ? null
                : cb.equal(raiz.get("emprestimo").get("id"), emprestimoId);
    }

    public static Specification<Multa> leitorIgual(Long leitorId) {
        return (raiz, consulta, cb) -> Objects.isNull(leitorId)
                ? null
                : cb.equal(raiz.get("leitor").get("id"), leitorId);
    }
}
