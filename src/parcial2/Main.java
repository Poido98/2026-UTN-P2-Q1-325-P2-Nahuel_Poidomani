package parcial2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1. Registrar socio");
            System.out.println("2. Registrar libro");
            System.out.println("3. Listar socios");
            System.out.println("4. Listar libros");
            System.out.println("5. Buscar libro por codigo");
            System.out.println("6. Registrar prestamo");
            System.out.println("7. Registrar devolucion");
            System.out.println("8. Mostrar prestamos activos");
            System.out.println("9. Generar informe institucional");
            System.out.println("10. Guardar datos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            
            opcion = sc.nextInt();
            sc.nextLine();
            
            switch (opcion) {
                case 1:
                    System.out.print("DNI: ");
                    String dni = sc.nextLine().trim();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine().trim();
                    System.out.print("Apellido: ");
                    String apellido = sc.nextLine().trim();
                    biblioteca.registrarSocio(new Socio(dni, nombre, apellido));
                    break;
                
                case 2:
                    System.out.print("Codigo: ");
                    String codigo = sc.nextLine().trim();
                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine().trim();
                    System.out.print("Autor: ");
                    String autor = sc.nextLine().trim();
                    System.out.print("Anio publicacion: ");
                    int anio = sc.nextInt();
                    sc.nextLine();
                    biblioteca.registrarLibro(new Libro(codigo, titulo, autor, anio));
                    break;
                    
                case 3:
                    biblioteca.listarSocios();
                    break;
                    
                case 4:
                    biblioteca.listarLibros();
                    break;
                    
                case 5:
                    System.out.print("Ingrese codigo de libro: ");
                    String buscarCodigo = sc.nextLine().trim();
                    Libro libro = biblioteca.buscarLibroPorCodigo(buscarCodigo);
                    if (libro != null) {
                        System.out.println(libro);
                    } else {
                        System.out.println("Libro no encontrado");
                    }
                    break;
                    
                case 6:
                    System.out.print("ID prestamo (solo numero): ");
                    int idPrestamo = Integer.parseInt(sc.nextLine());
                    System.out.print("Codigo libro: ");
                    String codigoLibro = sc.nextLine().trim();
                    System.out.print("DNI socio: ");
                    String dniSocio = sc.nextLine().trim();
                    biblioteca.realizarPrestamo(idPrestamo, codigoLibro, dniSocio);
                    break;
                    
                case 7:
                    System.out.print("ID prestamo a devolver: ");
                    int idDev = Integer.parseInt(sc.nextLine());
                    biblioteca.registrarDevolucion(idDev);
                    break;
                    
                case 8:
                    biblioteca.listaPrestamosActivos();
                    break;
                    
                case 9:
                    biblioteca.exportar("infome.txt");
                    break;
                    
                case 10:
                    biblioteca.guardarDatos();
                    break;
                    
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                    
                default:
                    System.out.println("Opcion invalida");
            }
        } while (opcion != 0);
        
        sc.close();
    }
}
