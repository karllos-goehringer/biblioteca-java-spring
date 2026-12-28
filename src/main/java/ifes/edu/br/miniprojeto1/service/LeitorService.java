package ifes.edu.br.miniprojeto1.service;

import ifes.edu.br.miniprojeto1.dto.LeitorRequest;
import ifes.edu.br.miniprojeto1.dto.LeitorResponse;
import ifes.edu.br.miniprojeto1.dto.filtro.LeitorFiltro;
import ifes.edu.br.miniprojeto1.exception.LeitorNaoEncontradoException;
import ifes.edu.br.miniprojeto1.mapper.LeitorMapper;
import ifes.edu.br.miniprojeto1.model.Leitor;
import ifes.edu.br.miniprojeto1.repository.LeitorRepository;
import ifes.edu.br.miniprojeto1.repository.spec.LeitorSpecs;
import ifes.edu.br.miniprojeto1.service.regra.RegraCadastroLeitor;
import ifes.edu.br.miniprojeto1.service.regra.RegraRemocaoLeitor;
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
public class LeitorService {

    private final LeitorRepository leitorRepository;
    private final LeitorMapper leitorMapper;
    private final List<RegraCadastroLeitor> regrasCadastro;
    private final List<RegraRemocaoLeitor> regrasRemocao;

    public Page<LeitorResponse> listar(LeitorFiltro filtro, Pageable pageable) {
        Specification<Leitor> specification = Specification.allOf(
                LeitorSpecs.nomeContem(filtro.nome()),
                LeitorSpecs.tipoIgual(filtro.tipo()));
        return leitorRepository.findAll(specification, pageable).map(leitorMapper::toResponse);
    }

    public LeitorResponse buscarPorId(Long id) {
        return leitorMapper.toResponse(carregar(id));
    }

    @Transactional
    public LeitorResponse criar(LeitorRequest request) {
        regrasCadastro.forEach(regra -> regra.validarCadastro(request));        // RN02
        return leitorMapper.toResponse(leitorRepository.save(leitorMapper.toEntity(request)));
    }

    @Transactional
    public LeitorResponse atualizar(Long id, LeitorRequest request) {
        Leitor leitor = carregar(id);                                           // RN10
        regrasCadastro.forEach(regra -> regra.validarAtualizacao(id, request));          // RN02
        leitorMapper.atualizarEntidade(leitor, request);                        // dirty checking
        return leitorMapper.toResponse(leitor);
    }

    @Transactional
    public void remover(Long id) {
        Leitor leitor = carregar(id);                                           // RN10
        regrasRemocao.forEach(regra -> regra.validar(leitor));                 // RN09
        leitorRepository.delete(leitor);
    }

    private Leitor carregar(Long id) {
        return leitorRepository.findById(id)
                .orElseThrow(() -> new LeitorNaoEncontradoException(id));
    }
}
