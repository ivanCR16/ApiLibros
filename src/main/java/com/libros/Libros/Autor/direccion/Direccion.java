package com.libros.Libros.Autor.direccion;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.libros.Libros.Autor.Autor;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@NoArgsConstructor
@Data
@ToString
@Entity
@Table(name = "direccion")
public class Direccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDireccion;
    @Column(nullable = false, length = 100)
    private String calle;
    @Column(nullable = false, length = 20)
    private String numero;
    @Column(nullable = false, length = 100)
    private String ciudad;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idAutor", unique = true, nullable = false)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Autor autor;
}
