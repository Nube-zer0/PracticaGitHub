public class PiramideBordes {

    public static void main(String[] args) {
        imprimirPiramideBordes();
    }

    public static void imprimirPiramideBordes() {
        int altura = 5; // número de filas

        for (int i = 1; i <= altura; i++) {
            // Imprimir espacios a la izquierda
            for (int j = i; j <= altura; j++) {
                System.out.print(" ");
            }

            // Imprimir los asteriscos del borde
            for (int k = 1; k <= (2 * i - 1); k++) {
                if (k == 1 || k == (2 * i - 1) || i == altura) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
}
