package ifes.edu.br.miniprojeto1.repository.spec;

import ifes.edu.br.miniprojeto1.model.Leitor;
import ifes.edu.br.miniprojeto1.model.TipoPessoa;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

public final class LeitorSpecs {

    private LeitorSpecs() {
    }

    public static Specification<Leitor> nomeContem(String nome) {
        return (raiz, consulta, cb) -> Objects.isNull(nome)
                ? null
                : cb.like(cb.lower(raiz.get("nome")), "%" + nome.toLowerCase() + "%");
    }

    public static Specification<Leitor> tipoIgual(TipoPessoa tipo) {
        return (raiz, consulta, cb) -> Objects.isNull(tipo)
                ? null
                : cb.equal(raiz.get("tipo"), tipo);
    }
}
