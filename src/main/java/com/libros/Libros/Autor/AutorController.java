package com.libros.Libros.Autor;

import com.libros.Libros.Editorial.Editorial;
import com.libros.Libros.Editorial.EditorialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/autor")
public class AutorController {
    @Autowired
    private  AutorRepository autorRepository;

    @Autowired
    private EditorialRepository editorialRepository;

    @GetMapping
    public ResponseEntity<Iterable<Autor>> findAll() {
        return ResponseEntity.ok(autorRepository.findAll());
    }

    @GetMapping("/{idAutor}")
    public ResponseEntity<Autor> findById(@PathVariable Long idAutor) {
        Optional<Autor> autor = autorRepository.findById(idAutor);
        if (autor.isPresent()) {
            return ResponseEntity.ok(autor.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Autor> create(@RequestBody Autor autor, UriComponentsBuilder ucb) {
        Optional<Editorial> editorialOptional = editorialRepository.findById(autor.getEditorial().getId_editorial());

        if (!editorialOptional.isPresent()) {
            return ResponseEntity.unprocessableEntity().build();
        }

        autor.setEditorial(editorialOptional.get());
        Autor created = autorRepository.save(autor);
        URI uri = ucb.path("autor/{idAutor}").buildAndExpand(created.getIdAutor()).toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping("/{idAutor}")
    public ResponseEntity<Void> update(@PathVariable Long idAutor, @RequestBody Autor autor) {
        Optional<Editorial> editorialOptional = editorialRepository.findById(autor.getEditorial().getId_editorial());

        if (!editorialOptional.isPresent()) {
            return ResponseEntity.unprocessableEntity().build();
        }

        Autor autorAnt = autorRepository.findById(idAutor).get();
        if(autorAnt != null) {
            autor.setEditorial(editorialOptional.get());
            autor.setIdAutor(autorAnt.getIdAutor());
            autorRepository.save(autor);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{idAutor}")
    public ResponseEntity<Void> delete(@PathVariable Long idAutor) {
        if (autorRepository.findById(idAutor).get() != null) {
            autorRepository.deleteById(idAutor);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
