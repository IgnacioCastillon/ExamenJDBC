package org.example.examen.common;

import java.util.List;
import java.util.Optional;

public interface DAO <T>{
    /* Métodos de escritura */
    Optional<T> save(T t);
    Optional<T> update(T t);
    Optional<T> delete(T t);

    /* Métodos de lectura */
    List<T> findAll();
    Optional<T> findById(Integer id);

    /*
    Historias de usuarios:

    - Quiero poder añadir peliculas a la base de datos.
            PeliculaDAO.save(Pelicula pelicula)
            -> añadir Pelicula a la base de datos
    - Quiero modificar todas las peliculas que tengan un genero y cambiarlo a otro
            servicio.editarGenero(String generoAntiguo, String generoNuevo)
            -> buscar las peliculas con genero antiguo
            -> modifica el genero de estas por el nuevo genero
    - Quiero obtener la cuenta de todos los juegos
            servicio.numeroPeliculas()
            -> Obtiene la cuenta de todos las peliculas de la base de datos
            PeliculaDao.findALL()
            -> Obtiene un List<Pelicula> con todas las peliculas y comprobando el
             size de esta lista obtenemos el numero de peliculas

     */
}
