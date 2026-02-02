package Excepciones;

public class Persona {
    private String nombre;
    private int edad;
    public Persona(String nombre, int edad) {
        if  (edad <= 0) {
            throw new IllegalArgumentException("Tiene que ser mayor a 0");
        }
        this.nombre = nombre;
        this.edad = edad;
    }
}
