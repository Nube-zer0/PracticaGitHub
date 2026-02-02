package Reloj;

import java.util.Scanner;

public class CalendarioMes {
    public static void main(String[] args) {
        //Profe han habido algunos comandos que busque por internet, pero no hice nada con ia, lo hice con apuntes y algo de busqueda en internet
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el año: ");
        int anio = sc.nextInt();

        System.out.print("Introduce el número del mes (1=Enero, ..., 12=Diciembre): ");
        int mes = sc.nextInt();

        System.out.print("Introduce el día de la semana en que empieza el mes (1=Lunes, ..., 7=Domingo): ");
        int diaInicio = sc.nextInt();

        int[] diasPorMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        String[] nombreMes = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        String[] diasSemana = {"Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom"};

        if (mes == 2 && ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0))) {
            diasPorMes[1] = 29;
        } else {
            diasPorMes[1] = 28;
        }

        int diasMes = diasPorMes[mes - 1];
        System.out.println("\nCalendario de " + nombreMes[mes - 1] + " de " + anio + ":\n");
        for (String dia : diasSemana) {
            System.out.print(dia + "\t");
        }
        System.out.println();

        int actual = 1;

        for (int i = 1; i < diaInicio; i++) {
            System.out.print("\t");
        }

        for (int i = diaInicio; actual <= diasMes; i++) {
            System.out.print(actual + "\t");
            if (i % 7 == 0) {
                System.out.println();
                i = 0;
            }
            actual++;
        }
        System.out.println();
    }
}