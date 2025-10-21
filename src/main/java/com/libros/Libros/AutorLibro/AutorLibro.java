package com.libros.Libros.AutorLibro;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.libros.Libros.Autor.Autor;
import com.libros.Libros.Libro.Libro;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Entity
@Table(name = "autor_libro")
public class AutorLibro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idAutorLibro;
    private Date fechaPublicacion;
    @Column(nullable = false, length = 20)
    private String edicion;

    @ManyToOne
    @JoinColumn(name = "idAutor")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Autor autor;

    @ManyToOne
    @JoinColumn(name = "idLibro")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Libro libro;
}
