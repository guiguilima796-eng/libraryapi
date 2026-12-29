package io.github.guigol.libraryapi.controller;

import io.github.guigol.libraryapi.controller.dto.AutorDTO;
import io.github.guigol.libraryapi.controller.dto.ErroResposta;
import io.github.guigol.libraryapi.exceptions.OperacaoNaoPermitida;
import io.github.guigol.libraryapi.exceptions.RegistroDuplicadoExcepition;
import io.github.guigol.libraryapi.model.Autor;
import io.github.guigol.libraryapi.service.AutorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/autores")
@RequiredArgsConstructor
// http://localhost:8080/autores
public class AutorController {

    private final AutorService autorService;

    @PostMapping
    public ResponseEntity<Object> cadastrarAutor(@RequestBody @Valid AutorDTO autor) {
        try {
            Autor autorEntity = autor.mapearParaAutor();
            autorService.salvar(autorEntity);

            URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(autorEntity.getId()).toUri();
            return ResponseEntity.created(location).build();
        }catch (RegistroDuplicadoExcepition e) {
            var erroDTO = ErroResposta.conflito(e.getMessage());
            return ResponseEntity.status(erroDTO.status()).body(erroDTO);
        }
    }

    @GetMapping
    public ResponseEntity<List<AutorDTO>> pesquisar(
            @RequestParam(value = "nome",required = false) String nome,
            @RequestParam(value = "nacionalidade",required = false) String nacionalidade) {

        List<AutorDTO> autores = autorService.pesquisarByExample(nome, nacionalidade).stream()
                .map(a -> new AutorDTO(a.getId(), a.getNome(), a.getDataNascimento(), a.getNacionalidade()))
                .toList();
        return ResponseEntity.ok().body(autores);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> atualizarAutor(@PathVariable String id,@RequestBody @Valid AutorDTO autor) {
        try {
            UUID idAutor = UUID.fromString(id);
            if (autorService.buscarAutorPorId(idAutor).isEmpty()) {
                return ResponseEntity.notFound().build();
            }

            Autor autorEntity = autor.mapearParaAutor();
            autorService.buscarAutorPorId(idAutor).ifPresent(existingAutor -> {
                autorEntity.setId(existingAutor.getId());
                autorEntity.setData_cadastro(existingAutor.getData_cadastro());
            });

            autorService.atualizarAutor(autorEntity);

            return ResponseEntity.noContent().build();
        }catch (RegistroDuplicadoExcepition e) {
            var erroDTO = ErroResposta.conflito(e.getMessage());
            return ResponseEntity.status(erroDTO.status()).body(erroDTO);
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<AutorDTO> buscarAutor(@PathVariable String id) {
        var idAutor = UUID.fromString(id);
        Optional<Autor> autorOptional = autorService.buscarAutorPorId(idAutor);
        if (autorOptional.isPresent()) {
            Autor autor = autorOptional.get();
            AutorDTO autorDTO = new AutorDTO(autor.getId(), autor.getNome(), autor.getDataNascimento(), autor.getNacionalidade());
            return ResponseEntity.ok().body(autorDTO);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Object> deletarAutor(@PathVariable String id) {
        try {
            var idAutor = UUID.fromString(id);
            Optional<Autor> autorOptional = autorService.buscarAutorPorId(idAutor);
            if (autorOptional.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            autorService.deletarAutor(idAutor);
            return ResponseEntity.noContent().build();
        } catch (OperacaoNaoPermitida e) {
            var erroDTO = ErroResposta.respostaPadrao(e.getMessage());
            return ResponseEntity.status(erroDTO.status()).body(erroDTO);
        }
    }

}
