package ifes.edu.br.miniprojeto1.service;

import ifes.edu.br.miniprojeto1.dto.MultaResponse;
import ifes.edu.br.miniprojeto1.dto.filtro.MultaFiltro;
import ifes.edu.br.miniprojeto1.exception.MultaNaoEncontradaException;
import ifes.edu.br.miniprojeto1.mapper.MultaMapper;
import ifes.edu.br.miniprojeto1.model.Multa;
import ifes.edu.br.miniprojeto1.repository.MultaRepository;
import ifes.edu.br.miniprojeto1.repository.spec.MultaSpecs;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MultaService {

    private final MultaRepository multaRepository;
    private final MultaMapper multaMapper;
    private final Clock clock;

    public Page<MultaResponse> listar(MultaFiltro filtro, Pageable pageable) {
        Specification<Multa> specification = Specification.allOf(
                MultaSpecs.emprestimoIgual(filtro.emprestimoId()),
                MultaSpecs.leitorIgual(filtro.leitorId()));
        return multaRepository.findAll(specification, pageable).map(multaMapper::toResponse);
    }

    public MultaResponse buscarPorId(Long id) {
        return multaMapper.toResponse(carregar(id));
    }

    @Transactional
    public MultaResponse pagar(Long id) {
        Multa multa = carregar(id);
        multa.pagar(LocalDate.now(clock));
        return multaMapper.toResponse(multa);
    }

    private Multa carregar(Long id) {
        return multaRepository.findById(id)
                .orElseThrow(() -> new MultaNaoEncontradaException(id));
    }
}
