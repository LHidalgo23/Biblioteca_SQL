package model;
import dao.*;
import data1.SQLExecutor;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class Biblioteca {
    private LibroDAO libro;
    private ListaLibros listaLibros;
    private UsuarioDAO usuario;
    private ListaUsuarios listaUsuarios;
    private PrestamoDAO prestamo;
    private ListaPrestamos listaPrestamos;
    private AutorDAO autor;
    private ListaAutores listaAutores;


    public Biblioteca() {
        libro = new LibroDAO();
        listaLibros = new ListaLibros();
        usuario= new UsuarioDAO();
        listaUsuarios= new ListaUsuarios();
        prestamo= new PrestamoDAO();
        listaPrestamos= new ListaPrestamos();
        autor= new AutorDAO();
        listaAutores= new ListaAutores();
    }


    public ObservableList<Libro> obtenerLibros() {
        LibroDAO libroDAO = new LibroDAO(); // asegurate de tener el DAO
        ObservableList<Libro> librosDesdeBD = libroDAO.obtenerTodosLibros(); // obtenés los libros

        listaLibros = new ListaLibros(); // inicializás la lista
        listaLibros.setLibros(librosDesdeBD); // le pasás los libros

        return listaLibros.getLibros(); // devolvés la lista para la interfaz
    }

    public void actualizarListaLibros() {
        ObservableList<Libro> librosDesdeBD = libro.obtenerTodosLibros();
        listaLibros.setLibros(librosDesdeBD);
    }

    public ObservableList<Usuario> obtenerUsuarios() {
        UsuarioDAO usuarioDAO= new UsuarioDAO(); // asegurate de tener el DAO
        ObservableList<Usuario> usuariosDesdeBD = usuarioDAO.obtenerTodosUsuarios(); // obtenés los libros

        listaUsuarios= new ListaUsuarios(); // inicializás la lista
        listaUsuarios.setLibros(usuariosDesdeBD); // le pasás los libros

        return listaUsuarios.getUsuarios(); // devolvés la lista para la interfaz
    }

    public void actualizarListaUsuarios() {
        ObservableList<Usuario> usuariosDesdeBD = usuario.obtenerTodosUsuarios();
        listaUsuarios.setLibros(usuariosDesdeBD);
    }

    public ObservableList<Prestamo> obtenerPrestamos() {
        PrestamoDAO prestamoDAO= new PrestamoDAO();// asegurate de tener el DAO
        ObservableList<Prestamo> prestamosdesdeBD = prestamoDAO.obtenerTodosPrestamos(); // obtenés los libros

        listaPrestamos= new ListaPrestamos(); // inicializás la lista
        listaPrestamos.setPrestamos(prestamosdesdeBD); // le pasás los libros

        return listaPrestamos.getPrestamos(); // devolvés la lista para la interfaz
    }

    public void actualizarListaPrestamos() {
        ObservableList<Prestamo> prestamosdesdeBD = prestamo.obtenerTodosPrestamos();
        listaPrestamos.setPrestamos(prestamosdesdeBD);
    }

    public ObservableList<Autor> obtenerAutores() {
        AutorDAO autorDAO= new AutorDAO();// asegurate de tener el DAO
        ObservableList<Autor> autoresdesdeBD = autorDAO.obtenerTodosAutor(); // obtenés los libros

        listaAutores = new ListaAutores(); // inicializás la lista
        listaAutores.setAutores(autoresdesdeBD); // le pasás los libros

        return listaAutores.getAutores(); // devolvés la lista para la interfaz
    }





}
