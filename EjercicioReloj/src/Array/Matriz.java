package Array;
/*Haz una matriz (array de dos dimensiones) del tamaño que quieras, rellénalo de 0´s
y realiza un metodo que sea imprimirMatriz (int [][] matriz), el cual muestre por
pantalla el array*/

import java.util.Arrays;

public class Matriz {
    public static void main(String[] args) {
        int [][] matriz = new int[6][6];

        for(int i = 0; i < matriz.length; i++){
            Arrays.fill(matriz[i], 0);
        }

        imprimirMatriz(matriz);

    }

    public static void imprimirMatriz(int [][] matriz) {
        System.out.println(Arrays.deepToString(matriz));
    }
}
