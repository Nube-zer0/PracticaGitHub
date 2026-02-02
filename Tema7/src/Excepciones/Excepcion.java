package Excepciones;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Excepcion {
    public static void main(String[] args) {
        try {
            Scanner sc = new Scanner(System.in);
            System.out.println("Introduce el dividendo: ");
            int dividendo = sc.nextInt();
            System.out.println("Introduce el divisor: ");
            int divisor = sc.nextInt();
            System.out.println("El resultado es: " + dividendo/divisor);
        } catch (InputMismatchException e){
            System.out.println("No se ha introducido el valor correcto");
        }


        System.out.println("Fin del programa");

    }
}
