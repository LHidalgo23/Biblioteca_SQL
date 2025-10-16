package model;

import java.sql.Date;

public class Prestamo {
    private int idPrestamo;
    private Date fechaPrestamo;
    private Date fechaDevolucion;
    private int id_libro;
    private int id_usuario;

    public Prestamo(int idPrestamo, Date fechaPrestamo, Date fechaDevolucion, int id_libro, int id_usuario) {
        this.idPrestamo = idPrestamo;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.id_libro = id_libro;
        this.id_usuario = id_usuario;
    }

    // Constructor para nuevo préstamo (sin ID)
    public Prestamo(Date fechaPrestamo, Date fechaDevolucion, int id_libro, int id_usuario) {
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.id_libro = id_libro;
        this.id_usuario = id_usuario;
    }
    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public Date getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(Date fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public Date getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(Date fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public int getId_libro() {
        return id_libro;
    }

    public void setId_libro(int id_libro) {
        this.id_libro = id_libro;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public boolean getEstadoPrestamo() {
        if (fechaDevolucion != null && fechaPrestamo != null) {
            // Si hoy es antes o igual a la fecha de devolución, el préstamo sigue vigente
            Date hoy = new Date(System.currentTimeMillis());
            return !hoy.after(fechaDevolucion);
        }
        return false;
    }


    @Override
    public String toString() {
        return "Prestamo{" +
                "idPrestamo=" + idPrestamo +
                ", fechaPrestamo=" + fechaPrestamo +
                ", fechaDevolucion=" + fechaDevolucion +
                ", id_libro=" + id_libro +
                ", id_usuario=" + id_usuario +
                '}';
    }
}

