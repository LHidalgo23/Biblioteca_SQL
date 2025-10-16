package App;

import controller.ControladorVentanas;
import javafx.collections.ObservableList;
import model.*;
import view.VistaGeneral;

import javax.swing.*;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VistaGeneral vista = new VistaGeneral();
            Biblioteca biblioteca = new Biblioteca();
            ControladorVentanas controlador = new ControladorVentanas(vista, biblioteca);
            vista.setVisible(true);
        });
    }
}
