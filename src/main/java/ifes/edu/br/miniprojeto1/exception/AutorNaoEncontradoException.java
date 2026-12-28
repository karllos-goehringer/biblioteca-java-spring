package ifes.edu.br.miniprojeto1.exception;

public class AutorNaoEncontradoException extends RecursoNaoEncontradoException {
    public AutorNaoEncontradoException(Long id) {
        super("Autor com id " + id + " não encontrado");
    }
}
