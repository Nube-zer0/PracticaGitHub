package EjercicioClase2;

import java.util.Scanner;

public class MetodoBoolean {
    public static boolean negative(int num) {
        return num < 0;
    }

    public static void main(String[] args) {
        int entrada;
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el valor de la entrada: ");
        entrada = sc.nextInt();

        System.out.println(negative(entrada));

    }
}
