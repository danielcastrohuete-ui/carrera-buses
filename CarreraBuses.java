import java.util.Arrays;
import java.util.Random;

/**
 * Carrera de dos buses dibujados con caracteres ASCII.
 * Los dos buses comparten la misma franja horizontal de la pista y avanzan
 * de izquierda a derecha. Si se cruzan, el bus A se dibuja encima del B.
 * Cada fotograma sube el cursor y redibuja la franja en el mismo sitio.
 *
 * Ejecutar en una terminal real (PowerShell, Windows Terminal, Terminal de
 * macOS o de Linux). La consola integrada de muchos IDE no admite estos codigos.
 *
 * Compilar y ejecutar:
 *   javac CarreraBuses.java
 *   java CarreraBuses
 * o directamente, sin compilar (Java 11+):
 *   java CarreraBuses.java
 */
public class CarreraBuses {

    // Cada dibujo ocupa 14 columnas y 3 lineas
    private static final String[] BUS_A = {
        "  __________  ",
        " |[A] [] []  |",
        " '-O------O-' "
    };

    private static final String[] BUS_B = {
        "  __________  ",
        " |[B] [] []  |",
        " '-O------O-' "
    };

    private static final int DISTANCIA = 60;                  // longitud de la pista
    private static final int ANCHO_BUS = BUS_A[0].length();
    private static final int ANCHO_TOTAL = DISTANCIA + ANCHO_BUS + 2;
    private static final int RETARDO_MS = 90;                 // velocidad de la animacion
    private static final int ALTO_FRAME = 6;                  // lineas que ocupa cada fotograma

    private static boolean primerFrame = true;

    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        int posA = 0;
        int posB = 0;

        while (posA < DISTANCIA && posB < DISTANCIA) {
            posA += 1 + random.nextInt(3);
            posB += 1 + random.nextInt(3);
            dibujarFrame(Math.min(posA, DISTANCIA), Math.min(posB, DISTANCIA));
            Thread.sleep(RETARDO_MS);
        }

        System.out.println();
        mostrarGanador(posA, posB);
    }

    private static void dibujarFrame(int posA, int posB) {
        // Franja vacia con la linea de meta
        char[][] franja = new char[BUS_A.length][ANCHO_TOTAL];
        for (char[] fila : franja) {
            Arrays.fill(fila, ' ');
            fila[DISTANCIA] = '|';
        }

        pintar(franja, BUS_B, posB);   // el B va debajo
        pintar(franja, BUS_A, posA);   // el A va encima

        StringBuilder sb = new StringBuilder();
        if (!primerFrame) {
            // Subir el cursor al inicio del fotograma anterior
            sb.append("\033[").append(ALTO_FRAME).append("A\r");
        }
        primerFrame = false;

        sb.append("\033[2K=== CARRERA DE BUSES ===\n");
        sb.append("\033[2K\n");
        for (char[] fila : franja) {
            sb.append("\033[2K").append(new String(fila)).append('\n');
        }
        sb.append("\033[2K\n");

        System.out.print(sb);
        System.out.flush();
    }

    // Copia el dibujo completo en la franja (el bus tapa lo que tiene detras)
    private static void pintar(char[][] franja, String[] bus, int posicion) {
        for (int r = 0; r < bus.length; r++) {
            for (int c = 0; c < ANCHO_BUS; c++) {
                if (posicion + c < ANCHO_TOTAL) {
                    franja[r][posicion + c] = bus[r].charAt(c);
                }
            }
        }
    }

    private static void mostrarGanador(int posA, int posB) {
        if (posA >= DISTANCIA && posB >= DISTANCIA) {
            System.out.println("Empate! Los dos buses llegan a la vez.");
        } else if (posA >= DISTANCIA) {
            System.out.println("Gana el Bus A!");
        } else {
            System.out.println("Gana el Bus B!");
        }
    }
}
