package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

public class ListaUsuarios {
    private ObservableList<Usuario> usuarios;

    public ListaUsuarios(List<Usuario> usuarios) {
        this.usuarios = FXCollections.observableArrayList(usuarios);
    }

    public ListaUsuarios() {
        this.usuarios = FXCollections.observableArrayList();
    }

    public ObservableList<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setLibros(List<Usuario> usuarios) {
        this.usuarios = FXCollections.observableArrayList(usuarios);
    }
}
