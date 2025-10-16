package dao;

import data1.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Libro;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LibroDAO {

    public ObservableList<Libro> obtenerTodosLibros() {
        ObservableList<Libro> libros = FXCollections.observableArrayList();

        try {
            // Crea el executor con tus credenciales
            SQLExecutor executor = new SQLExecutor("Luis", "password");

            // Ejecuta la consulta
            ResultSet rs = executor.ejecutaQuery("SELECT * FROM LIBRO");

            // Recorre el resultado y crea objetos Usuario
            while (rs.next()) {
                Libro u = new Libro(
                        rs.getInt("ID_LIBRO"),
                        rs.getString("TITULO"),
                        rs.getInt("PUBLICACION"),
                        rs.getString("GENERO"),
                        rs.getString("ISBN"),
                        rs.getBoolean("ESTADO")

                );
                libros.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return libros;
    }

    public boolean agregarLibro(Libro libro) throws SQLException {
        // Crea el executor con tus credenciales
        SQLExecutor executor = new SQLExecutor("Luis", "password");

        // Define la consulta SQL con parámetros
        String sql = "INSERT INTO LIBRO (ID_LIBRO,TITULO, PUBLICACION, GENERO, ISBN,ESTADO) VALUES (?,?, ?, ?, ?,?)";

        // Ejecuta la sentencia con parámetros
        int filasAfectadas = executor.ejecutaUpdate(sql,
                libro.getId(),
                libro.getTitulo(),
                libro.getPublicacion(),
                libro.getGenero(),
                libro.getIsbn(),
                libro.getEstado()
        );

        // Devuelve true si se insertó al menos una fila
        return filasAfectadas > 0;
    }

    public boolean existeIdLibro(int id) throws SQLException {
        SQLExecutor executor = new SQLExecutor("Luis", "password");
        ResultSet rs = executor.ejecutaQuery("SELECT 1 FROM LIBRO WHERE ID_LIBRO = " + id);
        return rs.next(); // true si ya existe
    }

    public boolean eliminarLibroPorId(int idLibro) throws SQLException {
        SQLExecutor executor = new SQLExecutor("Luis", "password");
        String sql = "DELETE FROM LIBRO WHERE ID_LIBRO = ?";
        int filasAfectadas = executor.ejecutaUpdate(sql, idLibro);
        return filasAfectadas > 0;
    }

    public Libro obtenerLibroPorId(int idLibro) throws SQLException {
        SQLExecutor executor = new SQLExecutor("Luis", "password");
        String sql = "SELECT * FROM LIBRO WHERE ID_LIBRO = ?";
        ResultSet rs = executor.ejecutaQuery(sql, idLibro);

        if (rs.next()) {
            Libro libro = new Libro();
            libro.setId(rs.getInt("ID_LIBRO"));
            libro.setTitulo(rs.getString("TITULO"));
            libro.setPublicacion(rs.getInt("PUBLICACION")); // ajusta el nombre exacto de la columna
            libro.setGenero(rs.getString("GENERO"));
            libro.setIsbn(rs.getString("ISBN"));
            libro.setEstado(rs.getBoolean("ESTADO")); // si es un campo tipo TINYINT(1) o BOOLEAN
            return libro;
        } else {
            return null; // No se encontró el libro
        }
    }

    public boolean actualizarDisponibilidadLibro(int idLibro, boolean disponible) throws SQLException {
        SQLExecutor executor = new SQLExecutor("Luis", "password");
        String sql = "UPDATE LIBRO SET ESTADO = ? WHERE ID_LIBRO = ?";

        int filasAfectadas = executor.ejecutaUpdate(sql, disponible, idLibro);
        executor.cerrarConexion();

        return filasAfectadas > 0;
    }
    // Método para verificar si un libro está disponible
    public boolean estaDisponible(int idLibro) throws SQLException {
        SQLExecutor executor = new SQLExecutor("Luis", "password");
        String sql = "SELECT ESTADO FROM LIBRO WHERE ID_LIBRO = ?";

        ResultSet rs = executor.ejecutaQuery(sql, idLibro);
        boolean disponible = false;

        if (rs.next()) {
            disponible = rs.getBoolean("ESTADO");
        }

        rs.close();
        executor.cerrarConexion();
        return disponible;
    }


}
