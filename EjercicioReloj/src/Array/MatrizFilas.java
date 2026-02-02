package Array;
/*Pide al usuario un número para filas y otro para columnas y escribe una matriz que
enumere cada una de las casillas, llamando a un metodo imprimirMatriz(int f, int c).
Ej 2 filas y 3 columnas:
1 2 3
4 5 6
*/

import java.util.Scanner;

public class MatrizFilas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime un número de filas: ");
        int filas = sc.nextInt();
        System.out.println("Dime un número de columnas: ");
        int columnas = sc.nextInt();
        int [][] matriz = new int[filas][columnas];

        imprimirMatriz(filas, columnas);
    }

    public static void imprimirMatriz(int filas, int columnas) {
        int contador = 1;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(contador + " ");
                contador++;
            }
            System.out.println();
        }
    }
}
