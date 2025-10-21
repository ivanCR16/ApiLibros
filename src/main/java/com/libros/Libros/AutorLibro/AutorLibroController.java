
package com.libros.Libros.AutorLibro;

import com.libros.Libros.Autor.Autor;
import com.libros.Libros.Autor.AutorRepository;
import com.libros.Libros.Libro.Libro;
import com.libros.Libros.Libro.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/autor-libro")
public class AutorLibroController {

    @Autowired
    private AutorLibroRepository autorLibroRepository;
    @Autowired
    private AutorRepository autorRepository;
    @Autowired
    private LibroRepository libroRepository;

    @GetMapping
    public ResponseEntity<List<AutorLibro>> findAll() {
        List<AutorLibro> asociaciones = autorLibroRepository.findAll();
        if (asociaciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(asociaciones);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AutorLibro> findById(@PathVariable Long id) {
        return autorLibroRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<AutorLibro> create(@RequestBody AutorLibro autorLibro, UriComponentsBuilder ucb) {
        Optional<Autor> autorOptional = autorRepository.findById(autorLibro.getAutor().getIdAutor());
        Optional<Libro> libroOptional = libroRepository.findById(autorLibro.getLibro().getIdLibro());

        if (!autorOptional.isPresent() || !libroOptional.isPresent()) {
            return ResponseEntity.unprocessableEntity().build();
        }

        autorLibro.setAutor(autorOptional.get());
        autorLibro.setLibro(libroOptional.get());

        AutorLibro createdAutorLibro = autorLibroRepository.save(autorLibro);

        URI location = ucb.path("/autor-libro/{id}")
                .buildAndExpand(createdAutorLibro.getIdAutorLibro())
                .toUri();

        return ResponseEntity.created(location).body(createdAutorLibro);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AutorLibro> update(@PathVariable Long id, @RequestBody AutorLibro autorLibroDetails) {
        Optional<AutorLibro> autorLibroOptional = autorLibroRepository.findById(id);
        if (autorLibroOptional.isPresent()) {
            AutorLibro existingAutorLibro = autorLibroOptional.get();

            existingAutorLibro.setFechaPublicacion(autorLibroDetails.getFechaPublicacion());
            existingAutorLibro.setEdicion(autorLibroDetails.getEdicion());

            AutorLibro updatedAutorLibro = autorLibroRepository.save(existingAutorLibro);

            return ResponseEntity.ok(updatedAutorLibro);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (autorLibroRepository.existsById(id)) {
            autorLibroRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}