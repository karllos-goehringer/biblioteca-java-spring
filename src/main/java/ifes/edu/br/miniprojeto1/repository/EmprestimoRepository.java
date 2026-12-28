package ifes.edu.br.miniprojeto1.repository;

import ifes.edu.br.miniprojeto1.dto.LivroRanking;
import ifes.edu.br.miniprojeto1.model.Emprestimo;
import ifes.edu.br.miniprojeto1.model.StatusEmprestimo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long>, JpaSpecificationExecutor<Emprestimo> {

    @Override
    @EntityGraph(attributePaths = {"livro", "leitor"})
    Page<Emprestimo> findAll(Specification<Emprestimo> specification, Pageable pageable);

    @EntityGraph(attributePaths = {"livro", "leitor"})
    Page<Emprestimo> findByStatusAndDataPrevistaDevolucaoBefore(StatusEmprestimo status, LocalDate hoje, Pageable pageable);

    long countByLivroIdAndStatus(Long livroId, StatusEmprestimo status);

    long countByLeitorIdAndStatus(Long leitorId, StatusEmprestimo status);

    boolean existsByLivroIdAndStatus(Long livroId, StatusEmprestimo status);

    boolean existsByLeitorIdAndStatus(Long leitorId, StatusEmprestimo status);

    boolean existsByLeitorIdAndStatusAndDataPrevistaDevolucaoBefore(Long leitorId, StatusEmprestimo status, LocalDate hoje);

    @Query("""
            select new ifes.edu.br.miniprojeto1.dto.LivroRanking(l.id, l.titulo, count(e))
            from Emprestimo e join e.livro l
            group by l.id, l.titulo
            order by count(e) desc, l.titulo asc
            """)
    List<LivroRanking> buscarMaisEmprestados(Pageable limite);
}
