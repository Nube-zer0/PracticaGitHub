package EjercicioClase2;

import java.util.Scanner;

public class Palabra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabra = "cara";
        char vocal;

        System.out.println("Entra una vocal: ");
        vocal = sc.next().charAt(0);

        System.out.println(CompararPalabra(vocal,palabra));
    }
    public static int CompararPalabra(char vocal, String palabra) {
        int conteo = 0;

        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == vocal) {
                conteo++;
            }
        }

        if (conteo>1) {
            return conteo;
        }

        else  {
            return -1;
        }
    }
}
