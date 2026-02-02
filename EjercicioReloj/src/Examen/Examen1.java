package Examen;

import java.util.Arrays;
import java.util.Scanner;

public class Examen1 {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int tamanyo = solicitar();
        float[] numeros = new float[tamanyo];
        boolean inicializado = false;
        int opcion;


        do {
            System.out.println("0. Salir");
            System.out.println("1. Inicializar");
            System.out.println("2. Imprimir el valor máximo y su posición");
            System.out.println("3. Imprimir el valor mínimo y su posicion");
            System.out.println("4. Mostrar media");
            System.out.println("5. Imprimir array");
            System.out.println("Esperando opción...");
            opcion = sc.nextInt();

            switch (opcion) {
                case 0:
                    System.out.println("Gracias por usar el programa.");
                    break;
                case 1:
                    inicializar(numeros);
                    inicializado = true;
                    break;
                case 2:
                    if (!inicializado) {
                        System.out.println("Necesitas inicializar el array primero.(opcion1)");
                        break;
                    }
                    System.out.println(Arrays.toString(buscarMaximo(numeros)));
                    break;
                case 3:
                    if (!inicializado) {
                        System.out.println("Necesitas inicializar el array primero.(opcion1)");
                        break;
                    }
                case 4:
                    if (!inicializado) {
                        System.out.println("Necesitas inicializar el array primero.(opcion1)");
                        break;
                    }
                    System.out.println("Media: " + calcularMedia(numeros));
                case 5:
                    if (!inicializado) {
                        System.out.println("Necesitas inicializar el array primero.(opcion1)");
                        break;
                    }
            }


        } while (opcion !=0);
    }
    public static int solicitar() {
        int n;
        do {
            System.out.print("Introduzca la dimensión del array 1 y 10: ");
            n = sc.nextInt();
        } while (n <= 0 || n > 10);
        return n;
    }
    static String [] ordinales = {"primer", "segundo", "tercer", "cuarto", "quinto", "sexto", "septimo", "octavo", "noveno", "decimo"};

    public static String numeroOrdinal(int n) {
        return ordinales[n];
    }

    public static void inicializar(float[] ordinales) {
        for (int i = 0; i < ordinales.length; i++) {
            System.out.print("Introduce el " + numeroOrdinal(i) + " número: ");
            ordinales[i] = sc.nextFloat();
        }
    }

    public static int buscarPosicion(float[] posicion, float posicion2) {
        for (int i = 0; i < posicion.length; i++) {
            if (posicion[i] == posicion2) return i;
        }
        return -1;
    }

    public static float [] buscarMaximo(float[] rezoPorSiSaleBienMax) {
        float[] maximo = new float[2];
        int posicion = 0;
        for (int i = 1; i < rezoPorSiSaleBienMax.length; i++) {
            if (rezoPorSiSaleBienMax[i] > rezoPorSiSaleBienMax[0] ) {
                 maximo[0] = rezoPorSiSaleBienMax[i];
                posicion = i;
            }
        }

        maximo[1] = posicion;

        return maximo;
    }
    public static float[] buscarMinimo(float[] rezoPorSiSaleBienMin) {
        float[] minimo = new float[2];
        int posicion = 0;
        for (int i = 1; i > rezoPorSiSaleBienMin.length; i++) {
            if (rezoPorSiSaleBienMin[i] > rezoPorSiSaleBienMin[0] ) {
                minimo[0] = rezoPorSiSaleBienMin[i];
                posicion = i;
            }
        }
        minimo[1] = posicion;
        return minimo;
    }
    public static void imprimir(float[] impresora3000) {
        System.out.println(Arrays.toString(impresora3000));
    }
    public static float calcularMedia (float[] media){
        float suma = 0;
        for ( float i : media) {
            suma += i;
        }
        return suma / media.length;
    }
}
