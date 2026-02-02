import java.util.Scanner;
public  class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a;
        int b;
        int c;
        int d;
        int e;
        int altura;
        int base;
        int segundos;
        int minutos;
        int horas;
        int dias;
        int dato1;
        int dato2;
        int dato3;
        int entrada;
        int precio;
        int pagar;
        int cambio;
        boolean status = true;
        while(status){

            System.out.println("Elige la opción que quieras: ");
            System.out.println("1. Suma");
            System.out.println("2. Área y perímetro de rectángulo");
            System.out.println("3. Media de 3 números");
            System.out.println("4. Conversor de tiempo");
            System.out.println("5. Conversor de datos");
            System.out.println("6. Pasar cualquier tiempo a segundos");
            System.out.println("7. Cambio entre billetes y monedas");
            System.out.println("8. Imprimir facturas");
            System.out.println("9. Salir");

            entrada = sc.nextInt();

            if(entrada==1){
                System.out.println("Vamos a sumar 2 números, indique el primero: ");
                a = sc.nextInt();
                System.out.println("Ahora indique el segundo número: ");
                b = sc.nextInt();
                System.out.println(a + b);
                status = false;
            }

            if(entrada==2){
                System.out.println("Ahora hagamos el área y perimetro de un rectángulo, ingrese el valor de altura: ");
                altura = sc.nextInt();
                System.out.println("Ingrese el valor de la base: ");
                base = sc.nextInt();
                System.out.println("El área del rectángulo es: " + base * altura);
                System.out.println("El perímetro del rectángulo es: " + 2 * (base + altura));
                status = false;
            }

            if(entrada==3){
                System.out.println("Ahora haremos la media de 3 números, indique el primero: ");
                c = sc.nextInt();
                System.out.println("Ahora indique el segundo número: ");
                d = sc.nextInt();
                System.out.println("Ahora indique el tercer número: ");
                e = sc.nextInt();
                System.out.println("La media de los 3 es: " + (c + d + e) / 3);
                status = false;
            }

            if(entrada==4){
                System.out.println("Ahora haremos una conversión de tiempo, indique los minutos: ");
                minutos = sc.nextInt();
                System.out.println("Esos minutos a horas son: " + minutos / 60);
                System.out.println("Ahora indique las horas para pasarlas a minutos: ");
                horas = sc.nextInt();
                System.out.println("Sus horas pasadas a minutos son: " + horas * 60);
                status = false;
            }

            if(entrada==5){
                System.out.println("Ahora intercambiaremos 2 valores, ingresa tu primer dato: ");
                dato1 = sc.nextInt();
                System.out.println("Ahora indique el segundo dato: ");
                dato2 = sc.nextInt();
                dato3 = dato1;
                dato1 = dato2;
                dato2 = dato3;
                System.out.println("Ahora se han cambiado, el valor 1 es: " + dato1);
                System.out.println("Y el valor 2 es: " + dato2);
                status = false;
            }
            if(entrada==6){
                System.out.println("Vamos a pasar a segundos, indique los días:");
                dias = sc.nextInt();
                System.out.println("Ahora indique las horas: ");
                horas = sc.nextInt();
                System.out.println("Ahora indique los minutos: ");
                minutos = sc.nextInt();
                System.out.println("Por último indique los segundos: ");
                segundos = sc.nextInt();
                System.out.println("Todo su tiempo convertido a segundos son: " + ((dias*24*60*60)+(horas*60*60)+(minutos*60)+segundos));
                status = false;
            }
            if(entrada==7){

                System.out.println("Dime cuanto tienes que pagar: ");
                pagar = sc.nextInt();
                System.out.println("Dime el dinero que pondrás: ");
                precio = sc.nextInt();
                cambio = precio - pagar;
                System.out.println("Cambio total: " + cambio + "€");

                int billete50 = cambio / 50;
                cambio = cambio % 50;

                int billete30 = cambio / 30;
                cambio = cambio % 30;

                int billete10 = cambio / 10;
                cambio = cambio % 10;

                int billete5 = cambio / 5;
                cambio = cambio % 5;

                int moneda2 = cambio / 2;
                cambio = cambio % 2;

                int moneda1 = cambio;

                System.out.println("Billetes de 50€: " + billete50);
                System.out.println("Billetes de 30€: " + billete30);
                System.out.println("Billetes de 10€: " + billete10);
                System.out.println("Billetes de 5€: " + billete5);
                System.out.println("Monedas de 2€: " + moneda2);
                System.out.println("Monedas de 1€: " + moneda1);
                status = false;
            }
            if(entrada == 8){
                System.out.print("Introduce el nombre del primer producto: ");
                String prod1 = sc.nextLine();
                System.out.print("Introduce la cantidad de " + prod1 + ": ");
                int cant1 = sc.nextInt();
                System.out.print("Introduce el precio unitario de " + prod1 + ": ");
                int precio1 = sc.nextInt();

                sc.nextLine();

                System.out.print("Introduce el nombre del segundo producto: ");
                String prod2 = sc.nextLine();
                System.out.print("Introduce la cantidad de " + prod2 + ": ");
                int cant2 = sc.nextInt();
                System.out.print("Introduce el precio unitario de " + prod2 + ": ");
                int precio2 = sc.nextInt();

                int total1 = cant1 * precio1;
                int total2 = cant2 * precio2;
                int totalSinIVA = total1 + total2;
                int iva = totalSinIVA * 21 / 100;
                int totalConIVA = totalSinIVA + iva;

                System.out.println("Tu factura es: ");
                System.out.printf("%-12s %-10s %-12s %-12s%n", "Producto", "Cantidad", "Precio/u", "Total");
                System.out.printf("%-12s %-10d %-12d %-12d%n", prod1, cant1, precio1, total1);
                System.out.printf("%-12s %-10d %-12d %-12d%n", prod2, cant2, precio2, total2);
                System.out.println("------------------------------------");
                System.out.printf("%-20s %6d€%n", "Total sin IVA:", totalSinIVA);
                System.out.printf("%-20s %6d€%n", "IVA 21%:", iva);
                System.out.printf("%-20s %6d€%n", "Total con IVA:", totalConIVA);
                status = false;
            }
            if(entrada==9){
                System.out.println("Salio del programa");
                status = false;
            }
        }
    }
}