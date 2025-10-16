package view;

import javax.swing.*;
import lombok.Data;

@Data
public class VistaGeneral extends JFrame{
    private JPanel PanelPrincipal;
    private JTabbedPane Pestanas;
    private JPanel PestanaLibros;
    private JPanel PestanaUsuarios;
    private JPanel PestanaPrestamos;
    private JTextField LbuscadorNombre;
    private JButton LButtonBorrar;
    private JButton LButtonCancelarBorrado;
    private JTable tableLibros;
    private JTextField LIdNuevo;
    private JTextField LTituloNuevo;
    private JTextField LPublicacionNuevo;
    private JTextField LGeneroNuevo;
    private JTextField LIsbnNuevo;
    private JScrollPane ScrollPaneLibros;
    private JPanel Principal;
    private JButton AgregarLibro;
    private JPanel PestanaAutores;
    private JScrollPane ScrollAutores;
    private JTable tableAutores;
    private JTextField UBuscarNombre;
    private JButton UBorrarUsuario;
    private JButton UCancelarBorrado;
    private JScrollPane UScrollUsuario;
    private JTable UTableUsuario;
    private JButton UAgregarUsuario;
    private JTextField UIdNuevo;
    private JTextField UEmailNuevo;
    private JTextField UNombreNuevo;
    private JScrollPane PScrollActivos;
    private JTable PtableActivos;
    private JScrollPane PScrollVencidos;
    private JTable PTableVencidos;
    private JScrollPane PScrollUsuarios;
    private JTable PTableUsuario;
    private JScrollPane PScrollLibros;
    private JTable PTableLibro;
    private JButton PSeleccioneUsuario;
    private JButton PSeleccioneLibro;
    private JButton PCancelarUsuario;
    private JButton PCancelarLibro;
    private JButton PHacerPrestamo;
    private JLabel labelFoto;


    public VistaGeneral() {
        setContentPane(Principal);
        setTitle("Libreria");// le pongo titulo
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //para q cuando la aplicacion cierre el programa tambnien
        setSize(1000, 800);// tamanno de la ventana
        setLocationRelativeTo(null);

        ImageIcon iconPrincipal = new ImageIcon(getClass().getResource("/Icons/libro.png"));
        getPestanas().setIconAt(0, iconPrincipal);

        ImageIcon iconPrincipal1 = new ImageIcon(getClass().getResource("/Icons/usuarios.png"));
        getPestanas().setIconAt(1, iconPrincipal1);

        ImageIcon iconPrincipal2 = new ImageIcon(getClass().getResource("/Icons/prestamo.png"));
        getPestanas().setIconAt(2, iconPrincipal2);

        ImageIcon iconPrincipal3 = new ImageIcon(getClass().getResource("/Icons/autor.png"));
        getPestanas().setIconAt(3, iconPrincipal3);



    }


    //GETTERS Y SETTERS DE LOS LIBROS es por LOMBOK


}
