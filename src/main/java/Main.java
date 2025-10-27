import dao.FuncionesBusquedas;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        String[] opciones = {
                "1. Mostrar discos de Rock o Metal",
                "2. Mostrar artistas con Mejor Música Nueva",
                "3. Mostrar discos por debajo de la media",
                "4. Mostrar estadísticas de artistas",
                "5. Mostrar discos por mes y año"
        };

        Menu menu = new Menu(opciones);
        FuncionesBusquedas funciones = new FuncionesBusquedas();

        String url = "jdbc:sqlite:pitchfork.sqlite";

        try (Connection conexion = DriverManager.getConnection(url)) {

            int opcion;
            do {
                opcion = menu.mostrarMenu();
                switch (opcion) {
                    case 1 -> {
                        List<String> discosRockMetal = funciones.getDiscosRockMetal(conexion);
                        discosRockMetal.forEach(System.out::println);
                    }
                    case 2 -> {
                        List<String> artistas = funciones.getArtistasMejorMusicaNueva(conexion);
                        artistas.forEach(System.out::println);
                    }
                    case 3 -> {
                        List<String> discosDebajoMedia = funciones.getDiscosDebajoMedia(conexion);
                        discosDebajoMedia.forEach(System.out::println);
                    }
                    case 4 -> {
                        List<String> estaditicas = funciones.getEstadisticasArtista(conexion);
                        estaditicas.forEach(System.out::println);
                    }
                    case 5 -> {
                        List<String> discosMesAño = funciones.getDiscosPorMesAño(conexion);
                        discosMesAño.forEach(System.out::println);
                    }
                    case 0 -> System.out.println("Saliendo del programa...");
                }
                System.out.println();
            } while (opcion != 0);

        } catch (SQLException e) {
            System.out.println("Error al conectar o consultar la base de datos: " + e.getMessage());
        }
    }
}
