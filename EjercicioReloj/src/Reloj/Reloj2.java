package Reloj;

import java.util.Scanner;

public class Reloj2 {
    public static void main(String[] args) throws InterruptedException {
        int dia;
        int hora;
        int minuto;
        int segundo;
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime los segundos por los que empezar");
        segundo = sc.nextInt();
        System.out.println("Dime los minutos por los que empezar");
        minuto = sc.nextInt();
        System.out.println("Dime los horas por los que empezar");
        hora = sc.nextInt();
        System.out.println("Dime los dias por los que empezar");
        dia = sc.nextInt();

        do {
            segundo++;
            Thread.sleep(1000);
            System.out.print("\r" + "Dias "+ dia + " Horas " + hora + " Minutos " + minuto + " Segundos " + segundo + " ");
            if (segundo == 60) {
                segundo = 0;
                minuto++;
            }
            if (minuto == 60) {
                minuto = 0;
                hora++;
            }
            if (hora == 24) {
                hora = 0;
                dia++;
            }
        } while (dia != 3);
        System.out.println("Ya has llegado a 3 dias.");
    }
}
