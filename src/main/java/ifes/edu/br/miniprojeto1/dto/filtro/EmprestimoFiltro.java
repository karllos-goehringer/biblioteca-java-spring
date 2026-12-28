package ifes.edu.br.miniprojeto1.dto.filtro;

import ifes.edu.br.miniprojeto1.model.StatusEmprestimo;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public record EmprestimoFiltro(
        Long leitorId,
        Long livroId,
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data,
        StatusEmprestimo status
) {
}
