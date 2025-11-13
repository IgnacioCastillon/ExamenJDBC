package org.example.examen.Pelicula;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
/**
 * Se crea la clase Pelicula y se utiliza
 */
public class Pelicula {
    private Integer id;
    private String titulo;
    private String genero;
    private int año;
    private String director;
}
