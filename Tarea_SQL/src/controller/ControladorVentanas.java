package controller;

import javafx.collections.ObservableList;
import model.*;
import view.*;
import dao.*;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;


public class ControladorVentanas extends JFrame {

    private final VistaGeneral vista;
    private static Biblioteca biblioteca;


    public ControladorVentanas(VistaGeneral vista, Biblioteca biblioteca) throws HeadlessException {
        if (biblioteca == null) {
            throw new IllegalArgumentException("Biblioteca no puede ser null");
        }
        this.vista = vista;
        this.biblioteca = biblioteca;
        initController();
    }

    public void initController() throws HeadlessException {
        try {
            //Pestana Libro
            pestanaLibro();
            //Pestana Usuario
            pestanaUsuario();
            //Pestana Prestamo
            pestanaPrestamo();
            //Pestana Autores
            pestanaAutor();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ======================================================================
    //Pestana Libro
    public void pestanaLibro() {
        cargarLibros();
        buscarLibroPorNombre();
        eventosLibro();

    }

    public void eventosLibro() {
        vista.getAgregarLibro().addActionListener(e -> {
            try {
                agregarLibroNuevo();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        });
        vista.getLButtonBorrar().addActionListener(e -> eliminarLibroSeleccionado());
        vista.getLButtonCancelarBorrado().addActionListener(e -> cancelarSeleccionLibro());
    }

    public String estadoLibro(boolean estado) {
        if (estado) {
            return "Disponible";
        } else {
            return "Ocupado";
        }

    }

    public void cargarLibros() {

        // Crear las columnas del modelo
        String[] columns = {"ID", "Titulo", "Año de Publicacion", "Genero", "ISBN", "Estado"};
        // Crear el modelo de tabla vacío con esas columnas
        DefaultTableModel modeloTabla = new DefaultTableModel(columns, 0);

        /// Pestana de Libro
        // Asignar el modelo al JTable existente en la vista
        vista.getTableLibros().setModel(modeloTabla);
        // Asegurar que la tabla esté dentro del JScrollPane
        vista.getScrollPaneLibros().setViewportView(vista.getTableLibros());

        /// Pestana de Prestamo, lo hice aqui para reutilizar el codigo
        vista.getPTableLibro().setModel(modeloTabla);
        // Asegurar que la tabla esté dentro del JScrollPane
        vista.getPScrollLibros().setViewportView(vista.getPTableLibro());

        ObservableList<Libro> Libros = biblioteca.obtenerLibros();

        for (Libro libro : Libros) {
            Object[] fila = {
                    libro.getId(),
                    libro.getTitulo(),
                    libro.getPublicacion(),
                    libro.getGenero(),
                    libro.getIsbn(),
                    estadoLibro(libro.getEstado())
            };
            modeloTabla.addRow(fila);
        }

        /// Pestana de Libro
        // Asignar el modelo al JTable existente en la vista
        vista.getTableLibros().setModel(modeloTabla);
        // Asegurar que la tabla esté dentro del JScrollPane
        vista.getScrollPaneLibros().setViewportView(vista.getTableLibros());

        /// Pestana de Prestamo, lo hice aqui para reutilizar el codigo
        vista.getPTableLibro().setModel(modeloTabla);
        // Asegurar que la tabla esté dentro del JScrollPane
        vista.getPScrollLibros().setViewportView(vista.getPTableLibro());
    }

    public void buscarLibroPorNombre() {
        vista.getLbuscadorNombre().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrar();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrar();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                // No se usa para campos de texto simples
            }

            private void filtrar() {
                String texto = vista.getLbuscadorNombre().getText().toLowerCase();
                DefaultTableModel modelo = (DefaultTableModel) vista.getTableLibros().getModel();
                modelo.setRowCount(0); // Limpia la tabla

                for (Libro libro : biblioteca.obtenerLibros()) {
                    if (libro.getTitulo().toLowerCase().startsWith(texto)) {
                        modelo.addRow(new Object[]{
                                libro.getId(),
                                libro.getTitulo(),
                                libro.getPublicacion(),
                                libro.getGenero(),
                                libro.getIsbn(),
                                libro.getEstado()
                        });
                    }
                }
            }
        });
    }

    public void agregarLibroNuevo() throws SQLException {
        // Obtener los valores de los JTextField
        String idTexto = vista.getLIdNuevo().getText().trim();
        String titulo = vista.getLTituloNuevo().getText().trim();
        String publicacionTexto = vista.getLPublicacionNuevo().getText().trim();
        String genero = vista.getLGeneroNuevo().getText().trim();
        String isbn = vista.getLIsbnNuevo().getText().trim();


        // Validar que ningún campo esté vacío
        if (idTexto.isEmpty() || titulo.isEmpty() || publicacionTexto.isEmpty() || genero.isEmpty() || isbn.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Todos los campos deben estar completos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // Convertir los campos numéricos
            int id = Integer.parseInt(idTexto);
            int publicacion = Integer.parseInt(publicacionTexto);

            // Crear el objeto Libro
            Libro nuevoLibro = new Libro(id, titulo, publicacion, genero, isbn, true);
            biblioteca.actualizarListaLibros();

            // Insertar en la base de datos
            LibroDAO dao = new LibroDAO();
            if (dao.existeIdLibro(id)) {
                JOptionPane.showMessageDialog(vista, "El ID ya existe. Por favor ingrese uno distinto.", "ID duplicado", JOptionPane.ERROR_MESSAGE);
                return;
            }
            boolean exito = dao.agregarLibro(nuevoLibro);

            if (exito) {
                // Agregar a la tabla
                DefaultTableModel modelo = (DefaultTableModel) vista.getTableLibros().getModel();
                modelo.addRow(new Object[]{
                        nuevoLibro.getId(),
                        nuevoLibro.getTitulo(),
                        nuevoLibro.getPublicacion(),
                        nuevoLibro.getGenero(),
                        nuevoLibro.getIsbn(),
                        estadoLibro(nuevoLibro.getEstado())
                });

                JOptionPane.showMessageDialog(vista, "Libro agregado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

                // Opcional: limpiar los campos
                vista.getLIdNuevo().setText("");
                vista.getLTituloNuevo().setText("");
                vista.getLPublicacionNuevo().setText("");
                vista.getLGeneroNuevo().setText("");
                vista.getLIsbnNuevo().setText("");
            } else {
                JOptionPane.showMessageDialog(vista, "No se pudo agregar el libro a la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "ID y Año de publicación deben ser números válidos.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al insertar en la base de datos:\n" + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public void eliminarLibroSeleccionado() {
        int filaSeleccionada = vista.getTableLibros().getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un libro para eliminar.", "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(vista, "¿Está seguro de que desea eliminar este libro?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            DefaultTableModel modelo = (DefaultTableModel) vista.getTableLibros().getModel();
            int idLibro = (int) modelo.getValueAt(filaSeleccionada, 0); // asumimos que el ID está en la columna 0

            LibroDAO dao = new LibroDAO();
            boolean exito = dao.eliminarLibroPorId(idLibro);

            if (exito) {
                modelo.removeRow(filaSeleccionada); // elimina de la tabla
                biblioteca.actualizarListaLibros(); // actualiza la lista en memoria
                JOptionPane.showMessageDialog(vista, "Libro eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(vista, "No se pudo eliminar el libro de la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al eliminar el libro:\n" + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public void cancelarSeleccionLibro() {
        vista.getTableLibros().clearSelection();
    }

    //======================================================================================
    //Pestana Usuario

    public void pestanaUsuario() {
        cargarUsuarios();
        buscarUsuarioPorApellido();
        eventosUsuario();
    }

    public void eventosUsuario() {
        vista.getUAgregarUsuario().addActionListener(e -> {
            try {
                agregarUsuarioNuevo();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        });
        vista.getUBorrarUsuario().addActionListener(e -> eliminarUsuarioSeleccionado());
        vista.getUCancelarBorrado().addActionListener(e -> cancelarSeleccionUsuario());


    }

    public void cargarUsuarios() {
        // Crear las columnas del modelo
        String[] columns = {"ID", "Nombre", "Email"};
        // Crear el modelo de tabla vacío con esas columnas
        DefaultTableModel modeloTabla = new DefaultTableModel(columns, 0);
        // Asignar el modelo al JTable existente en la vista

        /// Pestana de usuario
        vista.getUTableUsuario().setModel(modeloTabla);
        // Asegurar que la tabla esté dentro del JScrollPane
        vista.getUScrollUsuario().setViewportView(vista.getUTableUsuario());

        /// Pestana de Prestamo
        vista.getPTableUsuario().setModel(modeloTabla);
        // Asegurar que la tabla esté dentro del JScrollPane
        vista.getPScrollUsuarios().setViewportView(vista.getPTableUsuario());


        ObservableList<Usuario> Usuarios = biblioteca.obtenerUsuarios();

        for (Usuario usuario : Usuarios) {
            Object[] fila = {
                    usuario.getId(),
                    usuario.getNombre(),
                    usuario.getEmail()
            };
            modeloTabla.addRow(fila);
        }

        // Asignar modelo a la tabla
        vista.getUTableUsuario().setModel(modeloTabla);

        // Asegurar que la tabla esté dentro del scroll
        vista.getUScrollUsuario().setViewportView(vista.getUTableUsuario());
    }

    public void buscarUsuarioPorApellido() {
        vista.getUBuscarNombre().getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                filtrar();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                filtrar();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                // No se usa para campos de texto simples
            }

            private void filtrar() {
                String texto = vista.getUBuscarNombre().getText().toLowerCase();
                DefaultTableModel modelo = (DefaultTableModel) vista.getUTableUsuario().getModel();
                modelo.setRowCount(0); // Limpia la tabla

                for (Usuario usuario : biblioteca.obtenerUsuarios()) {
                    if (usuario.getNombre().toLowerCase().startsWith(texto)) {
                        modelo.addRow(new Object[]{
                                usuario.getId(),
                                usuario.getNombre(),
                                usuario.getEmail()
                        });
                    }
                }
            }
        });
    }

    public void agregarUsuarioNuevo() throws SQLException {
        // Obtener los valores de los JTextField
        String nombreText = vista.getUNombreNuevo().getText().trim();
        String IDText = vista.getUIdNuevo().getText().trim();
        String emailText = vista.getUEmailNuevo().getText().trim();


        // Validar que ningún campo esté vacío
        if (nombreText.isEmpty() || IDText.isEmpty() || emailText.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Todos los campos deben estar completos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // Convertir los campos numéricos
            int id = Integer.parseInt(IDText);


            // Crear el objeto Usuario
            Usuario nuevoUsuario = new Usuario(id, nombreText, emailText);
            biblioteca.actualizarListaUsuarios();

            // Insertar en la base de datos
            UsuarioDAO dao = new UsuarioDAO();

            if (dao.existeUsuarioLibro(id)) {
                JOptionPane.showMessageDialog(vista, "El ID ya existe. Por favor ingrese uno distinto.", "ID duplicado", JOptionPane.ERROR_MESSAGE);
                return;
            }
            boolean exito = dao.agregarUsuario(nuevoUsuario);

            if (exito) {
                // Agregar a la tabla
                DefaultTableModel modelo = (DefaultTableModel) vista.getUTableUsuario().getModel();
                modelo.addRow(new Object[]{
                        nuevoUsuario.getId(),
                        nuevoUsuario.getNombre(),
                        nuevoUsuario.getEmail()
                });

                JOptionPane.showMessageDialog(vista, "Usuario agregado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

                // Opcional: limpiar los campos
                vista.getUIdNuevo().setText("");
                vista.getUEmailNuevo().setText("");
                vista.getUNombreNuevo().setText("");
            } else {
                JOptionPane.showMessageDialog(vista, "No se pudo agregar el usuario a la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "ID  deben ser números válidos.", "Error de formato", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al insertar en la base de datos:\n" + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public void eliminarUsuarioSeleccionado() {
        int filaSeleccionada = vista.getUTableUsuario().getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un Usuario para eliminar.", "Sin selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(vista, "¿Está seguro de que desea eliminar este Usuario?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            DefaultTableModel modelo = (DefaultTableModel) vista.getUTableUsuario().getModel();
            int idUsuario = (int) modelo.getValueAt(filaSeleccionada, 0); // asumimos que el ID está en la columna 0

            UsuarioDAO dao = new UsuarioDAO();
            boolean exito = dao.eliminarUsuarioPorId(idUsuario);

            if (exito) {
                modelo.removeRow(filaSeleccionada); // elimina de la tabla
                biblioteca.actualizarListaUsuarios(); // actualiza la lista en memoria
                JOptionPane.showMessageDialog(vista, "Usuario eliminado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(vista, "No se pudo eliminar el usuario de la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al eliminar el Usuario:\n" + e.getMessage(), "Error SQL", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public void cancelarSeleccionUsuario() {
        vista.getUTableUsuario().clearSelection();
    }

    //==============================================================
    //Pestana Prestamo


    public void pestanaPrestamo() throws SQLException {
        eventosPrestamo();
        cargarPrestamos();
    }

    public void eventosPrestamo() {
        vista.getPHacerPrestamo().addActionListener(e -> {
            try {
                agregarNuevoPrestamo();
            } catch (SQLException ex) {
                throw new RuntimeException(ex);
            }
        });
        vista.getPCancelarLibro().addActionListener(e -> {
            limpiarTablaLibros();
        });
        vista.getPCancelarUsuario().addActionListener(e -> {
            limpiarTablaUsuarios();
        });

    }

    public void agregarNuevoPrestamo() throws SQLException {
        Usuario usuario = obtenerUsuarioSeleccionado();
        Libro libro = obtenerLibroSeleccionado();

        if (usuario == null || libro == null) return;

        // Verificar si el libro está disponible
        LibroDAO libroDAO = new LibroDAO();
        if (!libroDAO.estaDisponible(libro.getId())) {
            JOptionPane.showMessageDialog(vista,
                    "El libro seleccionado no está disponible para préstamo.",
                    "Libro no disponible",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Date hoy = Date.valueOf(LocalDate.now());
        Date devolucion = Date.valueOf(LocalDate.now().plusDays(8));

        Prestamo prestamo = new Prestamo(hoy, devolucion, libro.getId(), usuario.getId());

        PrestamoDAO prestamoDAO = new PrestamoDAO();

        // Usar transacción para asegurar consistencia
        try {
            // 1. Agregar el préstamo
            boolean prestamoAgregado = prestamoDAO.agregarPrestamo(prestamo);

            if (prestamoAgregado) {
                // 2. Actualizar la disponibilidad del libro a false (ocupado)
                boolean disponibilidadActualizada = libroDAO.actualizarDisponibilidadLibro(libro.getId(), false);

                if (disponibilidadActualizada) {
                    // 3. Actualizar la interfaz
                    biblioteca.actualizarListaPrestamos();
                    actualizarTablaPrestamos();

                    JOptionPane.showMessageDialog(vista,
                            "Préstamo agregado correctamente.",
                            "Éxito",
                            JOptionPane.INFORMATION_MESSAGE);
                } else {
                    // Revertir el préstamo si no se pudo actualizar la disponibilidad
                    // (aquí necesitarías un método para eliminar préstamos)
                    JOptionPane.showMessageDialog(vista,
                            "Error al actualizar la disponibilidad del libro.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(vista,
                        "No se pudo agregar el préstamo a la base de datos.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista,
                    "Error al procesar el préstamo: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarTablaPrestamos() throws SQLException {
        DefaultTableModel modelo = (DefaultTableModel) vista.getPtableActivos().getModel();
        modelo.setRowCount(0); // Limpiar tabla

        PrestamoDAO dao = new PrestamoDAO();
        ObservableList<Prestamo> prestamosActualizados = dao.obtenerTodosPrestamos();

        for (Prestamo p : prestamosActualizados) {
            modelo.addRow(new Object[]{
                    p.getIdPrestamo(),
                    p.getFechaPrestamo(),
                    p.getFechaDevolucion(),
                    p.getId_libro(),
                    p.getId_usuario()
            });
        }
    }

    public Usuario obtenerUsuarioSeleccionado() throws SQLException {
        int fila = vista.getPTableUsuario().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista,
                    "Seleccione un usuario para realizar el préstamo.",
                    "Sin selección",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }

        DefaultTableModel modelo = (DefaultTableModel) vista.getPTableUsuario().getModel();
        int id = Integer.parseInt(modelo.getValueAt(fila, 0).toString());

        UsuarioDAO dao = new UsuarioDAO();
        Usuario usuario = dao.obtenerUsuarioPorId(id);
        System.out.println(usuario);
        return usuario;
    }

    public Libro obtenerLibroSeleccionado() throws SQLException {
        int fila = vista.getPTableLibro().getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista,
                    "Seleccione un libro para realizar el préstamo.",
                    "Sin selección",
                    JOptionPane.WARNING_MESSAGE);
            return null;
        }

        DefaultTableModel modelo = (DefaultTableModel) vista.getPTableLibro().getModel();
        int id = Integer.parseInt(modelo.getValueAt(fila, 0).toString());

        LibroDAO dao = new LibroDAO();
        Libro libro = dao.obtenerLibroPorId(id);
        System.out.println(libro);
        return libro;
    }

    public void cargarPrestamos() throws SQLException {
        String[] columns = {"ID", "Fecha Préstamo", "Fecha Devolución", "ID Libro", "ID Usuario"};
        DefaultTableModel modeloActivo = new DefaultTableModel(columns, 0);
        DefaultTableModel modeloVencido = new DefaultTableModel(columns, 0);

        // Asignar modelos a las tablas y scrolls
        vista.getPtableActivos().setModel(modeloActivo);
        vista.getPScrollActivos().setViewportView(vista.getPtableActivos());

        vista.getPTableVencidos().setModel(modeloVencido);
        vista.getPScrollVencidos().setViewportView(vista.getPTableVencidos());

        ObservableList<Prestamo> prestamos = biblioteca.obtenerPrestamos();

        for (Prestamo p : prestamos) {
            Object[] fila = {
                    p.getIdPrestamo(),
                    p.getFechaPrestamo(),
                    p.getFechaDevolucion(),
                    p.getId_libro(),
                    p.getId_usuario()
            };

            if (p.getEstadoPrestamo()) {
                modeloActivo.addRow(fila);
            } else {
                modeloVencido.addRow(fila);
            }
        }
    }

    public void limpiarTablaUsuarios() {
        vista.getPTableUsuario().clearSelection();
    }

    public void limpiarTablaLibros() {
        vista.getPTableLibro().clearSelection();
    }

    //============================================================
    //Pestana Autor

    public void pestanaAutor() {
        String[] columns = {"ID Libro", "Nombre"};
        DefaultTableModel modeloActivo = new DefaultTableModel(columns, 0);

        // Asignar modelos a las tablas y scrolls
        vista.getTableAutores().setModel(modeloActivo);
        vista.getScrollAutores().setViewportView(vista.getTableAutores());

        ObservableList<Autor> autores = biblioteca.obtenerAutores();

        for (Autor p : autores) {
            Object[] fila = {
                    p.getId_autor(),
                    p.getNombre()
            };
            modeloActivo.addRow(fila);

        }
    }
}




