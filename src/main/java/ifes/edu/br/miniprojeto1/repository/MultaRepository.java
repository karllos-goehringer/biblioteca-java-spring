package ifes.edu.br.miniprojeto1.repository;

import ifes.edu.br.miniprojeto1.model.Multa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MultaRepository extends JpaRepository<Multa, Long> {

    List<Multa> findByEmprestimoId(Long emprestimoId);

    List<Multa> findByLeitorId(Long leitorId);
}
