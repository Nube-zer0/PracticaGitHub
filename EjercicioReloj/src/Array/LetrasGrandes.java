package Array;

import java.util.Scanner;

public class LetrasGrandes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Escribe una palabra (por ejemplo: LIDIA o AIDADA): ");
        String palabra = scanner.nextLine().toUpperCase();

        for (int fila = 0; fila < 5; fila++) {
            StringBuilder linea = new StringBuilder();

            for (int i = 0; i < palabra.length(); i++) {
                char letra = palabra.charAt(i);

                if (letra == 'A') {
                    String[] A = {
                            "    /\\   ",
                            "   /  \\  ",
                            "  / /\\ \\ ",
                            " / ____ \\",
                            "/_/    \\_\\"
                    };
                    linea.append(A[fila]).append("  ");
                }

                else if (letra == 'D') {
                    String[] D = {
                            "____   ",
                            "|   \\  ",
                            "| |\\ \\ ",
                            "| |/ / ",
                            "|___/  "
                    };
                    linea.append(D[fila]).append("  ");
                }

                else if (letra == 'I') {
                    String[] I = {
                            "_____",
                            "  |  ",
                            "  |  ",
                            "  |  ",
                            "__|__"
                    };
                    linea.append(I[fila]).append("  ");
                }

                else if (letra == 'L') {
                    String[] L = {
                            " _     ",
                            "| |    ",
                            "| |    ",
                            "| |    ",
                            "|_____|"
                    };
                    linea.append(L[fila]).append("  ");
                }

                else {
                    linea.append("      ");
                }
            }

            System.out.println(linea);
        }
    }
}



