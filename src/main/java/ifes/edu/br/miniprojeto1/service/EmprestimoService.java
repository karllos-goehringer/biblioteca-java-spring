package ifes.edu.br.miniprojeto1.service;

import ifes.edu.br.miniprojeto1.dto.EmprestimoRequest;
import ifes.edu.br.miniprojeto1.dto.EmprestimoResponse;
import ifes.edu.br.miniprojeto1.dto.filtro.EmprestimoFiltro;
import ifes.edu.br.miniprojeto1.exception.EmprestimoNaoEncontradoException;
import ifes.edu.br.miniprojeto1.exception.LeitorNaoEncontradoException;
import ifes.edu.br.miniprojeto1.exception.LivroNaoEncontradoException;
import ifes.edu.br.miniprojeto1.mapper.EmprestimoMapper;
import ifes.edu.br.miniprojeto1.model.Emprestimo;
import ifes.edu.br.miniprojeto1.model.Leitor;
import ifes.edu.br.miniprojeto1.model.Livro;
import ifes.edu.br.miniprojeto1.model.MultaAtraso;
import ifes.edu.br.miniprojeto1.model.StatusEmprestimo;
import ifes.edu.br.miniprojeto1.model.TipoPessoa;
import ifes.edu.br.miniprojeto1.repository.EmprestimoRepository;
import ifes.edu.br.miniprojeto1.repository.LeitorRepository;
import ifes.edu.br.miniprojeto1.repository.LivroRepository;
import ifes.edu.br.miniprojeto1.repository.MultaRepository;
import ifes.edu.br.miniprojeto1.repository.spec.EmprestimoSpecs;
import ifes.edu.br.miniprojeto1.service.regra.RegraEmprestimo;
import ifes.edu.br.miniprojeto1.service.strategy.PoliticaEmprestimo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final MultaRepository multaRepository;
    private final LivroRepository livroRepository;
    private final LeitorRepository leitorRepository;
    private final EmprestimoMapper emprestimoMapper;
    private final Clock clock;
    private final Map<TipoPessoa, PoliticaEmprestimo> politicas;
    private final List<RegraEmprestimo> regras;

    public EmprestimoService(EmprestimoRepository emprestimoRepository,
                             MultaRepository multaRepository,
                             LivroRepository livroRepository,
                             LeitorRepository leitorRepository,
                             EmprestimoMapper emprestimoMapper,
                             Clock clock,
                             List<PoliticaEmprestimo> politicas,
                             List<RegraEmprestimo> regras) {
        this.emprestimoRepository = emprestimoRepository;
        this.multaRepository = multaRepository;
        this.livroRepository = livroRepository;
        this.leitorRepository = leitorRepository;
        this.emprestimoMapper = emprestimoMapper;
        this.clock = clock;
        this.politicas = politicas.stream()
                .collect(Collectors.toMap(PoliticaEmprestimo::tipo, Function.identity()));
        this.regras = regras;
    }

    public Page<EmprestimoResponse> listar(EmprestimoFiltro filtro, Pageable pageable) {
        LocalDate hoje = hoje();
        Specification<Emprestimo> specification = Specification.allOf(
                EmprestimoSpecs.leitorIgual(filtro.leitorId()),
                EmprestimoSpecs.livroIgual(filtro.livroId()),
                EmprestimoSpecs.dataEmprestimoIgual(filtro.data()),
                EmprestimoSpecs.statusIgual(filtro.status()));
        return emprestimoRepository.findAll(specification, pageable)
                .map(emprestimo -> emprestimoMapper.toResponse(emprestimo, hoje));
    }

    public Page<EmprestimoResponse> listarAtrasados(Pageable pageable) {
        LocalDate hoje = hoje();
        return emprestimoRepository
                .findByStatusAndDataPrevistaDevolucaoBefore(StatusEmprestimo.ATIVO, hoje, pageable)
                .map(emprestimo -> emprestimoMapper.toResponse(emprestimo, hoje));
    }

    public EmprestimoResponse buscarPorId(Long id) {
        return emprestimoMapper.toResponse(carregar(id), hoje());
    }

    @Transactional
    public EmprestimoResponse emprestar(EmprestimoRequest request) {
        Livro livro = livroRepository.findById(request.livroId())
                .orElseThrow(() -> new LivroNaoEncontradoException(request.livroId()));    // RN10
        Leitor leitor = leitorRepository.findById(request.leitorId())
                .orElseThrow(() -> new LeitorNaoEncontradoException(request.leitorId()));  // RN10
        PoliticaEmprestimo politica = politicas.get(leitor.getTipo());
        LocalDate hoje = hoje();

        regras.forEach(regra -> regra.validar(livro, leitor, politica, hoje)); // RN03, RN04, RN05

        livro.retirarExemplar();                                               // RN03 e RN14 (@Version)
        LocalDate dataPrevista = hoje.plusDays(politica.prazoEmDias());       // RN06
        Emprestimo emprestimo = emprestimoRepository.save(
                emprestimoMapper.toEntity(livro, leitor, hoje, dataPrevista));
        return emprestimoMapper.toResponse(emprestimo, hoje);
    }

    @Transactional
    public EmprestimoResponse devolver(Long id) {
        Emprestimo emprestimo = carregar(id);
        PoliticaEmprestimo politica = politicas.get(emprestimo.getLeitor().getTipo());
        LocalDate hoje = hoje();

        emprestimo.devolver(hoje);                                             // RN08
        emprestimo.getLivro().devolverExemplar();                              // RN03
        long diasAtraso = emprestimo.diasAtraso(hoje);
        Optional.of(politica.calcularMulta(diasAtraso))                        // RN07
                .filter(valor -> valor.signum() > 0)
                .ifPresent(valor -> registrarMultaAtraso(emprestimo, diasAtraso, valor, hoje));
        return emprestimoMapper.toResponse(emprestimo, hoje);
    }

    private void registrarMultaAtraso(Emprestimo emprestimo, long diasAtraso, BigDecimal valor, LocalDate hoje) {
        MultaAtraso multa = new MultaAtraso();
        multa.setEmprestimo(emprestimo);
        multa.setLeitor(emprestimo.getLeitor());
        multa.setDataMulta(hoje);
        multa.setDiasAtraso(diasAtraso);
        multa.setValorMulta(valor);
        multaRepository.save(multa);
    }

    private Emprestimo carregar(Long id) {
        return emprestimoRepository.findById(id)
                .orElseThrow(() -> new EmprestimoNaoEncontradoException(id));
    }

    private LocalDate hoje() {
        return LocalDate.now(clock);
    }
}
