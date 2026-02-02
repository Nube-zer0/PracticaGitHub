package Calculadora;

import java.util.Scanner;

public class Simulación {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();

        int a;
        int b;
        int entrada;
        boolean status = true;

        while (status) {
            System.out.println("Seleccione una opción: ");
            System.out.println("1. Suma ");
            System.out.println("2. Resta ");
            System.out.println("3. Multiplicacion ");
            System.out.println("4. Division ");
            System.out.println("5. Salir ");
            entrada = sc.nextInt();

            System.out.println("Vamos a restar 2 números, indique el primero: ");
            a = sc.nextInt();
            System.out.println("Ahora indique el segundo número: ");
            b = sc.nextInt();

            if (entrada==1){
                System.out.println("Resultado: "+calculadora.suma(a,b));
                status = false;
            }
            if (entrada==2){

                System.out.println("Resultado: "+calculadora.resta(a,b));
                status = false;
            }
            if (entrada==3){
                System.out.println("Resultado: "+calculadora.multiplicacion(a,b));
                status = false;
            }
            if (entrada==4){
                System.out.println("Resultado: "+calculadora.division(a,b));
                status = false;
            }
            if(entrada==5){
                System.out.println("Salio del programa");
                status = false;
            }
        }
    }
}

