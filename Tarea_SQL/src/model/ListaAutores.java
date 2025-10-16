package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

public class ListaAutores {

    private ObservableList<Autor> autores;

    public ListaAutores(List<Autor> autores) {
        this.autores = FXCollections.observableArrayList(autores);
    }

    public ListaAutores() {
        this.autores = FXCollections.observableArrayList();
    }

    public ObservableList<Autor> getAutores() {
        return autores;
    }

    public void setAutores(List<Autor> autores) {
        this.autores = FXCollections.observableArrayList(autores);
    }


}
