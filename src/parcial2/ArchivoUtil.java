package parcial2;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

public class ArchivoUtil {
    
    public static <T> void guardarLista(List<T> lista, String nombreArchivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nombreArchivo))) {
            oos.writeObject(lista);
            System.out.println("Datos guardados en: " + nombreArchivo);
        } catch (IOException e) {
            System.out.println("Error al guardar datos en " + nombreArchivo + ": " + e.getMessage());
        }
    }
    
    @SuppressWarnings("unchecked")
    public static <T> List<T> cargarLista(String nombreArchivo) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nombreArchivo))) {
            List<T> lista = (List<T>) ois.readObject();
            System.out.println("Datos cargados desde: " + nombreArchivo);
            return lista;
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado: " + nombreArchivo);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar datos desde " + nombreArchivo + ": " + e.getMessage());
        }
        return null;
    }
}