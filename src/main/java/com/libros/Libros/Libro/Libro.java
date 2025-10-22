package com.libros.Libros.Libro;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.libros.Libros.AutorLibro.AutorLibro;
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
@Table(name = "libro")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long idLibro;
    @Column(nullable = false, length = 50)
    private String titulo;
    @Column(nullable = false, length = 50)
    private String genero;
    @Column(nullable = false, length = 200)
    private String resumen;

    @OneToMany(mappedBy = "libro")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private List<AutorLibro> autorLibro;
}
