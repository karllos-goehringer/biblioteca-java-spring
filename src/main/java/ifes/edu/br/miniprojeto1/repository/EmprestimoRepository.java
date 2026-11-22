package ifes.edu.br.miniprojeto1.repository;

import ifes.edu.br.miniprojeto1.model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

// Empréstimo "ativo" = ainda não devolvido (dataDevolucao IS NULL)
public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {

    List<Emprestimo> findByLivroId(Long livroId);

    List<Emprestimo> findByLeitorId(Long leitorId);

    List<Emprestimo> findByDataEmprestimo(LocalDate dataEmprestimo);

    long countByLivroIdAndDataDevolucaoIsNull(Long livroId);

    long countByLeitorIdAndDataDevolucaoIsNull(Long leitorId);

    boolean existsByLivroIdAndDataDevolucaoIsNull(Long livroId);

    boolean existsByLeitorIdAndDataDevolucaoIsNull(Long leitorId);

    boolean existsByLeitorIdAndDataDevolucaoIsNullAndDataPrevistaDevolucaoBefore(Long leitorId, LocalDate hoje);

    List<Emprestimo> findByDataDevolucaoIsNull();

    List<Emprestimo> findByDataDevolucaoIsNotNull();

    List<Emprestimo> findByDataDevolucaoIsNullAndDataPrevistaDevolucaoBefore(LocalDate hoje);
}
