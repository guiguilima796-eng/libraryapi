package io.github.guigol.libraryapi.validator;

import io.github.guigol.libraryapi.exceptions.RegistroDuplicadoExcepition;
import io.github.guigol.libraryapi.model.Autor;
import io.github.guigol.libraryapi.repository.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AutorValidator {
    @Autowired
    private AutorRepository autorRepository;

    public AutorValidator(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public void validar(Autor autor) {
        if (existeAutorCadastrado(autor)) {
            throw new RegistroDuplicadoExcepition("Já existe um autor cadastrado com o mesmo nome,nacionalidade e data de nascimento.");
        }
    }

    public boolean existeAutorCadastrado(Autor autor) {
        Optional<Autor> autorEncontrado = autorRepository.findByNomeAndNacionalidadeAndDataNascimento(autor.getNome(), autor.getNacionalidade(), autor.getDataNascimento());

        if (autor.getId() == null) {
            return autorEncontrado.isPresent();
        }
        return autorEncontrado.isPresent() && !autor.getId().equals(autorEncontrado.get().getId());
    }
}
