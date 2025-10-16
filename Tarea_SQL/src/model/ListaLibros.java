package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

public class ListaLibros {
    private ObservableList<Libro> libros;

    public ListaLibros(List<Libro> libros) {
        this.libros = FXCollections.observableArrayList(libros);
    }

    public ListaLibros() {
        this.libros = FXCollections.observableArrayList();
    }

    public ObservableList<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libros) {
        this.libros = FXCollections.observableArrayList(libros);
    }
}
