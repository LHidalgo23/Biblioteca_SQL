package dao;

import data1.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.Autor;

import java.sql.ResultSet;
import java.sql.SQLException;


public class AutorDAO {

    public ObservableList<Autor> obtenerTodosAutor() {
        ObservableList<Autor> autores = FXCollections.observableArrayList();

        try {
            // Crea el executor con tus credenciales
            SQLExecutor executor = new SQLExecutor("Luis", "password");

            // Ejecuta la consulta
            ResultSet rs = executor.ejecutaQuery("SELECT * FROM AUTOR");

            // Recorre el resultado y crea objetos Usuario
            while (rs.next()) {
                Autor u = new Autor(
                        rs.getInt("ID_AUTOR"),
                        rs.getString("NOMBRE")
                );
                autores.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return autores;
    }
}
