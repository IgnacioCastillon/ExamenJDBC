package org.example.examen.Service;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Logger;

public class Service {
    private DataSource dataSource;

    public Service(DataSource dataProvider) {
        this.dataSource = dataProvider;
    }

    Logger log = Logger.getLogger(Service.class.getName());

    /**
     * Se hace un count de todos los resultado de la tabla pelicula para obtener el numero de todas las peliculas de la base de datos
     * @return
     */
    public int numeroPeliculas() {
        int numeroPeliculas = 0;
        String query = "Select count(*) as totalPeliculas from pelicula";
        try(Connection conn = dataSource.getConnection();
            PreparedStatement pst = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)
        ){
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                numeroPeliculas = rs.getInt("totalPeliculas");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return numeroPeliculas;
    }

    /**
     * Se crea un metodo que sustituye el genero de las peliculas por generoNuevo que tuviesene genero = generoAntiguo
     * @param generoAntiguo
     * @param generoNuevo
     */
    public void editarGenero(String generoAntiguo, String generoNuevo) {
        String query = "update pelicula set genero = ? where genero = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement pst = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)
        ) {
            pst.setString(1, generoNuevo);
            pst.setString(2, generoAntiguo);
            pst.execute();
            log.info("Todas las peliculas con genero "+generoAntiguo+" han sido modificadas");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
