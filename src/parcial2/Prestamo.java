package parcial2;

import java.io.Serializable;
import java.time.LocalDate;

public class Prestamo implements Serializable {
    private int idPrestamo;
    private Libro libro;
    private Socio socio;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean activo;

    public Prestamo(int idPrestamo, Libro libro, Socio socio, LocalDate fechaPrestamo) {
        this.idPrestamo = idPrestamo;
        this.libro = libro;
        this.socio = socio;
        this.fechaPrestamo = fechaPrestamo;
        this.activo = true; 
        this.libro.setDisponible(false);
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public Libro getLibro() {
        return libro;
    }

    public Socio getSocio() {
        return socio;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public boolean isActivo() {
        return activo;
    }
    
    public void registrarDevolucion(LocalDate fechaDevolucion) {
        if (activo) {
            this.fechaDevolucion = fechaDevolucion;
            this.activo = false;
            
        } else {
            System.out.println("El prestamo fue devuelto anteriormente");
        }
    }

    @Override
    public String toString() {
        return "Prestamo[ID=" + idPrestamo +
                ", Socio=" + socio.getNombre() + " " + socio.getApellido() + 
                ", Libro=" + libro.getTitulo() +
                ", Fecha prestamo=" + fechaPrestamo + 
                (activo ? ", Estado=Activo" : ", Fecha devolucion=" + fechaDevolucion) +
                "]";
    }
    
    
    
    
}
