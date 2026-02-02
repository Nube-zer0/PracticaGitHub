package Array;

public class Viajero {
    String nombre;
    String apellidos;
    String DNI;
    String nacionalidad;
    String direccion;
    int codigo;
    public static int contador = 0;

    public Viajero(String nombre, String direccion, String nacionalidad, String apellidos, String DNI) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.nacionalidad = nacionalidad;
        this.apellidos = apellidos;
        this.DNI = DNI;
    }

    public Viajero() {
        this.nombre = "";
        this.direccion = "";
        this.nacionalidad = "";
        this.apellidos = "";
        this.DNI = "";
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
