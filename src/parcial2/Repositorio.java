package parcial2;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Repositorio<T> implements Serializable {
    private List<T> elementos;
    
    public Repositorio() {
        elementos = new ArrayList<>();
    }
    
    public void agregar(T objeto) {
        elementos.add(objeto);
    }
    
    public void eliminar(T objeto) {
        elementos.remove(objeto);
    }
    
    public List<T> listar() {
        return new ArrayList<>(elementos);
    }
    
    public T buscar(int indice) {
        if (indice >= 0 && indice < elementos.size()) {
            return elementos.get(indice);
        }
        return null;
    }
    
    public boolean estaVacio() {
        return elementos.isEmpty();
    }
    
    public int cantidad() {
        return elementos.size();
    }
}
