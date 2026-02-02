import java.util.Scanner;

public class Factura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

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
    }
}
