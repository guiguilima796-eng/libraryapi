package io.github.guigol.libraryapi.controller;

import io.github.guigol.libraryapi.controller.dto.AutorDTO;
import io.github.guigol.libraryapi.model.Autor;
import io.github.guigol.libraryapi.service.AutorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/autores")
// http://localhost:8080/autores
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @PostMapping
    public ResponseEntity<Void> cadastrarAutor(@RequestBody AutorDTO autor){
        Autor autorEntity = autor.mapearParaAutor();
        autorService.salvar(autorEntity);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(autorEntity.getId()).toUri();
        return ResponseEntity.created(location).build();
    }
}
