package EjercicioClase2;

import java.util.Scanner;

public class ValorSecreto {
    public static void main(String[] args) {
        String entrada;
        Scanner sc = new Scanner(System.in);

        System.out.println("Ingrese el valor de la entrada: ");
        entrada = sc.nextLine();

        switch(entrada){
            case "secreto": {
                System.out.println(secreto());
            }
        }
    }

    public static int secreto() {
        return 50;
    }
}
