package io.github.guigol.libraryapi.controller;

import io.github.guigol.libraryapi.controller.dto.AutorDTO;
import io.github.guigol.libraryapi.model.Autor;
import io.github.guigol.libraryapi.service.AutorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/autores")
// http://localhost:8080/autores
public class AutorController {

    private final AutorService autorService;

    public AutorController(AutorService autorService) {
        this.autorService = autorService;
    }

    @PostMapping
    public ResponseEntity cadastrarAutor(@RequestBody AutorDTO autor){
        Autor autorSalvo = autorService.salvar(autor.mapearParaAutor());
        return ResponseEntity.ok(autorSalvo);
    }
}
