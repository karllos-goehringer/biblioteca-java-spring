package ifes.edu.br.miniprojeto1.exception;

public class CategoriaComLivrosException extends RegraNegocioException {
    public CategoriaComLivrosException(Long id) {
        super("Categoria com id " + id + " possui livros e não pode ser removida");
    }
}
