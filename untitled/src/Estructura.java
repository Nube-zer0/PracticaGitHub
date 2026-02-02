import java.util.Scanner;

/*public class Estructura {
    public static void main(String[] args) {
        int a,b,mayor,menor = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca el valor de a: ");
        a=sc.nextInt();
        System.out.println("Introduzca el valor de b: ");
        b=sc.nextInt();
        mayor=a;
        menor=b;
        if(a<b){
            mayor=b;
            menor=a;
        }
        else {
            mayor=a;
            menor=b;
        }
        System.out.println("El valor de mayor es "+mayor+ " y el número menos es " + menor);
    }
}*/
/*public class Estructura {
    public static void main(String[] args) {
        int edad=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese su edad: ");
        edad = sc.nextInt();

        if (edad>=0 && edad<=5){
            System.out.println("Educación infantil");
        }
        else if (edad>=6 && edad<=12){
            System.out.println("Educación primaria");
        }
        else if (edad>=13 && edad<=17){
            System.out.println("Educación Secundaria");
        }
        else {
            System.out.println("Universidad y FP");
        }
    }
}*/
/*public class Estructura {
    public static void main(String[] args) {
        int dia=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un valor del 1 al 7: ");
        dia = sc.nextInt();
        switch (dia) {
            case 1: {
                System.out.println("Es lunes");
                break;
            }
            case 2: {
                System.out.println("Es martes");
                break;
            }
            case 3: {
                System.out.println("Es miercoles");
                break;
            }
            case 4: {
                System.out.println("Es jueves");
                break;
            }
            case 5: {
                System.out.println("Es viernes");
                break;
            }
            case 6: {
                System.out.println("Es sabado");
                break;
            }
            case 7: {
                System.out.println("Es domingo");
                break;
            }
            default:
                System.out.println("Ha introducido un valor invalido");
                break;
        }
    }
}*/
/*
public class Estructura {
    public static void main(String[] args) {
        for (;;) {
            System.out.print("Bucle infinito");
        }
    }
}*/
/*public class Estructura {
    public static void main(String[] args) {
        System.out.println("Vamos a mostrar por pantalla los números del 1 al 100");
        for (int i = 1; i <= 100; i++) {
            System.out.println(i);
        }
        System.out.println("Vamos a mostrar por pantalla los números del 100 al 1");
        for (int j = 100; j > 0 ; j--) {
            System.out.println(j);
        }
    }
}*/
/*
public class Estructura {
    public static void main(String[] args) {
        System.out.println("Vamos a mostrar por pantalla los números del 1 al 100");
        for (int i = 1; i <= 100; i++) {
            System.out.println(i);
        }
        System.out.println("Vamos a mostrar por pantalla los números del 100 al 1");
        for (int j = 100; j > 0 ; j--) {
            System.out.println(j);
        }
        System.out.println("Vamos a mostrar los pares: ");
        for (int e = 1; e <= 100; e++) {
            if (e % 2 == 0) {
                System.out.println(e);
            }
        }
    }
}*/
/*
public class Estructura {
    public static void main(String[] args) {
        int numero=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca el número desde cual quiere contrar hasta 100: ");
        numero = sc.nextInt();
        if (numero>100){
            System.out.println("Ese número es mayor que 100");
        }
        while (numero<100){
            System.out.println(numero);
            numero++;
        }
    }
}*/
/*
public class Estructura {
    public static void main(String[] args) {
        int numero=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca el número desde cual quiere contrar hasta 100: ");
        numero = sc.nextInt();
        if (numero>100){
            System.out.println("Ese número es mayor que 100");
        }
        while (numero<100){
            if (numero%2==0){
                System.out.println(numero);
            }
            numero++;
        }
    }
}*/
/*public class Estructura {
    public static void main(String[] args) {
        int numero =0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca el número desde el cual quiere contar hasta 100: ");
        numero = sc.nextInt();
        do {
            System.out.println(numero);
            numero++;
        } while (numero <= 100);
    }
}*/
/*
public class Estructura {
    public  static void main(String[] args){
        for (int j=1;j<=3; j++){
            System.out.println("Interacción "+j);
            if(j<3){continue;}
            System.out.println("Saliendo del bucle ");
        }
        System.out.println("Fuera del bucle ");

    }
}*/
/*
public class Estructura {
    public static void main(String[] args) {
        C: while(true){
        System.out.println("Dentro del bule C");
        D: while(true){
            System.out.println("Dentro del bucle D");
            continue C;
        }
        }
    }
}*/
