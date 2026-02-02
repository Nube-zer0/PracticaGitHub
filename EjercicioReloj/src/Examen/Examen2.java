package Examen;

import java.util.Scanner;

public class Examen2 {
    public static void main(String[] args) {
        String[][] vecinos = new String[3][2];

        inicializar(vecinos);

        System.out.println("Vecinos: ");
        imprimir(vecinos);

        System.out.println("Cuotas totales de comunidad: " + cuotasComunidad(vecinos));

        System.out.print("¿Quieres buscar un vecino? s/n: ");
        char comprobar = sc.next().charAt(0);

        if (comprobar == 's' || comprobar == 'S') {
            System.out.print("Nombre a buscar: ");
            String nombre = sc.next();
            int numero = buscarVecino(vecinos, nombre);
            System.out.println("Número de vecinos llamados " + nombre + ": " + numero);
        }
    }
    static Scanner sc = new Scanner(System.in);

    public static void inicializar(String[][] inicializar) {
        String[] ordinales = {"primero ", "segundo ", "tercero "};
        char[] letras = {'A', 'B'};
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print("Nombre del propietario del " + ordinales[i] + letras[j] + " : ");
                inicializar[i][j] = sc.next();
            }
        }
    }
    public static void imprimir(String[][] imprimir) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.println("Planta " + (i + 1) + ", Puerta " + (j == 0 ? "A" : "B") + ": " + imprimir[i][j]);
            }
        }
    }
    public static float cuotasComunidad(String[][] cuotas) {
        float[] tarifas = {50.25F, 78.15F, 96.4F};
        float total = 0;
        for (int i = 0; i < 3; i++) total += tarifas[i] * 2;
        return total;
    }
    public static int buscarVecino(String[][] buscar, String nombre) {
        int contar = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                if (buscar[i][j].equalsIgnoreCase(nombre)) contar++;
            }
        }
        return contar;
    }
}



