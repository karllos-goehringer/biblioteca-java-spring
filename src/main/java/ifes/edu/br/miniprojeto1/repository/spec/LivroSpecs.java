package ifes.edu.br.miniprojeto1.repository.spec;

import ifes.edu.br.miniprojeto1.model.Autor;
import ifes.edu.br.miniprojeto1.model.Livro;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Subquery;
import org.springframework.data.jpa.domain.Specification;

import java.util.Objects;

public final class LivroSpecs {

    private LivroSpecs() {
    }

    public static Specification<Livro> tituloContem(String titulo) {
        return (raiz, consulta, cb) -> Objects.isNull(titulo)
                ? null
                : cb.like(cb.lower(raiz.get("titulo")), "%" + titulo.toLowerCase() + "%");
    }

    public static Specification<Livro> autorContem(String nome) {
        return (raiz, consulta, cb) -> {
            if (Objects.isNull(nome)) {
                return null;
            }
            Subquery<Integer> subconsulta = consulta.subquery(Integer.class);
            Join<Livro, Autor> autor = subconsulta.correlate(raiz).join("autores");
            subconsulta.select(cb.literal(1))
                    .where(cb.like(cb.lower(autor.get("nome")), "%" + nome.toLowerCase() + "%"));
            return cb.exists(subconsulta);
        };
    }

    public static Specification<Livro> categoriaIgual(Long categoriaId) {
        return (raiz, consulta, cb) -> Objects.isNull(categoriaId)
                ? null
                : cb.equal(raiz.get("categoria").get("id"), categoriaId);
    }

    public static Specification<Livro> anoIgual(Integer ano) {
        return (raiz, consulta, cb) -> Objects.isNull(ano)
                ? null
                : cb.equal(raiz.get("anoPublicacao"), ano);
    }

    public static Specification<Livro> disponivelIgual(Boolean disponivel) {
        return (raiz, consulta, cb) -> {
            if (Objects.isNull(disponivel)) {
                return null;
            }
            return disponivel
                    ? cb.greaterThan(raiz.get("quantidadeDisponivel"), 0)
                    : cb.equal(raiz.get("quantidadeDisponivel"), 0);
        };
    }
}
