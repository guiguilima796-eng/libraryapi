package io.github.guigol.libraryapi.service;

import io.github.guigol.libraryapi.exceptions.OperacaoNaoPermitida;
import io.github.guigol.libraryapi.model.Autor;
import io.github.guigol.libraryapi.repository.AutorRepository;
import io.github.guigol.libraryapi.validator.AutorValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AutorService {
    private final AutorRepository autorRepository;
    private final AutorValidator autorValidator;

    public Autor salvar(Autor autor) {
        autorValidator.validar(autor);
        return autorRepository.save(autor);
    }

    public List<Autor> listarAutores() {
        return autorRepository.findAll();
    }

    public Optional<Autor> buscarAutorPorId(UUID id) {
        return autorRepository.findById(id);
    }

    public void  atualizarAutor(Autor autor) {
        autorValidator.validar(autor);
        if (autor.getId() == null) {
            throw new IllegalArgumentException("O ID do autor não pode ser nulo para atualização.");
        }
        autorRepository.save(autor);
    }

    public void deletarAutor(UUID id) {
        if (possuiLivrosAssociados(id)) {
            throw new OperacaoNaoPermitida("Não é possível deletar o autor, pois ele possui livros associados.");
        }
        autorRepository.deleteById(id);
    }

    public List<Autor> pesquisar(String nome, String nacionalidade) {
        if (nome != null && nacionalidade != null) {
            return autorRepository.findByNomeAndNacionalidade(nome, nacionalidade);
        } else if (nome != null) {
            return autorRepository.findByNome(nome);
        } else if (nacionalidade != null) {
            return autorRepository.findByNacionalidade(nacionalidade);
        }
        return autorRepository.findAll();
    }

    public List<Autor> pesquisarByExample(String nome, String nacionalidade) {
        var autor = new Autor();
        autor.setNome(StringUtils.hasText(nome) ? nome.trim() : null);
        autor.setNacionalidade(StringUtils.hasText(nacionalidade) ? nacionalidade.trim() : null);

        ExampleMatcher matcher = ExampleMatcher.matching()
                .withIgnoreCase()
                .withIgnorePaths("id", "data_cadastro", "dataNascimento")
                .withStringMatcher(ExampleMatcher.StringMatcher.CONTAINING);

        return autorRepository.findAll(Example.of(autor, matcher));
    }

    public boolean possuiLivrosAssociados(UUID autorId) {
        return autorRepository.findById(autorId)
                .map(autor -> !autor.getLivros().isEmpty())
                .orElse(false);
    }

}
