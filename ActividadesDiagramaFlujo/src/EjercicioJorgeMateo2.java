import java.util.Scanner;

public class EjercicioJorgeMateo2 {
    public static void main(String[] args) {
        int edad;
        int nacimiento;
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su edad: ");
        edad = sc.nextInt();

        nacimiento = 2025 - edad;

        if (edad <= 0) {
            System.out.println("Introduzca una edad permitida");
        }

        else {

            if (nacimiento > 1930 && nacimiento < 1948) {
                System.out.println("Perteneces a la generación de Silent Generation.");
            }

            else if (nacimiento > 1949 && nacimiento < 1968) {
                    System.out.println("Perteneces a la generación de Baby Boom.");
            }

            else if (nacimiento > 1969 && nacimiento < 1980) {
                System.out.println("Perteneces a la generación de Generación X.");
            }
            else if (nacimiento > 1981 && nacimiento < 1993) {
                System.out.println("Perteneces a la generación de Generación Y.");
            }
            else if (nacimiento > 1994 && nacimiento < 2010) {
                System.out.println("Perteneces a la generación de Generación Z.");
            }

        }
    }
}