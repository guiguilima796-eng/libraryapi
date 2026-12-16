package io.github.guigol.libraryapi.Service;

import io.github.guigol.libraryapi.Genero;
import io.github.guigol.libraryapi.model.Autor;
import io.github.guigol.libraryapi.model.Livro;
import io.github.guigol.libraryapi.repository.AutorRepository;
import io.github.guigol.libraryapi.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class TransacaoService {
    @Autowired
    private LivroRepository livroRepository;

    @Transactional
    public void realizarTransacao() {
        Livro livro = new Livro();
        livro.setTitulo("a casa assombrada");
        livro.setIsbn("1234567866");
        livro.setDataPublicacao(java.time.LocalDate.now());
        livro.setGenero(Genero.CIENCIA);
        livro.setPreco(BigDecimal.valueOf(89.99));

        Autor autor = new Autor();
        autor.setNome("João da Silva");
        autor.setNacionalidade("Potuguês");
        autor.setData_nascimento(java.time.LocalDate.of(1987, 10, 10));

        livro.setAutor(autor);

        livroRepository.save(livro);

        if(autor.getNome().equals("João da Silva")) {
            throw new RuntimeException("Erro simulado para testar a transação-Rollback");
        }

    }

    @Transactional
    public void atualizacaoSemAtualizar(){
        Livro livro = livroRepository.findById(java.util.UUID.fromString("7e7e87b5-2f9d-4255-9c94-2d500ee3d1f5")).orElse(null);

        livro.setDataPublicacao(LocalDate.of(2023, 10, 10));
    }
}
