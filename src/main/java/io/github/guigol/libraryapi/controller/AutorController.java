package io.github.guigol.libraryapi.controller;

import io.github.guigol.libraryapi.controller.dto.AutorDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/autores")
// http://localhost:8080/autores
public class AutorController {

    @PostMapping
    public ResponseEntity cadastrar(@RequestBody AutorDTO autor){
        return ResponseEntity.ok(autor);
    }
}
