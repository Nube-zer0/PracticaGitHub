import java.util.Scanner;

public class Conecta4 {
    private static final int ROWS = 6;
    private static final int COLS = 7;
    private static final char EMPTY = '.';
    private static final char PLAYER1 = 'X';
    private static final char PLAYER2 = 'O';

    private char[][] board = new char[ROWS][COLS];
    private char currentPlayer = PLAYER1;

    public Conecta4() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = EMPTY;
            }
        }
    }

    private void printBoard() {
        System.out.println();
        System.out.print(" ");
        for (int c = 1; c <= COLS; c++) System.out.print(" " + c);
        System.out.println();

        for (int r = 0; r < ROWS; r++) {
            System.out.print("|");
            for (int c = 0; c < COLS; c++) {
                System.out.print(board[r][c] + "|");
            }
            System.out.println();
        }
        // Línea inferior
        System.out.print(" ");
        for (int c = 0; c < COLS; c++) System.out.print("--");
        System.out.println();
    }


    private int dropPiece(int col, char player) {
        if (col < 0 || col >= COLS) return -1;
        for (int r = ROWS - 1; r >= 0; r--) {
            if (board[r][col] == EMPTY) {
                board[r][col] = player;
                return r;
            }
        }
        return -1; // columna llena
    }

    private boolean isBoardFull() {
        for (int c = 0; c < COLS; c++) {
            if (board[0][c] == EMPTY) return false;
        }
        return true;
    }


    private boolean checkWin(int row, int col, char player) {
        if (row < 0 || col < 0) return false;
        // Direcciones: horizontal, vertical, diag1 (\), diag2 (/)
        return (countDirection(row, col, 0, 1, player) + countDirection(row, col, 0, -1, player) - 1 >= 4) ||
                (countDirection(row, col, 1, 0, player) + countDirection(row, col, -1, 0, player) - 1 >= 4) ||
                (countDirection(row, col, 1, 1, player) + countDirection(row, col, -1, -1, player) - 1 >= 4) ||
                (countDirection(row, col, 1, -1, player) + countDirection(row, col, -1, 1, player) - 1 >= 4);
    }


    private int countDirection(int r, int c, int dr, int dc, char player) {
        int count = 0;
        int rr = r, cc = c;
        while (rr >= 0 && rr < ROWS && cc >= 0 && cc < COLS && board[rr][cc] == player) {
            count++;
            rr += dr;
            cc += dc;
        }
        return count;
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == PLAYER1) ? PLAYER2 : PLAYER1;
    }

    public void play() {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== 4 en raya (Connect Four) - Juego de consola ===");
        printBoard();

        while (true) {
            System.out.println("Turno del jugador " + (currentPlayer == PLAYER1 ? "1 (X)" : "2 (O)"));
            System.out.print("Elige columna (1-" + COLS + "): ");
            int colInput;
            try {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) {
                    System.out.println("Entrada vacía. Intenta de nuevo.");
                    continue;
                }
                colInput = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida — introduce un número entre 1 y " + COLS + ".");
                continue;
            }

            int col = colInput - 1;
            int row = dropPiece(col, currentPlayer);
            if (row == -1) {
                System.out.println("Columna llena o inválida. Prueba otra columna.");
                continue;
            }

            printBoard();

            if (checkWin(row, col, currentPlayer)) {
                System.out.println("¡Victoria! Gana el jugador " + (currentPlayer == PLAYER1 ? "1 (X)" : "2 (O)"));
                break;
            }

            if (isBoardFull()) {
                System.out.println("Empate — el tablero está lleno.");
                break;
            }

            switchPlayer();
        }

        sc.close();
        System.out.println("Fin del juego.");
    }

    public static void main(String[] args) {
        Conecta4 game = new Conecta4();
        game.play();
    }
}
