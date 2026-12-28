package io.github.guigol.libraryapi.service;

import io.github.guigol.libraryapi.exceptions.OperacaoNaoPermitida;
import io.github.guigol.libraryapi.model.Autor;
import io.github.guigol.libraryapi.repository.AutorRepository;
import io.github.guigol.libraryapi.validator.AutorValidator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class AutorService {
    private final AutorRepository autorRepository;
    private final AutorValidator autorValidator;

    public AutorService(AutorRepository autorRepository, AutorValidator autorValidator) {
        this.autorRepository = autorRepository;
        this.autorValidator = autorValidator;
    }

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

    public boolean possuiLivrosAssociados(UUID autorId) {
        return autorRepository.findById(autorId)
                .map(autor -> !autor.getLivros().isEmpty())
                .orElse(false);
    }

}
