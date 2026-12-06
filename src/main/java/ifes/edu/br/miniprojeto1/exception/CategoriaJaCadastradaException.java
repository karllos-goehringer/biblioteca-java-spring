package ifes.edu.br.miniprojeto1.exception;

public class CategoriaJaCadastradaException extends RegraNegocioException {
    public CategoriaJaCadastradaException(String nome) {
        super("Já existe uma categoria com o nome " + nome);
    }
}
