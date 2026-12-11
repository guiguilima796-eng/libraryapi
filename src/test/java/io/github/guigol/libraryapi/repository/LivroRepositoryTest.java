package io.github.guigol.libraryapi.repository;

import io.github.guigol.libraryapi.Genero;
import io.github.guigol.libraryapi.model.Autor;
import io.github.guigol.libraryapi.model.Livro;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class LivroRepositoryTest {
    @Autowired
    LivroRepository livroRepository;
    @Autowired
    AutorRepository autorRepository;

    @Test
    void testSaveLivroTest() {
        // Implement your test logic here
        Livro livro = new Livro();
        livro.setTitulo("Raponzel");
        livro.setIsbn("2137775689");
        livro.setDataPublicacao(java.time.LocalDate.now());
        livro.setGenero(Genero.ROMANCE);
        livro.setPreco(BigDecimal.valueOf(60.00));

        Optional<Autor> autor = autorRepository.findById(UUID.fromString("7a56c9d6-d957-483e-889a-812ef540548c"));

        livro.setAutor(autor.orElse(null));

        livroRepository.save(livro);

        System.out.println("Livro salvo: " + livro.getId() + " - " + livro.getTitulo());
    }

    @Test
    void testSaveLivroCascadeTest() {
        // Implement your test logic here
        Livro livro = new Livro();
        livro.setTitulo("Estrutura de Dados");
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

        System.out.println("Livro salvo: " + livro.getId() + " - " + livro.getTitulo());
    }

    @Test
    void atualizarAutorDoLivroTest() {
        // Implement your test logic here
        Livro livro = livroRepository.findById(UUID.fromString("f50f277c-44cb-4da0-a9b6-7423f2e1fb8a")).orElse(null);

        if (livro != null) {
            Autor autor = autorRepository.findById(UUID.fromString("430f56d4-40cf-4263-8c75-8888ee0315ac")).orElse(null);
            livro.setAutor(autor);
            livroRepository.save(livro);

            System.out.println("Autor do livro atualizado: " + livro.getId() + " - " + livro.getTitulo());
        } else {
            System.out.println("Livro não encontrado para atualização.");
        }
    }

    @Test
    void deleteApenasLivroTest() {
        // Implement your test logic here
        UUID livroId = UUID.fromString("f50f277c-44cb-4da0-a9b6-7423f2e1fb8a");
        livroRepository.deleteById(livroId);

        System.out.println("Livro deletado: " + livroId);
    }

    @Test
    void deleteLivroCascadeTest() {
        // Implement your test logic here
        UUID livroId = UUID.fromString("0ff1503d-4809-4f6c-a34b-fc579d10b730");
        livroRepository.deleteById(livroId);

        System.out.println("Livro deletado: " + livroId);
    }

    @Test
    void findLivroByTituloTest() {
        // Implement your test logic here
        List<Livro> livros = livroRepository.findByTitulo("Raponzel");
        assertFalse(livros.isEmpty());
        System.out.println("Livros encontrados para o título: " + livros.size());
        for (Livro livro : livros) {
            System.out.println("Livro: " + livro.getId() + " - " + livro.getTitulo());
        }
    }

    @Test
    void findLivroByIsbnTest() {
        // Implement your test logic here
        List<Livro> livros = livroRepository.findByIsbn("2137775689");
        assertFalse(livros.isEmpty());
        System.out.println("Livros encontrados para o ISBN: " + livros.size());
        for (Livro livro : livros) {
            System.out.println("Livro: " + livro.getId() + " - " + livro.getTitulo() + " - " + livro.getIsbn());
        }
    }

    @Test
    void findLivroByAutorTest() {
        Autor autor = autorRepository.findById(UUID.fromString("7a56c9d6-d957-483e-889a-812ef540548c")).orElse(null);
        // Implement your test logic here
        List<Livro> livros = livroRepository.findByAutor(autor);
        if (livros.isEmpty()) {
            fail("Nenhum livro encontrado para o autor especificado.");
        }
        System.out.println("Livros encontrados para o autor: " + livros.size());
        for (Livro livro : livros) {
            System.out.println("Livro: " + livro.getId() + " - " + livro.getTitulo());
        }
    }

    @Test
    void findLivroByData_publicacaoTest() {
        // Implement your test logic here
        List<Livro> livros = livroRepository.findByDataPublicacao(java.time.LocalDate.of(2026, 12, 7));
        assertFalse(livros.isEmpty());
        System.out.println("Livros encontrados para a data de publicação: " + livros.size());
        for (Livro livro : livros) {
            System.out.println("Livro: " + livro.getId() + " - " + livro.getTitulo() + " - " + livro.getDataPublicacao());
        }
    }

    @Test
    void listarNomesDiferentesDeLivrosTest() {
        // Implement your test logic here
        List<String> nomes = livroRepository.listarNomesDiferentesDeLivros();
        assertFalse(nomes.isEmpty());
        System.out.println("Nomes de livros diferentes: " + nomes.size());
        for (String nome : nomes) {
            System.out.println("Nome: " + nome);
        }
    }

    @Test
    void findDistinctAutorByTituloTest() {
        // Implement your test logic here
        List<Autor> autores = livroRepository.findDistinctAutorByTitulo("Raponzel");
        assertFalse(autores.isEmpty());
        System.out.println("Autores distintos encontrados para o título: " + autores.size());
        for (Autor autor : autores) {
            System.out.println("Autor: " + autor.getId() + " - " + autor.getNome());
        }
    }

    @Test
    void listarLivrosTest() {
        // Implement your test logic here
        List<Livro> livros = livroRepository.ListarLivros();
        assertFalse(livros.isEmpty());
        System.out.println("Livros encontrados: " + livros.size());
        for (Livro livro : livros) {
            System.out.println("Livro: " + livro.getId() + " - " + livro.getTitulo() + " - " + livro.getGenero());
        }
    }

    @Test
    void deleteByGeneroTest() {
        // Implement your test logic here
        var genero = Genero.ROMANCE;
        livroRepository.deleteByGenero(genero);
        System.out.println("Livros com gênero '" + genero + "' foram deletados.");
    }

    @Test
    void updateDataPublicacaoTest() {
        // Implement your test logic here
        var id = UUID.fromString("a57bd9b6-8ebc-4666-999f-a7aa66eceed5");
        var novaDataPublicacao = java.time.LocalDate.of(2015, 12, 7);
        livroRepository.updateDataPublicacaoById(novaDataPublicacao, id);
        System.out.println("Data de publicação atualizada para o livro com ID '" + id + "'.");
    }

}