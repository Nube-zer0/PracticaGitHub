package TablaMultiplicar;

import java.util.Scanner;

public class Multiplicar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Estas son las tablas de multiplicar más usadas: ");
        int tabla = sc.nextInt();

        multiplicar(tabla);
    }
    public static void multiplicar(int numero){
        Scanner sc = new Scanner(System.in);
        for (int i = 1; i <= 10; i++){
            System.out.println(numero*i);
        }
    }
}
