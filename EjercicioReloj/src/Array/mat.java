package Array;

import java.util.Scanner;
import java.time.LocalDate;

public class mat {
    public static void main(String[] args) {
        Persona persona1 = new Persona("Lope"," Garcia");
        Persona persona2 = new Persona("Arturo"," Guerrero");
        Persona persona3 = new Persona();
        String nombre = "";

        persona1.dormir();
        persona1.comer();


        System.out.println(persona1.nombre);
        System.out.println(persona2.nombre);
        System.out.println(persona1.contador);

    }
}