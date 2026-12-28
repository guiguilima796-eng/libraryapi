package io.github.guigol.libraryapi.controller.dto;

import io.github.guigol.libraryapi.model.Autor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

public record AutorDTO(
        UUID id,
        @NotBlank(message = "O campo nome é obrigatório")
        @Size(min = 3, max = 100, message = "O campo nome deve ter entre 3 e 100 caracteres")
        String nome,
        @NotNull(message = "O campo dataNascimento é obrigatório")
        @Past(message = "O campo dataNascimento deve ser uma data passada")
        LocalDate dataNascimento,
        @NotBlank(message = "O campo nacionalidade é obrigatório")
        @Size(min = 3, max = 50, message = "O campo nacionalidade deve ter entre 3 e 50 caracteres")
        String nacionalidade) {

    public Autor mapearParaAutor() {
        Autor autor = new Autor();
        autor.setId(this.id);
        autor.setNome(this.nome);
        autor.setDataNascimento(this.dataNascimento);
        autor.setNacionalidade(this.nacionalidade);
        return autor;
    }
}
