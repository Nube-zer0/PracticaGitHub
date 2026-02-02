package PalabraInvertida;

import java.util.Scanner;

public class PalabraPasada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime una palabra para invertir: ");
        String palabra = sc.nextLine();
        String invertida = new StringBuilder(palabra).reverse().toString();
        System.out.println("Tu palabra invertida es: " + invertida);
    }
}

