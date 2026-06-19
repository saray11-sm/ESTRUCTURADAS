import java.util.Scanner;
public class TER {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        char[][] tablero = new char[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tablero[i][j] = ' ';
            }
        }
        char jugadorActual = 'X';
        boolean juegoTerminado = false;
        while (!juegoTerminado) {
            System.out.println("  0   1   2");
            for (int i = 0; i < 3; i++) {
                System.out.print(i + " ");
                for (int j = 0; j < 3; j++) {
                    System.out.print(tablero[i][j]);
                    if (j < 2) System.out.print(" | ");
                }
                System.out.println();
                if (i < 2) System.out.println(" ---+---+---");
            }
            int fila, columna;
            do {
                System.out.println("Turno del jugador " + jugadorActual);
                System.out.print("Ingrese fila (0, 1 o 2): ");
                fila = entrada.nextInt();
                System.out.print("Ingrese columna (0, 1 o 2): ");
                columna = entrada.nextInt();
                if (fila < 0 || fila > 2 || columna < 0 || columna > 2 || tablero[fila][columna] != ' ') {
                    System.out.println("Movimiento inválido, intente de nuevo.");
                }
            } while (fila < 0 || fila > 2 || columna < 0 || columna > 2 || tablero[fila][columna] != ' ');
            tablero[fila][columna] = jugadorActual;
            if (verificarGanador(tablero, jugadorActual)) {
                System.out.println("¡El jugador " + jugadorActual + " ha ganado!");
                juegoTerminado = true;
            } else if (esEmpate(tablero)) {
                System.out.println("¡El juego ha terminado en empate!");
                juegoTerminado = true;
            } else {
                jugadorActual = (jugadorActual == 'X') ? 'O' : 'X';
            }
        }
        System.out.println("  0   1   2");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 3; j++) {
                System.out.print(tablero[i][j]);
                if (j < 2) System.out.print(" | ");
            }
            System.out.println();
            if (i < 2) System.out.println(" ---+---+---");
        }
        entrada.close();
    }
    public static boolean verificarGanador(char[][] tablero, char jugador) {
        for (int i = 0; i < 3; i++) {
            if (tablero[i][0] == jugador && tablero[i][1] == jugador && tablero[i][2] == jugador) return true;
            if (tablero[0][i] == jugador && tablero[1][i] == jugador && tablero[2][i] == jugador) return true;
        }
        if (tablero[0][0] == jugador && tablero[1][1] == jugador && tablero[2][2] == jugador) return true;
        if (tablero[0][2] == jugador && tablero[1][1] == jugador && tablero[2][0] == jugador) return true;
        return false;
    }
    public static boolean esEmpate(char[][] tablero) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[i][j] == ' ') return false;
            }
        }
        return true;
}
``