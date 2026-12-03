import java.util.Random;

/**
 * Animación en consola de una carrera entre dos buses dibujados con
 * caracteres ASCII (puntos, rayas, barras...).
 *
 * Compilar y ejecutar:
 *   javac CarreraBuses.java
 *   java CarreraBuses
 */
public class CarreraBuses {

    // Dibujo de un bus (todas las líneas deben tener el mismo ancho)
    private static final String[] BUS = {
        "  _____________  ",
        " |_|_|_|_|_|_|_| ",
        " |  []  []  []  |",
        " '-(O)------(O)-'"
    };

    private static final int ANCHO_BUS = BUS[0].length();
    private static final int DISTANCIA = 60;   // longitud de la pista
    private static final int RETARDO_MS = 90;  // velocidad de la animación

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

        mostrarGanador(posA, posB);
    }

    private static void dibujarFrame(int posA, int posB) {
        StringBuilder sb = new StringBuilder();
        sb.append("\033[H\033[2J");               // limpia la consola
        sb.append("=== CARRERA DE BUSES ===\n\n");

        sb.append("Bus A\n");
        dibujarBus(sb, posA);
        sb.append("\n");
        sb.append("Bus B\n");
        dibujarBus(sb, posB);

        sb.append("\n");
        sb.append(".".repeat(DISTANCIA + ANCHO_BUS + 2)).append(" META\n");

        System.out.print(sb);
        System.out.flush();
    }

    private static void dibujarBus(StringBuilder sb, int posicion) {
        for (String linea : BUS) {
            sb.append(" ".repeat(posicion)).append(linea).append('\n');
        }
    }

    private static void mostrarGanador(int posA, int posB) {
        System.out.println();
        if (posA >= DISTANCIA && posB >= DISTANCIA) {
            System.out.println("¡Empate! Los dos buses llegan a la vez.");
        } else if (posA >= DISTANCIA) {
            System.out.println("¡Gana el Bus A!");
        } else {
            System.out.println("¡Gana el Bus B!");
        }
    }
}
