package ifes.edu.br.miniprojeto1.mapper;

import ifes.edu.br.miniprojeto1.dto.AutorRequest;
import ifes.edu.br.miniprojeto1.dto.AutorResponse;
import ifes.edu.br.miniprojeto1.model.Autor;
import org.springframework.stereotype.Component;

@Component
public class AutorMapper {

    public Autor toEntity(AutorRequest request) {
        Autor autor = new Autor();
        autor.setNome(request.nome());
        autor.setNacionalidade(request.nacionalidade());
        autor.setBiografia(request.biografia());
        return autor;
    }

    public AutorResponse toResponse(Autor autor) {
        return new AutorResponse(autor.getId(), autor.getNome(), autor.getNacionalidade(), autor.getBiografia());
    }
}
