package ifes.edu.br.miniprojeto1.exception;

public class CategoriaNaoEncontradaException extends RecursoNaoEncontradoException {
    public CategoriaNaoEncontradaException(Long id) {
        super("Categoria com id " + id + " não encontrada");
    }
}
