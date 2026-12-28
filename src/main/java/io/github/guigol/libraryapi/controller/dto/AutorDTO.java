package io.github.guigol.libraryapi.controller.dto;

import io.github.guigol.libraryapi.model.Autor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record AutorDTO(
        UUID id,
        @NotBlank(message = "O campo nome é obrigatório")
        String nome,
        @NotNull(message = "O campo dataNascimento é obrigatório")
        LocalDate dataNascimento,
        @NotBlank(message = "O campo nacionalidade é obrigatório")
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
