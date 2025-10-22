package com.libros.Libros.Autor;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.libros.Libros.Autor.direccion.Direccion;
import com.libros.Libros.AutorLibro.AutorLibro;
import com.libros.Libros.Editorial.Editorial;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Entity
@Table(name = "autor")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long  idAutor;
    @Column(nullable = false, length = 50)
    private String nombre;
    @Column(nullable = false, length = 50)
    private String email;
    @Column(nullable = false, length = 50)
    private String telefono;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_editorial")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Editorial editorial;

    @OneToOne(mappedBy = "autor", cascade = CascadeType.ALL)
    private Direccion direccion;

    @OneToMany(mappedBy = "autor")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private List<AutorLibro> autorLibro;
}
