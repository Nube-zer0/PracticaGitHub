import java.util.Scanner;

//Ejercicio1
public class EjercicioJorgeMateo {
    public static void main(String[] args) {
        int a, b, mayor, menor = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Vamos a empezar por el ejercicio 1");

        System.out.println("Introduzca el valor de a: ");
        a = sc.nextInt();
        System.out.println("Introduzca el valor de b: ");
        b = sc.nextInt();
        mayor = a;
        menor = b;
        if (a < b) {
            mayor = b;
            menor = a;
        }
        System.out.println("El valor de mayor es " + mayor + " y el número menos es " + menor);

        //Ejercicio2
        System.out.println("Ejercicio 2");

        int numeropar;

        System.out.print("Introduce un número: ");
        numeropar = sc.nextInt();

        if (numeropar % 2 == 0) {
            System.out.println("El número " + numeropar + " es par.");
        } else {
            System.out.println("El número " + numeropar + " es impar.");
        }

        //Ejercicio3
        System.out.println("Ejercicio 3");

        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        //Ejercicio4
        System.out.print("Ejercicio 4 ");


        System.out.print("Introduce un número: ");
        int numero = sc.nextInt();

        System.out.println("Tabla de multiplicar del " + numero + ":");
        for (int j = 1; j <= 10; j++) {
            System.out.println(numero + " x " + j + " = " + (numero * j));
        }

        //Ejercicio5
        System.out.print("Ejercicio 5 ");

        System.out.print("Dime los números que quieres ingresar: ");
        int cantidad = sc.nextInt();
        int suma = 0;
        for (int k = 1; k <= cantidad; k++) {
            System.out.print("Introduce el número " + k + ": ");
            int numero1 = sc.nextInt();
            suma += numero1;
        }
        System.out.println("La suma total es: " + suma);

        //Ejercicio6
        System.out.print("Ejercicio 6 ");

        boolean primo = true;
        System.out.print("Indica el número para ver si es primo o no ");
        int numeroprimo = sc.nextInt();

        for (int h = 2; h < numeroprimo; h++) {
            if (numeroprimo % h == 0) {
                primo = false;
                break;
            }
           }
        if (primo) {
            System.out.println(numeroprimo + " es primo.");
        }
        else {
            System.out.println(numeroprimo + " no es primo.");
        }

        //Ejercicio 7
        System.out.print("Ejercicio 7 ");

        System.out.println("Dime 3 número para ordenarlos en ascendente");
        int numeroordenado1 = sc.nextInt();
        int numeroordenado2 = sc.nextInt();
        int numeroordenado3 = sc.nextInt();

        int d = numeroordenado1;
        int e = numeroordenado2;
        int f = numeroordenado3;

        if (d > e) { int temp = d; d = e; e = temp; }
        if (d > f) { int temp = d; d = f; f = temp; }
        if (e > f) { int temp = e; e = f; f = temp; }

        System.out.println("Los números en ascendente son: " + d + ", " + e + ", " + f);

        //Ejercicio 8
        System.out.print("Ejercicio 8 ");

        int naleatorio = (int) (Math.random() * 100);
        int x;
        System.out.println("He generado un número secreto, intenta adivinarlo");

        do {
            System.out.println("Dime un número:  ");
            x = sc.nextInt();
            if (x<naleatorio) {
                System.out.println("El número secreto es mayor");
            }
            if (x>naleatorio) {
                System.out.println("El número secreto es menor");
            }

        } while (x!=naleatorio);
        System.out.println("Has acertado el número.");

        //Ejercicio 9
        System.out.println("Ejercicio 9 ");

        int naleatorio2 = (int) (Math.random() * 100);
        int s;
        int nintentos = 0;
        System.out.println("He generado un número secreto, intenta adivinarlo");

        do {
            nintentos++;
            System.out.println("Dime un número:  ");
            s = sc.nextInt();
            if (s<naleatorio2) {
                System.out.println("El número secreto es mayor");
            }
            if (s>naleatorio2) {
                System.out.println("El número secreto es menor");
            }

        } while (s!=naleatorio2);
        System.out.println("Has acertado el número.");
        System.out.println("El número de intentos usados es: " + nintentos);
    }
}