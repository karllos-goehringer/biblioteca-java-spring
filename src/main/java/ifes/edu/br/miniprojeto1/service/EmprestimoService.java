package ifes.edu.br.miniprojeto1.service;

import ifes.edu.br.miniprojeto1.dto.EmprestimoRequest;
import ifes.edu.br.miniprojeto1.dto.filtro.CriterioBuscaEmprestimo;
import ifes.edu.br.miniprojeto1.dto.filtro.EmprestimoFiltro;
import ifes.edu.br.miniprojeto1.exception.EmprestimoNaoEncontradoException;
import ifes.edu.br.miniprojeto1.mapper.EmprestimoMapper;
import ifes.edu.br.miniprojeto1.model.Emprestimo;
import ifes.edu.br.miniprojeto1.model.Leitor;
import ifes.edu.br.miniprojeto1.model.Livro;
import ifes.edu.br.miniprojeto1.model.MultaAtraso;
import ifes.edu.br.miniprojeto1.model.TipoPessoa;
import ifes.edu.br.miniprojeto1.repository.EmprestimoRepository;
import ifes.edu.br.miniprojeto1.repository.MultaRepository;
import ifes.edu.br.miniprojeto1.service.busca.BuscaEmprestimo;
import ifes.edu.br.miniprojeto1.service.regra.RegraEmprestimo;
import ifes.edu.br.miniprojeto1.service.strategy.PoliticaEmprestimo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;
    private final MultaRepository multaRepository;
    private final LivroService livroService;
    private final LeitorService leitorService;
    private final EmprestimoMapper emprestimoMapper;
    private final Clock clock;
    private final Map<TipoPessoa, PoliticaEmprestimo> politicas;
    private final Map<CriterioBuscaEmprestimo, BuscaEmprestimo> buscas;
    private final List<RegraEmprestimo> regras;

    public EmprestimoService(EmprestimoRepository emprestimoRepository,
                             MultaRepository multaRepository,
                             LivroService livroService,
                             LeitorService leitorService,
                             EmprestimoMapper emprestimoMapper,
                             Clock clock,
                             List<PoliticaEmprestimo> politicas,
                             List<BuscaEmprestimo> buscas,
                             List<RegraEmprestimo> regras) {
        this.emprestimoRepository = emprestimoRepository;
        this.multaRepository = multaRepository;
        this.livroService = livroService;
        this.leitorService = leitorService;
        this.emprestimoMapper = emprestimoMapper;
        this.clock = clock;
        this.politicas = politicas.stream()
                .collect(Collectors.toMap(PoliticaEmprestimo::tipo, Function.identity()));
        this.buscas = buscas.stream()
                .collect(Collectors.toMap(BuscaEmprestimo::criterio, Function.identity()));
        this.regras = regras;
    }

    public List<Emprestimo> listar(EmprestimoFiltro filtro) {
        return buscas.get(filtro.criterio()).buscar(filtro).stream()
                .sorted(Comparator.comparing(Emprestimo::getId))
                .toList();
    }

    public List<Emprestimo> listarAtrasados() {
        return emprestimoRepository.findByDataDevolucaoIsNullAndDataPrevistaDevolucaoBefore(hoje()).stream()
                .sorted(Comparator.comparing(Emprestimo::getId))
                .toList();
    }

    public Emprestimo buscarPorId(Long id) {
        return emprestimoRepository.findById(id)
                .orElseThrow(() -> new EmprestimoNaoEncontradoException(id));
    }

    public Emprestimo emprestar(EmprestimoRequest request) {
        Livro livro = livroService.buscarPorId(request.livroId());         // RN10
        Leitor leitor = leitorService.buscarPorId(request.leitorId());     // RN10
        PoliticaEmprestimo politica = politicas.get(leitor.getTipoPessoa());
        LocalDate hoje = hoje();

        regras.forEach(regra -> regra.validar(livro, leitor, politica, hoje)); // RN03, RN04, RN05

        LocalDate dataPrevista = hoje.plusDays(politica.prazoEmDias());       // RN06
        Emprestimo emprestimo = emprestimoMapper.toEntity(livro, leitor, hoje, dataPrevista);
        return emprestimoRepository.save(emprestimo);
    }

    public Emprestimo devolver(Long id) {
        Emprestimo emprestimo = buscarPorId(id);
        Leitor leitor = leitorService.buscarPorId(emprestimo.getLeitor().getId());
        PoliticaEmprestimo politica = politicas.get(leitor.getTipoPessoa());
        LocalDate hoje = hoje();

        emprestimo.devolver(hoje);                                             // RN08

        long diasAtraso = emprestimo.diasAtraso(hoje);
        Optional.of(politica.calcularMulta(diasAtraso))                        // RN07
                .filter(valor -> valor.signum() > 0)
                .ifPresent(valor -> registrarMultaAtraso(emprestimo, diasAtraso, valor, hoje));

        return emprestimoRepository.save(emprestimo);
    }

    private void registrarMultaAtraso(Emprestimo emprestimo, long diasAtraso, BigDecimal valor, LocalDate hoje) {
        MultaAtraso multa = new MultaAtraso();
        multa.getEmprestimo().setId(emprestimo.getId());
        multa.getLeitor().setId(emprestimo.getLeitor().getId());
        multa.setDataMulta(hoje);
        multa.setDiasAtraso(diasAtraso);
        multa.setValorMulta(valor);
        emprestimo.adicionarMulta(multaRepository.save(multa));
    }

    private LocalDate hoje() {
        return LocalDate.now(clock);
    }
}
