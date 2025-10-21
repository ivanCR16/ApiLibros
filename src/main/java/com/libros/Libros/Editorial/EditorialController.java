package com.libros.Libros.Editorial;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/editorial")
public class EditorialController {
    @Autowired
    private  EditorialRepository editorialRepository;

    @GetMapping
    public ResponseEntity<Iterable<Editorial>> findAll() {
        return ResponseEntity.ok(editorialRepository.findAll());
    }

    @GetMapping("/{idEditorial}")
    public ResponseEntity<Editorial> findById(@PathVariable Long idEditorial) {
        Optional<Editorial> editorial = editorialRepository.findById(idEditorial);
        if (editorial.isPresent()) {
            return ResponseEntity.ok(editorial.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Editorial> create(@RequestBody Editorial editorial, UriComponentsBuilder ucb) {
        Editorial createEditorial = editorialRepository.save(editorial);
        URI uri = ucb
                .path("/editorial/{id}")
                .buildAndExpand(createEditorial.getId_editorial())
                .toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping("/{idEditorial}")
    public ResponseEntity<Void> update(@PathVariable Long idEditorial, @RequestBody Editorial editorialAct) {
        Optional<Editorial> editorialOptional = editorialRepository.findById(idEditorial);
        if (editorialOptional.isPresent()) {
            Editorial editorialExistente = editorialOptional.get();

            editorialExistente.setNombre(editorialAct.getNombre());
            editorialExistente.setTelefono(editorialAct.getTelefono());
            editorialExistente.setDireccion(editorialAct.getDireccion());

            editorialRepository.save(editorialExistente);

            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{idEditorial}")
    public ResponseEntity<Void> delete(@PathVariable Long idEditorial) {
        if (editorialRepository.findById(idEditorial).get() != null) {
            editorialRepository.deleteById(idEditorial);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
