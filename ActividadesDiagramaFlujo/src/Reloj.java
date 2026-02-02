import java.io.IOException;

public class Reloj {
    public static void main(String[] args) throws InterruptedException {
        int dia = 0;
        int hora = 0;
        int minuto = 0;
        int segundo = 0;
        do {
            segundo = segundo + 1;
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
        } while (dia <=3);
    }
}
