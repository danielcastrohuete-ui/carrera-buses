import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Carrera de dos buses dibujados con caracteres ASCII.
 * El bus A va arriba y el B abajo; ambos avanzan de izquierda a derecha.
 * Cada fotograma sube el cursor y redibuja la escena en el mismo sitio.
 *
 * Ejecutar en una terminal real (PowerShell, Windows Terminal, Terminal de
 * macOS o de Linux). La consola integrada de muchos IDE no admite estos códigos.
 *
 * Compilar y ejecutar:
 *   javac CarreraBuses.java
 *   java CarreraBuses
 */
public class CarreraBuses {

    // Dibujo de un bus en 3 líneas (guiones, puntos, barras y ruedas)
    private static final String[] BUS = {
        "  _________ ",
        " |[] [] [] |",
        " '-O-----O-'"
    };

    private static final int DISTANCIA = 60;   // longitud de la pista
    private static final int RETARDO_MS = 90;  // velocidad de la animación
    private static final int ALTO_FRAME = 11;  // líneas que ocupa cada fotograma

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
        StringBuilder sb = new StringBuilder();

        // Subir el cursor al inicio del fotograma anterior
        if (!primerFrame) {
            sb.append("\033[").append(ALTO_FRAME).append("A\r");
        }
        primerFrame = false;

        List<String> lineas = new ArrayList<>();
        lineas.add("=== CARRERA DE BUSES (A arriba, B abajo) ===");
        lineas.add("");
        for (String linea : BUS) {
            lineas.add(" ".repeat(posA) + linea);
        }
        lineas.add("");
        for (String linea : BUS) {
            lineas.add(" ".repeat(posB) + linea);
        }
        lineas.add("");
        lineas.add(" ".repeat(DISTANCIA) + "| META");

        for (String linea : lineas) {
            sb.append("\033[2K").append(linea).append('\n');  // borra la línea y la reescribe
        }

        System.out.print(sb);
        System.out.flush();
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
