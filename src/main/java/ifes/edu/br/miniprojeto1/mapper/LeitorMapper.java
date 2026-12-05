package ifes.edu.br.miniprojeto1.mapper;

import ifes.edu.br.miniprojeto1.dto.EnderecoRequest;
import ifes.edu.br.miniprojeto1.dto.EnderecoResponse;
import ifes.edu.br.miniprojeto1.dto.LeitorRequest;
import ifes.edu.br.miniprojeto1.dto.LeitorResponse;
import ifes.edu.br.miniprojeto1.model.Endereco;
import ifes.edu.br.miniprojeto1.model.Leitor;
import org.springframework.stereotype.Component;

@Component
public class LeitorMapper {

    public Leitor toEntity(LeitorRequest request) {
        Leitor leitor = new Leitor();
        atualizarEntidade(leitor, request);
        return leitor;
    }

    public void atualizarEntidade(Leitor leitor, LeitorRequest request) {
        leitor.setNome(request.nome());
        leitor.setEmail(request.email());
        leitor.setTipo(request.tipo());
        leitor.setEndereco(toEndereco(request.endereco()));
    }

    public LeitorResponse toResponse(Leitor leitor) {
        return new LeitorResponse(leitor.getId(), leitor.getNome(), leitor.getEmail(), leitor.getTipo(),
                toEnderecoResponse(leitor.getEndereco()));
    }

    private Endereco toEndereco(EnderecoRequest request) {
        Endereco endereco = new Endereco();
        endereco.setLogradouro(request.logradouro());
        endereco.setCidade(request.cidade());
        endereco.setUf(request.uf());
        endereco.setCep(request.cep());
        return endereco;
    }

    private EnderecoResponse toEnderecoResponse(Endereco endereco) {
        return new EnderecoResponse(endereco.getLogradouro(), endereco.getCidade(), endereco.getUf(), endereco.getCep());
    }
}
