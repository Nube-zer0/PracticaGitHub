package Array;

/*Realiza un metodo que escriba una matriz identidad. Para ello pide el tamaño de la
matriz cuadrada y escribe odo 0, menos la diagonal, la cual serán 1
Ej: si el tamaño es 4, se generará la siguiente matriz 4x4:
1 0 0 0
0 1 0 0
0 0 1 0
0 0 0 1*/

import java.util.Arrays;
import java.util.Scanner;

public class MatrizIdentidad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el tamaño de la matriz: ");
        int matriz = sc.nextInt();

        imprimirMatriz(matriz);

    }
    public static void imprimirMatriz(int tamanyo) {
        int [][] matriz = new int[tamanyo][tamanyo];
        for (int i = 0; i < tamanyo; i++) {
            for (int j = 0; j < tamanyo; j++) {
                if (i == j) {
                    matriz[i][j] = 1;
                } else {
                    matriz[i][j] = 0;
                }
            }
        }

        for (int i = 0; i < tamanyo; i++) {
            for (int j = 0; j < tamanyo; j++) {
                System.out.print(matriz[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
