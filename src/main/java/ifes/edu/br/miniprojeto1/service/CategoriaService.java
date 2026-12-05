package ifes.edu.br.miniprojeto1.service;

import ifes.edu.br.miniprojeto1.dto.CategoriaRequest;
import ifes.edu.br.miniprojeto1.dto.CategoriaResponse;
import ifes.edu.br.miniprojeto1.exception.CategoriaNaoEncontradaException;
import ifes.edu.br.miniprojeto1.mapper.CategoriaMapper;
import ifes.edu.br.miniprojeto1.model.Categoria;
import ifes.edu.br.miniprojeto1.repository.CategoriaRepository;
import ifes.edu.br.miniprojeto1.service.regra.RegraCadastroCategoria;
import ifes.edu.br.miniprojeto1.service.regra.RegraRemocaoCategoria;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final CategoriaMapper categoriaMapper;
    private final List<RegraCadastroCategoria> regrasCadastro;
    private final List<RegraRemocaoCategoria> regrasRemocao;

    public Page<CategoriaResponse> listar(Pageable pageable) {
        return categoriaRepository.findAll(pageable).map(categoriaMapper::toResponse);
    }

    @Transactional
    public CategoriaResponse criar(CategoriaRequest request) {
        regrasCadastro.forEach(regra -> regra.validar(request));               // RN11
        return categoriaMapper.toResponse(categoriaRepository.save(categoriaMapper.toEntity(request)));
    }

    @Transactional
    public void remover(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new CategoriaNaoEncontradaException(id));   // RN10
        regrasRemocao.forEach(regra -> regra.validar(categoria));              // RN11
        categoriaRepository.delete(categoria);
    }
}
