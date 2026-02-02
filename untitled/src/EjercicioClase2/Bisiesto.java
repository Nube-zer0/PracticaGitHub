package EjercicioClase2;

import java.util.Scanner;

public class Bisiesto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese año: ");
        int entrada = sc.nextInt();

        System.out.println(siBisiesto(entrada));

    }
    public static boolean siBisiesto(int entrada) {
        return entrada % 400 == 0 || entrada % 4 == 0 && (entrada % 100 != 0);
    }
}
