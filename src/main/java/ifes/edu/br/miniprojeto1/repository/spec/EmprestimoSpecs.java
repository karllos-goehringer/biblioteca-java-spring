package ifes.edu.br.miniprojeto1.repository.spec;

import ifes.edu.br.miniprojeto1.model.Emprestimo;
import ifes.edu.br.miniprojeto1.model.StatusEmprestimo;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.Objects;

public final class EmprestimoSpecs {

    private EmprestimoSpecs() {
    }

    public static Specification<Emprestimo> leitorIgual(Long leitorId) {
        return (raiz, consulta, cb) -> Objects.isNull(leitorId)
                ? null
                : cb.equal(raiz.get("leitor").get("id"), leitorId);
    }

    public static Specification<Emprestimo> livroIgual(Long livroId) {
        return (raiz, consulta, cb) -> Objects.isNull(livroId)
                ? null
                : cb.equal(raiz.get("livro").get("id"), livroId);
    }

    public static Specification<Emprestimo> dataEmprestimoIgual(LocalDate data) {
        return (raiz, consulta, cb) -> Objects.isNull(data)
                ? null
                : cb.equal(raiz.get("dataEmprestimo"), data);
    }

    public static Specification<Emprestimo> statusIgual(StatusEmprestimo status) {
        return (raiz, consulta, cb) -> Objects.isNull(status)
                ? null
                : cb.equal(raiz.get("status"), status);
    }
}
