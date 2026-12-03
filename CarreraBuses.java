import java.util.Arrays;
import java.util.Random;

/**
 * Carrera de dos buses en una sola línea horizontal.
 * Cada fotograma vuelve al inicio de la línea con '\r' y la sobrescribe,
 * así la animación no baja ni llena la consola.
 *
 * Compilar y ejecutar:
 *   javac CarreraBuses.java
 *   java CarreraBuses
 */
public class CarreraBuses {

    // Dibujo de cada bus en una línea (guiones, puntos y letras)
    private static final String BUS_A = "[=A=]oo";
    private static final String BUS_B = "[=B=]oo";

    private static final int DISTANCIA = 60;          // longitud de la pista
    private static final int LONGITUD_LINEA = DISTANCIA + 10;
    private static final int RETARDO_MS = 80;         // velocidad de la animación

    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        int posA = 0;
        int posB = 0;

        System.out.println("=== CARRERA DE BUSES ===");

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
        char[] pista = new char[LONGITUD_LINEA];
        Arrays.fill(pista, '.');
        pista[DISTANCIA] = '|';                       // línea de meta

        escribir(pista, posB, BUS_B);
        escribir(pista, posA, BUS_A);                 // el A queda encima si se cruzan

        System.out.print("\r" + new String(pista));
        System.out.flush();
    }

    private static void escribir(char[] pista, int posicion, String bus) {
        for (int i = 0; i < bus.length() && posicion + i < pista.length; i++) {
            pista[posicion + i] = bus.charAt(i);
        }
    }

    private static void mostrarGanador(int posA, int posB) {
        if (posA >= DISTANCIA && posB >= DISTANCIA) {
            System.out.println("¡Empate! Los dos buses llegan a la vez.");
        } else if (posA >= DISTANCIA) {
            System.out.println("¡Gana el Bus A!");
        } else {
            System.out.println("¡Gana el Bus B!");
        }
    }
}
