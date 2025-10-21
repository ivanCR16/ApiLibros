package com.libros.Libros.Autor.direccion;

import com.libros.Libros.Autor.Autor;
import com.libros.Libros.Autor.AutorRepository;
import com.libros.Libros.Editorial.Editorial;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/direccion")
public class DireccionController {
    @Autowired
    private  DireccionRepository direccionRepository;

    @Autowired
    private AutorRepository autorRepository;

    @GetMapping
    public ResponseEntity<Iterable<Direccion>> findAll() {
        return ResponseEntity.ok(direccionRepository.findAll());
    }

    @GetMapping("/{idDireccion}")
    public ResponseEntity<Direccion> findById(@PathVariable Long idDireccion) {
        Optional<Direccion> direccion = direccionRepository.findById(idDireccion);
        if (direccion.isPresent()) {
            return ResponseEntity.ok(direccion.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Direccion> create(@RequestBody Direccion direccion, UriComponentsBuilder ucb) {
        Optional<Autor> autorOpcional = autorRepository.findById(direccion.getAutor().getIdAutor());

        if (!autorOpcional.isPresent()) {
            return ResponseEntity.unprocessableEntity().build();
        }

        direccion.setAutor(autorOpcional.get());
        Direccion createDireccion = direccionRepository.save(direccion);
        URI uri = ucb
                .path("/direccion/{id}")
                .buildAndExpand(createDireccion.getIdDireccion())
                .toUri();
        return ResponseEntity.created(uri).build();
    }

    @PutMapping("/{idDireccion}")
    public ResponseEntity<Void> update(@PathVariable Long idDireccion, @RequestBody Direccion direccionAct) {
        Optional<Direccion> direccionOptional = direccionRepository.findById(idDireccion);
        if (direccionOptional.isPresent()) {
            Direccion direccionExistente = direccionOptional.get();

            direccionExistente.setCalle(direccionAct.getCalle());
            direccionExistente.setNumero(direccionAct.getNumero());
            direccionExistente.setCiudad(direccionAct.getCiudad());

            direccionRepository.save(direccionExistente);

            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{idDireccion}")
    public ResponseEntity<Void> delete(@PathVariable Long idDireccion) {
        if (direccionRepository.findById(idDireccion).get() != null) {
            direccionRepository.deleteById(idDireccion);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
