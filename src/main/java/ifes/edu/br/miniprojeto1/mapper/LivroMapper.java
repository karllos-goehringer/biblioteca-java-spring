package ifes.edu.br.miniprojeto1.mapper;

import ifes.edu.br.miniprojeto1.dto.LivroRequest;
import ifes.edu.br.miniprojeto1.dto.LivroResponse;
import ifes.edu.br.miniprojeto1.model.Autor;
import ifes.edu.br.miniprojeto1.model.Categoria;
import ifes.edu.br.miniprojeto1.model.Livro;
import org.springframework.stereotype.Component;

import java.util.LinkedHashSet;
import java.util.List;

@Component
public class LivroMapper {

    public Livro toEntity(LivroRequest request, Categoria categoria, List<Autor> autores) {
        Livro livro = new Livro();
        preencher(livro, request, categoria, autores);
        livro.setQuantidadeTotal(request.quantidadeTotal());
        livro.setQuantidadeDisponivel(request.quantidadeTotal());
        return livro;
    }

    public void atualizarEntidade(Livro livro, LivroRequest request, Categoria categoria, List<Autor> autores) {
        preencher(livro, request, categoria, autores);
        livro.alterarQuantidadeTotal(request.quantidadeTotal());
    }

    public LivroResponse toResponse(Livro livro) {
        return new LivroResponse(livro.getId(), livro.getTitulo(), livro.getIsbn(),
                livro.getCategoria().getNome(),
                livro.getAutores().stream().map(Autor::getNome).toList(),
                livro.getAnoPublicacao(), livro.getQuantidadeTotal(), livro.getQuantidadeDisponivel());
    }

    private void preencher(Livro livro, LivroRequest request, Categoria categoria, List<Autor> autores) {
        livro.setTitulo(request.titulo());
        livro.setCategoria(categoria);
        livro.setAutores(new LinkedHashSet<>(autores));
        livro.setIsbn(request.isbn());
        livro.setAnoPublicacao(request.anoPublicacao());
    }
}
