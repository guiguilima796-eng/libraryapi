package io.github.guigol.libraryapi.repository;

import io.github.guigol.libraryapi.Genero;
import io.github.guigol.libraryapi.model.Autor;
import io.github.guigol.libraryapi.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * Repository interface for managing Livro entities.
 * <p>Tests: {@code LivroRepositoryTest}.
 */

public interface LivroRepository extends JpaRepository<Livro, UUID> {

    List<Livro> findByTitulo(String titulo);

    List<Livro> findByAutor(Autor autor);

    List<Livro> findByTituloOrIsbn(String titulo, String isbn);

    List<Livro> findByTituloAndIsbn(String titulo, String isbn);

    List<Livro> findByIsbn(String isbn);

    List<Livro> findByDataPublicacao(LocalDate dataPublicacao);

    @Query("""     
            SELECT l FROM Livro l WHERE l.dataPublicacao BETWEEN :startDate AND :endDate
            """)
    List<Livro> findByDataPublicacaoBetween(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);

    @Query("""     
            SELECT DISTINCT l.titulo FROM Livro l
            """)
    List<String> listarNomesDiferentesDeLivros();

    @Query("""     
            SELECT DISTINCT l.autor FROM Livro l WHERE l.titulo = :titulo
            """)
    List<Autor> findDistinctAutorByTitulo(@Param("titulo") String titulo);

    @Query("""     
            SELECT l FROM Livro l
            """)
    List<Livro> ListarLivros();

    @Modifying
    @Transactional
    @Query("""     
            DELETE FROM Livro l WHERE l.genero = :genero
            """)
    void deleteByGenero(@Param("genero") Genero genero);

    @Modifying
    @Transactional
    @Query("""     
            UPDATE Livro l SET l.dataPublicacao = :dataPublicacao WHERE l.id = :id
            """)
    void updateDataPublicacaoById(@Param("dataPublicacao") LocalDate dataPublicacao, @Param("id") UUID id);

}
