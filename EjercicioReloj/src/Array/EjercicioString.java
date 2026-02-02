package Array;

import java.util.Scanner;

public class EjercicioString {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opciones;
        boolean terminar = true;

        do {
            System.out.println("1. Buscar cierta vocal en la palabra");
            System.out.println("2. Invertir palabra");
            System.out.println("3. Contar longitud de la palabra");
            System.out.println("4. Comparar dos palabras");
            System.out.println("5. Sustituir una vocal por otra");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opciones = sc.nextInt();
            sc.nextLine();

            String palabra2;
            String palabra1;
            String vocal1;
            String vocal2;

            switch(opciones){

                case 1:
                    System.out.print("Ingrese la palabra: ");
                    palabra1 = sc.nextLine();
                    System.out.print("Ingrese la vocal a buscar: ");
                    vocal1 = sc.nextLine();

                    System.out.print("La vocal"+vocal1+" se encuentra: "+buscarVocal(palabra1, vocal1)+" veces\n");
                    break;

                case 2:
                    System.out.print("Ingrese la palabra: ");
                    palabra1 = sc.nextLine();
                    System.out.println("La palabra invertida: "+invertirPalabra(palabra1)+"\n");
                    break;

                case 3:
                    System.out.print("Ingrese la palabra: ");
                    palabra1 = sc.nextLine();
                    System.out.print("La longitud de la palabra es: "+ contarLongitud(palabra1)+"\n");
                    break;

                case 4:
                    System.out.print("Ingrese la primera palabra: ");
                    palabra1 = sc.nextLine();
                    System.out.print("Ingrese la segunda palabra: ");
                    palabra2 = sc.nextLine();

                    if (compararPalabras(palabra1, palabra2)) {
                        System.out.println("Palabras iguales"+"\n");
                    }
                    else {
                        System.out.println("Palabras no iguales");
                    }

                    break;

                case 5:
                    System.out.print("Ingrese la palabra: ");
                    palabra1 = sc.nextLine();
                    System.out.print("Vocal a sustituir: ");
                    vocal1 = sc.nextLine();
                    System.out.print("Vocal nueva: ");
                    vocal2 = sc.nextLine();
                    System.out.println("La palabra con vocales sustituidas es: "+sustituirVocal(palabra1, vocal1, vocal2)+"\n");

                    break;

                case 6:
                    System.out.println("Has salido");
                    terminar = false;
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while(terminar);
    }

    public static int buscarVocal(String palabra, String vocal){
        int contador = 0;
        for(int i=0; i < palabra.length(); i++){
            if(String.valueOf(palabra.charAt(i)).equalsIgnoreCase(vocal))
                contador++;
        }
        return contador;
    }

    public static String invertirPalabra(String palabra){

        String palabraInvertida = "";

        for (int i= palabra.length() -1; i>=0; i--){
            palabraInvertida += palabra.charAt(i);
        }

        return palabraInvertida;
    }

    public static int contarLongitud(String palabra){
        return palabra.length();
    }

    public static boolean compararPalabras(String p1, String p2){
        return p1.equalsIgnoreCase(p2);
    }

    public static String sustituirVocal(String palabra, String v1, String v2){
        return palabra.replace(v1, v2);
    }
}
