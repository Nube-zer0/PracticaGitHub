package Array;

import java.time.LocalDate;
import java.time.Period;

public class Persona {
    String dni;
    String nombre;
    String apellido;
    LocalDate fechaNacimiento;
    LocalDate anyos;

    public Persona(String dni) {
        this.dni = dni;
    }

    public static int contador = 0;

    public Persona() {contador++;}

    public void dormir(){
        System.out.println("Está durmiendo");
    }

    public void comer() {
        System.out.println("Está comiendo");
    }

    public Persona(String dni, String nombre, LocalDate fechaNacimiento, String apellido) {
        this.dni = dni;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.apellido = apellido;
        contador++;
    };

    public Persona (String nombre, String apellido){
        this.nombre = nombre;
        this.apellido = apellido;
        contador++;
    }

    public String getNombre() {
        return nombre;
    }

    public String setNombre(String nombre) {
        this.nombre = nombre;
        return nombre;
    }

    public LocalDate getAnyos() {return anyos;}

    public LocalDate getFechaNacimiento () {return fechaNacimiento;}

    public void calcularAnyo(){
        this.anyos = LocalDate.ofEpochDay(Period.between(fechaNacimiento, LocalDate.now()).getYears());
    }

    public void setFechaNacimiento (int anyo, int mes, int dia){
        this.fechaNacimiento=LocalDate.of(anyo,mes,dia);
        calcularAnyo();
    }
}