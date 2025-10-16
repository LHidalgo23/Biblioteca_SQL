package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.List;

public class ListaPrestamos {
    private ObservableList<Prestamo> prestamos;

    public ListaPrestamos(List<Prestamo> prestamos) {
        this.prestamos = FXCollections.observableArrayList(prestamos);
    }

    public ListaPrestamos() {
        this.prestamos= FXCollections.observableArrayList();
    }

    public ObservableList<Prestamo> getPrestamos() {
        return prestamos;
    }

    public void setPrestamos(List<Prestamo> prestamos) {
        this.prestamos = FXCollections.observableArrayList(prestamos);
    }
}
