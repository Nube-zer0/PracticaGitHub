package ClasesAvanzadas;

public class Persona {
    private Persona padre;
    String nombre;
    String apellido;
    Persona(Persona padre, String nombre, String apellido) {
    this.padre=padre;
    this.nombre=nombre;
    this.apellido=apellido;
    }

    Persona() {

    }

    public String getNombre() {
        return nombre;
    }

    public Persona getPadre() {
        return padre;
    }

    public String getApellido() {
        return apellido;
    }
}
