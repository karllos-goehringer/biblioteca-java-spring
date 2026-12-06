package ifes.edu.br.miniprojeto1.controller;

import ifes.edu.br.miniprojeto1.dto.LivroRanking;
import ifes.edu.br.miniprojeto1.service.RelatorioService;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/relatorios")
@RequiredArgsConstructor
public class RelatorioController {

    private final RelatorioService relatorioService;

    @GetMapping("/livros-mais-emprestados")
    public List<LivroRanking> livrosMaisEmprestados(
            @RequestParam(defaultValue = "${biblioteca.relatorio.limite-padrao}") @Positive(message = "limite deve ser maior que zero") int limite) {
        return relatorioService.livrosMaisEmprestados(limite);
    }
}
