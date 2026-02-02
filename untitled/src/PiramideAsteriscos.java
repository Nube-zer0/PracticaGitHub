public class PiramideAsteriscos {

    public static void main(String[] args) {
        imprimirPiramide();
    }

    public static void imprimirPiramide() {
        int altura = 5; // número de filas

        for (int i = 1; i <= altura; i++) {
            // Imprimir espacios a la izquierda
            for (int j = i; j < altura; j++) {
                System.out.print(" ");
            }

            // Imprimir asteriscos
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }

            // Nueva línea después de cada fila
            System.out.println();
        }
    }
}
