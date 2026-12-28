package ifes.edu.br.miniprojeto1.service;

import ifes.edu.br.miniprojeto1.dto.AutorRequest;
import ifes.edu.br.miniprojeto1.dto.AutorResponse;
import ifes.edu.br.miniprojeto1.exception.AutorNaoEncontradoException;
import ifes.edu.br.miniprojeto1.mapper.AutorMapper;
import ifes.edu.br.miniprojeto1.model.Autor;
import ifes.edu.br.miniprojeto1.repository.AutorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AutorService {

    private final AutorRepository autorRepository;
    private final AutorMapper autorMapper;

    public Page<AutorResponse> listar(String nome, Pageable pageable) {
        Page<Autor> autores = Optional.ofNullable(nome)
                .map(filtro -> autorRepository.findByNomeContainingIgnoreCase(filtro, pageable))
                .orElseGet(() -> autorRepository.findAll(pageable));
        return autores.map(autorMapper::toResponse);
    }

    public AutorResponse buscarPorId(Long id) {
        return autorRepository.findById(id)
                .map(autorMapper::toResponse)
                .orElseThrow(() -> new AutorNaoEncontradoException(id));
    }

    @Transactional
    public AutorResponse criar(AutorRequest request) {
        return autorMapper.toResponse(autorRepository.save(autorMapper.toEntity(request)));
    }
}
