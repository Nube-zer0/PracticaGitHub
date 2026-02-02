package Array;

import java.util.Scanner;
import java.util.Arrays;

public class PracticaProgramacionArturoJorgeMateo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean status = true;
        String [] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        float[] temperaturaMeses = null;

        do {
            System.out.println("0. Salir");
            System.out.println("1. Inicializar un array que recoja la temperatura media de cada mes del año");
            System.out.println("2. Sacar el mes con mayor temperatura");
            System.out.println("3. Sacar el mes con menor temperatura");
            System.out.println("4. Imprimir la temperatura del mes introducido por teclado");
            System.out.println("5. Mostrar temperatura media de los meses de verano");
            System.out.println("6. Mostrar temperatura media de los meses de invierno");
            System.out.println("7. Comparar si temperatura de los meses(enumerados) introducidos son iguales");
            int entrada = sc.nextInt();
            switch (entrada) {
                case 0:
                {
                    System.out.println("Saliendo...");
                    status = false;
                    break;
                }
                case 1:
                {
                        System.out.println("Has seleccionado..");
                        temperaturaMeses = inicializarArray(meses);
                        System.out.println(Arrays.toString(temperaturaMeses));
                        break;
                }
                case 2:
                {
                    System.out.println("Has seleccionado..");
                    System.out.println("Mayor temperatura de los meses es: "+mayorTemperatura(temperaturaMeses, meses));

                    break;
                }
                case 3:
                {
                    System.out.println("Has seleccionado..");
                    System.out.println("Menor temperatura de los meses es: "+menorTemperatura(temperaturaMeses, meses));
                break;
                }
                case 4:
                {
                }
                case 5:
                {
                    System.out.println("Has seleccionado..");
                    mostrarTemperaturaMediaVerano(temperaturaMeses);
                    break;
                }
                case 6:
                {
                    System.out.println("Has seleccionado..");
                    mostrarTemperaturaMediaInvierno(temperaturaMeses);
                    break;
                }
                case 7:
                {
                }
                default:
                    System.out.println("Entrada invalida, intentalo de nuevo.");
                    break;
            }
        } while (status);
    }
    public static float[] inicializarArray(String[] meses) {
        Scanner sc = new Scanner(System.in);
        float [] temperaturaMeses = new float[meses.length];
        for (int i = 0; i < meses.length; i++) {
            System.out.println("Introduce la temperatura del mes de "+meses[i]+" : ");
            int temperatura = sc.nextInt();
            temperaturaMeses[i] = temperatura;
        }
        return temperaturaMeses;
    }
    public static float mayorTemperatura (float[] temperaturas, String[] meses) {

        float []mayorTemperatura = temperaturas.clone();
        Arrays.sort(mayorTemperatura);

        return mayorTemperatura[11];
    }
    public static float menorTemperatura (float[] temperaturas, String[] meses) {

        float [] menorTemperatura = temperaturas.clone();
        Arrays.sort(menorTemperatura);

        return menorTemperatura[0];
    }

    public static void mostrarTemperaturaMediaVerano (float[] temperaturas) {
            float suma = temperaturas[5]+temperaturas[6]+temperaturas[7];
            float media = suma / 3;
            System.out.println("La temperatura media de los meses de verano es: " + media);
    }
    public static void mostrarTemperaturaMediaInvierno (float[] temperaturas) {
        float suma = temperaturas[11]+temperaturas[0]+temperaturas[1];
        float media = suma / 3;
        System.out.println("La temperatura media de los meses de invierno es: " + media);
    }
}


