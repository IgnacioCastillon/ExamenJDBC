import org.example.examen.Pelicula.Pelicula;
import org.example.examen.Pelicula.PeliculaDAO;
import org.example.examen.Service.Service;
import org.example.examen.common.DataProvider;

public class Main {
    static void main() {
        /**
         * Se crean un objeto de PeliculaDAO y otro de Servuce
         */
        PeliculaDAO peliculaDAO = new PeliculaDAO(DataProvider.getDataSource());
        Service service = new Service(DataProvider.getDataSource());
        /**
         * Se añade una nueva pelicula a la base de datos
         */
        peliculaDAO.save(new Pelicula(0, "Prueba5", "Drama", 2025, "Prueba"));
        System.out.println("Pelicula Añadida");
        /**
         * Se crea la variable numeroPelicula y se le asigna el tamaño de la list devuelta por el metodo .findAll()
         */
        int numeroPeliculas = peliculaDAO.findAll().size();
        System.out.println("Peliculas totales: " + numeroPeliculas);
        /**
         * Se cambian el genero de todas las peliculas con genero drama a accion con el metodo editarGenero
         */
        service.editarGenero("drama", "accion");
        System.out.println("Genero cambiado");
        int numeroPeliculas2 = service.numeroPeliculas();
        /**
         *Se cambia el valor a numeroPeliculas al obtenido del metodo numeroPeliculas() y se imprime
         */
        System.out.println("Peliculas totales: " + numeroPeliculas2);
    }
}
