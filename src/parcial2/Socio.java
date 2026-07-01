package parcial2;

public class Socio extends Persona {
    
    public Socio(String dni, String nombre, String apellido) {
        super(dni, nombre, apellido);
    }
    
    @Override
    public String getTipoPersona() {
        return "Socio";
    }
    
    @Override
    public String toString() {
        return "Socio [DNI=" + getDni() +
               ", Nombre=" + getNombre() + 
               " " + getApellido() + "]";
    }
}