package ifes.edu.br.miniprojeto1.controller;

import ifes.edu.br.miniprojeto1.dto.MultaResponse;
import ifes.edu.br.miniprojeto1.dto.filtro.MultaFiltro;
import ifes.edu.br.miniprojeto1.service.MultaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/multas")
@RequiredArgsConstructor
public class MultaController {

    private final MultaService multaService;

    @GetMapping
    public PagedModel<MultaResponse> listar(
            @ModelAttribute MultaFiltro filtro,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return new PagedModel<>(multaService.listar(filtro, pageable));
    }

    @GetMapping("/{id}")
    public MultaResponse buscarPorId(@PathVariable Long id) {
        return multaService.buscarPorId(id);
    }

    @PostMapping("/{id}/pagamento")
    public MultaResponse pagar(@PathVariable Long id) {
        return multaService.pagar(id);
    }
}
