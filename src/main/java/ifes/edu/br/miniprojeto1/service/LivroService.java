package ifes.edu.br.miniprojeto1.service;

import ifes.edu.br.miniprojeto1.dto.LivroRequest;
import ifes.edu.br.miniprojeto1.dto.LivroResponse;
import ifes.edu.br.miniprojeto1.dto.filtro.LivroFiltro;
import ifes.edu.br.miniprojeto1.exception.AutorNaoEncontradoException;
import ifes.edu.br.miniprojeto1.exception.CategoriaNaoEncontradaException;
import ifes.edu.br.miniprojeto1.exception.LivroNaoEncontradoException;
import ifes.edu.br.miniprojeto1.mapper.LivroMapper;
import ifes.edu.br.miniprojeto1.model.Autor;
import ifes.edu.br.miniprojeto1.model.Categoria;
import ifes.edu.br.miniprojeto1.model.Livro;
import ifes.edu.br.miniprojeto1.repository.AutorRepository;
import ifes.edu.br.miniprojeto1.repository.CategoriaRepository;
import ifes.edu.br.miniprojeto1.repository.LivroRepository;
import ifes.edu.br.miniprojeto1.repository.spec.LivroSpecs;
import ifes.edu.br.miniprojeto1.service.regra.RegraCadastroLivro;
import ifes.edu.br.miniprojeto1.service.regra.RegraRemocaoLivro;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LivroService {

    private final LivroRepository livroRepository;
    private final CategoriaRepository categoriaRepository;
    private final AutorRepository autorRepository;
    private final LivroMapper livroMapper;
    private final List<RegraCadastroLivro> regrasCadastro;
    private final List<RegraRemocaoLivro> regrasRemocao;

    public Page<LivroResponse> listar(LivroFiltro filtro, Pageable pageable) {
        Specification<Livro> specification = Specification.allOf(
                LivroSpecs.tituloContem(filtro.titulo()),
                LivroSpecs.autorContem(filtro.autor()),
                LivroSpecs.categoriaIgual(filtro.categoriaId()),
                LivroSpecs.anoIgual(filtro.ano()),
                LivroSpecs.disponivelIgual(filtro.disponivel()));
        return livroRepository.findAll(specification, pageable).map(livroMapper::toResponse);
    }

    public LivroResponse buscarPorId(Long id) {
        return livroMapper.toResponse(carregar(id));
    }

    public LivroResponse buscarPorIsbn(String isbn) {
        return livroRepository.findByIsbn(isbn)
                .map(livroMapper::toResponse)
                .orElseThrow(() -> new LivroNaoEncontradoException(isbn));
    }

    @Transactional
    public LivroResponse criar(LivroRequest request) {
        regrasCadastro.forEach(regra -> regra.validarCadastro(request));        // RN01
        Livro livro = livroMapper.toEntity(request,
                carregarCategoria(request.categoriaId()),                       // RN12
                carregarAutores(request.autoresIds()));                         // RN12
        return livroMapper.toResponse(livroRepository.save(livro));
    }

    @Transactional
    public LivroResponse atualizar(Long id, LivroRequest request) {
        Livro livro = carregar(id);                                             // RN10
        regrasCadastro.forEach(regra -> regra.validarAtualizacao(id, request));          // RN01, RN13
        livroMapper.atualizarEntidade(livro, request,                           // dirty checking
                carregarCategoria(request.categoriaId()),                       // RN12
                carregarAutores(request.autoresIds()));                         // RN12
        return livroMapper.toResponse(livro);
    }

    @Transactional
    public void remover(Long id) {
        Livro livro = carregar(id);                                             // RN10
        regrasRemocao.forEach(regra -> regra.validar(livro));                  // RN09
        livroRepository.delete(livro);
    }

    private Livro carregar(Long id) {
        return livroRepository.findById(id)
                .orElseThrow(() -> new LivroNaoEncontradoException(id));
    }

    private Categoria carregarCategoria(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new CategoriaNaoEncontradaException(id));
    }

    private List<Autor> carregarAutores(List<Long> ids) {
        return ids.stream()
                .distinct()
                .map(id -> autorRepository.findById(id)
                        .orElseThrow(() -> new AutorNaoEncontradoException(id)))
                .toList();
    }
}
