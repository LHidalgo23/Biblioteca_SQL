package dao;

import data1.SQLExecutor;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Prestamo;

import java.sql.SQLException;
import java.sql.ResultSet;

public class PrestamoDAO {

    public ObservableList<Prestamo> obtenerTodosPrestamos() {
        ObservableList<Prestamo> prestamos = FXCollections.observableArrayList();

        try {
            SQLExecutor executor = new SQLExecutor("Luis", "password");
            ResultSet rs = executor.ejecutaQuery("SELECT * FROM PRESTAMO");

            while (rs.next()) {
                Prestamo p = new Prestamo(
                        rs.getInt("ID_PRESTAMO"),
                        rs.getDate("FECHA_PRESTAMO"),
                        rs.getDate("FECHA_DEVOLUCION"),
                        rs.getInt("LIBRO_ID_LIBRO"),
                        rs.getInt("USUARIO_ID_USUARIO")
                );
                prestamos.add(p);
            }

            rs.close();
            executor.cerrarConexion();

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return prestamos;
    }

    public boolean agregarPrestamo(Prestamo prestamo) throws SQLException {
        SQLExecutor executor = new SQLExecutor("Luis", "password");

        // QUITA el ID_PRESTAMO y la coma extra al final
        String sql = "INSERT INTO PRESTAMO (FECHA_PRESTAMO, FECHA_DEVOLUCION, LIBRO_ID_LIBRO, USUARIO_ID_USUARIO) VALUES (?, ?, ?, ?)";

        int filasAfectadas = executor.ejecutaUpdate(sql,
                prestamo.getFechaPrestamo(),
                prestamo.getFechaDevolucion(),
                prestamo.getId_libro(),
                prestamo.getId_usuario()
        );

        executor.cerrarConexion(); // Importante cerrar la conexión
        return filasAfectadas > 0;
    }
}