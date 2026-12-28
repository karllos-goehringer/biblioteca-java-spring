package ifes.edu.br.miniprojeto1.repository;

import ifes.edu.br.miniprojeto1.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    boolean existsByNomeIgnoreCase(String nome);
}



