package Array;

import java.util.Arrays;
public class NumerosRepetidos {
    public static void main(String[] args) {
        int[] original = {1,3,4,2,5,4,3,1,2,4,3,2,5,1,2,3,4,5,3,1,5,4,2,3,1,3,1,4,3,2,5,5,2,1,3};

        int[] temp = new int[original.length];
        int Contador = 0;

        for (int i = 0; i < original.length; i++) {
            int val = original[i];
            boolean existe = false;
            for (int j = 0; j < Contador; j++) {
                if (temp[j] == val) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                temp[Contador++] = val;
            }
        }

        int[] sinRepetidos = new int[Contador];
        for (int i = 0; i < Contador; i++) {
            sinRepetidos[i] = temp[i];
        }

        System.out.println("Array original: " + Arrays.toString(original));
        System.out.println("Array sin repetidos: " + Arrays.toString(sinRepetidos));
    }
}
