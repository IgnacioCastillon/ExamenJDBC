package org.example.examen.common;

import com.mysql.cj.jdbc.MysqlDataSource;
import org.example.examen.Pelicula.PeliculaDAO;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.logging.Logger;

public class DataProvider {

    private static DataSource dataSource;

    private DataProvider() {}

    /**
     * Configuracion de la base de datos
     * @return
     */
    public static DataSource getDataSource() {
        if(dataSource == null) {
            var ds = new MysqlDataSource();
            ds.setURL("jdbc:mysql://localhost:3306/Pelicula");
            ds.setUser("root");
            ds.setPassword("root");
            try {
                ds.setAllowMultiQueries(true);
                Logger log = Logger.getLogger(String.valueOf(DataProvider.class));
                log.info("Base de datos conectada");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
            dataSource = ds;

        }
        return dataSource;
    }

}