package dao;

import data1.SQLExecutor;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Libro;
import model.Usuario;

import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    public ObservableList<Usuario> obtenerTodosUsuarios() {
        ObservableList<Usuario> usuarios = FXCollections.observableArrayList();

        try {
            // Crea el executor con tus credenciales
            SQLExecutor executor = new SQLExecutor("Luis", "password");

            // Ejecuta la consulta
            ResultSet rs = executor.ejecutaQuery("SELECT * FROM USUARIO");

            // Recorre el resultado y crea objetos Usuario
            while (rs.next()) {
                Usuario u = new Usuario(
                        rs.getInt("ID_USUARIO"),
                        rs.getString("NOMBRE"),
                        rs.getString("EMAIL")
                );
                usuarios.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuarios;
    }

    public boolean existeUsuarioLibro(int id) throws SQLException {
        SQLExecutor executor = new SQLExecutor("Luis", "password");
        ResultSet rs = executor.ejecutaQuery("SELECT 1 FROM USUARIO WHERE ID_USUARIO = " + id);
        return rs.next(); // true si ya existe
    }

    public boolean agregarUsuario(Usuario usuario) throws SQLException {
        // Crea el executor con tus credenciales
        SQLExecutor executor = new SQLExecutor("Luis", "password");

        // Define la consulta SQL con parámetros
        String sql = "INSERT INTO USUARIO (ID_USUARIO,NOMBRE, EMAIL) VALUES (?, ?, ?)";

        // Ejecuta la sentencia con parámetros
        int filasAfectadas = executor.ejecutaUpdate(sql,
                usuario.getId(),
                usuario.getNombre(),
                usuario.getEmail()
        );

        // Devuelve true si se insertó al menos una fila
        return filasAfectadas > 0;
    }

    public boolean eliminarUsuarioPorId(int idUsuario) throws SQLException {
        SQLExecutor executor = new SQLExecutor("Luis", "password");
        String sql = "DELETE FROM USUARIO WHERE ID_USUARIO = ?";
        int filasAfectadas = executor.ejecutaUpdate(sql, idUsuario);
        return filasAfectadas > 0;
    }

    public Usuario obtenerUsuarioPorId(int idUsuario) throws SQLException {
        SQLExecutor executor = new SQLExecutor("Luis", "password");
        String sql = "SELECT * FROM USUARIO WHERE ID_USUARIO = ?";
        ResultSet rs = executor.ejecutaQuery(sql, idUsuario); // ← aquí está el cambio

        if (rs.next()) {
            Usuario usuario = new Usuario();
            usuario.setId(rs.getInt("ID_USUARIO"));
            usuario.setNombre(rs.getString("NOMBRE"));
            usuario.setEmail(rs.getString("EMAIL"));
            return usuario;
        } else {
            return null; // No se encontró el usuario
        }
    }


}
