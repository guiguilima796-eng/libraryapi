package io.github.guigol.libraryapi.controller.dto;

import io.github.guigol.libraryapi.model.Autor;

import java.time.LocalDate;

public record AutorDTO(String nome, LocalDate dataNascimento, String nacionalidade) {

    public Autor mapearParaAutor() {
        Autor autor = new Autor();
        autor.setNome(nome);
        autor.setData_nascimento(dataNascimento);
        autor.setNacionalidade(nacionalidade);
        return autor;
    }
}
