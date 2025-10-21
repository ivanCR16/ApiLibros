package com.libros.Libros.Libro;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/libro") // Mapeo base para todos los endpoints de este controlador
public class LibroController {
    @Autowired
    private LibroRepository libroRepository;

    @GetMapping
    public ResponseEntity<Iterable<Libro>> findAll() {
        return ResponseEntity.ok(libroRepository.findAll());
    }

    @GetMapping("/{idLibro}")
    public ResponseEntity<Libro> findById(@PathVariable Long idLibro) {
        Optional<Libro> libro = libroRepository.findById(idLibro);
        if (libro.isPresent()) {
            return ResponseEntity.ok(libro.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Libro> create(@RequestBody Libro libro, UriComponentsBuilder ucb) {
        Libro createLibro = libroRepository.save(libro);
        URI uri = ucb
                .path("/libro/{id}")
                .buildAndExpand(createLibro.getIdLibro())
                .toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping("/{idLibro}")
    public ResponseEntity<Void> update(@PathVariable Long idLibro, @RequestBody Libro libroAct) {
        Libro libroAnt = libroRepository.findById(idLibro).get();
        System.out.println(libroAnt);
        if(libroAnt != null) {
            libroAct.setIdLibro(libroAnt.getIdLibro());
            libroRepository.save(libroAct);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{idLibro}")
    public ResponseEntity<Void> delete(@PathVariable Long idLibro) {
        if (libroRepository.findById(idLibro).get() != null) {
            libroRepository.deleteById(idLibro);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}