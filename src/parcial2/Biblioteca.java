package parcial2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Biblioteca implements Serializable {
    private Repositorio<Libro> repositorioLibros;
    private Repositorio<Socio> repositorioSocios;
    private Repositorio<Prestamo> repositorioPrestamos;
    
    public Biblioteca() {
        repositorioLibros = new Repositorio<>();
        repositorioSocios = new Repositorio<>();
        repositorioPrestamos = new Repositorio<>();
    }
    
    public void registrarLibro(Libro libro) {
        for (Libro l : repositorioLibros.listar()) {
            if (l.getCodigo().equalsIgnoreCase(libro.getCodigo())) {
                System.out.println("Ya existe un libro con el codigo: " + libro.getCodigo());
                return;
            }
        }
        repositorioLibros.agregar(libro);
        System.out.println("Libro registrado con exito: " + libro.getTitulo());
    }
    
    public void listarLibros() {
        for (Libro l : repositorioLibros.listar()) {
            System.out.println(l);
        }
    }
    
    public Libro buscarLibroPorCodigo(String codigo) {
        for (Libro l : repositorioLibros.listar()) {
            if (l.getCodigo().equalsIgnoreCase(codigo)) {
                return l;
            }
        }
        return null;
    }
    
    public void registrarSocio(Socio socio) {
        for (Socio s : repositorioSocios.listar()) {
            if (s.getDni().equalsIgnoreCase(socio.getDni())) {
                System.out.println("Ya existe un socio con el DNI: " + socio.getDni());
                return;
            }
        }
        repositorioSocios.agregar(socio);
        System.out.println("Socio registrado con exito: " + socio.getNombre());
    }
    
    public void listarSocios() {
        for (Socio s : repositorioSocios.listar()) {
            System.out.println(s);
        }
    }
    
    public void realizarPrestamo(int idPrestamo, String codigoLibro, String dniSocio) {
        Libro libro = buscarLibroPorCodigo(codigoLibro);
        if (libro == null) {
            System.out.println("No existe un libro con codigo: " + codigoLibro);
            return;
        }
        if (!libro.isDisponible()) {
            System.out.println("El libro no esta disponible");
            return;
        }
        
        Socio socio = null;
        for (Socio s : repositorioSocios.listar()) {
            if (s.getDni().equalsIgnoreCase(dniSocio)) {
                socio = s;
                break;
            }
        }
        if (socio == null) {
            System.out.println("No existe socio con DNI: " + dniSocio);
            return;
        }
        
        Prestamo prestamo = new Prestamo(idPrestamo, libro, socio, LocalDate.now());
        repositorioPrestamos.agregar(prestamo);
        System.out.println("Prestamo registrado con exito");
        
    }
    
    public void registrarDevolucion(int idPrestamo) {
        for (Prestamo p : repositorioPrestamos.listar()) {
            if (p.getIdPrestamo() == idPrestamo && p.isActivo()) {
                p.registrarDevolucion(LocalDate.now());
                System.out.println("Devolucion registrada para prestamo ID:" + idPrestamo);
                return;
            }
        }
        System.out.println("No se encontro un prestamo activo con ID: " + idPrestamo);
    }
    
    public void listaPrestamosActivos() {
        for (Prestamo p : repositorioPrestamos.listar()) {
            if (p.isActivo()) {
                System.out.println(p);
            }
        }
    }
    
    public List<Libro> getLibros() {
        return repositorioLibros.listar();
    }
    
    public List<Socio> getSocios() {
        return repositorioSocios.listar();
    }
    
    public List<Prestamo> getPrestamos() {
        return repositorioPrestamos.listar();
    }

    public void exportar(String rutaArchivo) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(rutaArchivo))) {
            writer.write("==== REPORTE DE PRESTAMOS ACTIVOS ====\n");
            writer.write("Fecha y hora: " + LocalDateTime.now());
            writer.write("Cantidad de socios: " + getSocios().size());
            writer.write("Cantidad de libros: " + getLibros().size());
            
            for (Prestamo p : repositorioPrestamos.listar()) {
                if (p.isActivo()) {
                    writer.write("Cantidad de prestamos activos: " + p);
                }
            }
            
            for (Libro l : repositorioLibros.listar()) {
                if (l.isDisponible()) {
                    writer.write("Cantidad de libros disponibles: " + l);
                }
            }
            
//            for (Prestamo p : repositorioPrestamos.listar()) {
//                if (p.isActivo() && p.) {
//                    writer.write("Libro mas solicitado: " + p);
//                }
//            }
            
//            Libro libroMasSolicitado = getPrestamos()
            writer.write("==============================================");
            
            System.out.println("Reporte exportado correctamente en: " + rutaArchivo);
        } catch (IOException e) {
            System.out.println("Error al exportar el informe: " + e.getMessage());
        }
    }
    
    public void guardarDatos() {
        ArchivoUtil.guardarLista(getLibros(), "libros.dat");
        ArchivoUtil.guardarLista(getSocios(), "socios.dat");
        ArchivoUtil.guardarLista(getPrestamos(), "prestamos.dat");
    }
    
}
