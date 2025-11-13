package org.example.examen.Pelicula;

import org.example.examen.common.DAO;
import org.example.examen.common.DataProvider;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.logging.Logger;

public class PeliculaDAO implements DAO<Pelicula> {
    private DataSource dataSource;
    /**
     * Logger para enviar mensajes a consola de info para el programador
     */
    Logger log = Logger.getLogger(String.valueOf(PeliculaDAO.class));
    List<Pelicula> peliculas = new ArrayList<>();

    /**
     * Se crea el mapper para crear los objetos Pelicula rapidamente
     * @param rs
     * @return
     * @throws SQLException
     */
    private Pelicula mapper(ResultSet rs) throws SQLException {
        Pelicula pelicula = new Pelicula();
        pelicula.setId(rs.getInt("id"));
        pelicula.setTitulo(rs.getString("titulo"));
        pelicula.setGenero(rs.getString("genero"));
        pelicula.setAño(rs.getInt("año"));
        pelicula.setDirector(rs.getString("director"));
        return pelicula;
    }

    public PeliculaDAO(DataSource dataProvider) {
        this.dataSource = dataProvider;
    }

    /**
     * Metodo para añadir una pelicula a la base de datos
     * @param pelicula
     * @return
     */
    @Override
    public Optional<Pelicula> save(Pelicula pelicula) {
        String query = "Insert into pelicula(titulo, año, genero, director) values(?,?,?,?)";
        try(Connection conn = dataSource.getConnection();
            PreparedStatement pst = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
        ){
            pst.setString(1, pelicula.getTitulo());
            pst.setInt(2, pelicula.getAño());
            pst.setString(3, pelicula.getGenero());
            pst.setString(4, pelicula.getDirector());
            pst.execute();
            log.info("Pelicula añadida: " + pelicula.getTitulo());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return Optional.empty();
    }

    @Override
    public Optional<Pelicula> update(Pelicula pelicula) {
        return Optional.empty();
    }

    @Override
    public Optional<Pelicula> delete(Pelicula pelicula) {
        return Optional.empty();
    }

    /**
     * Metodo para encontrar todas las peliculas de la base de datos y asi con .size obtener el numero de peliculas totales
     * @return
     */
    @Override
    public List<Pelicula> findAll() {
        String query = "Select * from pelicula";
        try(Connection conn = dataSource.getConnection();
        PreparedStatement pst = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)
        ){
            ResultSet res = pst.executeQuery();
            while (res.next()){
                peliculas.add(mapper(res));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return peliculas;
    }

    @Override
    public Optional<Pelicula> findById(Integer id) {
        return Optional.empty();
    }
    

    
}
