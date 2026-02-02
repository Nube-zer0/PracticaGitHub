package PrimeraParte;

import java.util.Scanner;

public class UsoPersona {
    public static void  main(String []args) {
        Persona persona = new Persona();
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el nombre del persona ");
        persona.nombre = sc.next();

        System.out.println("Ingrese la edad de la persona ");
        persona.edad = sc.nextInt();
        System.out.println(persona.nombre + " nació en el año " + persona.obtenerAnyo(persona.edad));
    }
}
