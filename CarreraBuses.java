import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/**
 * Carrera de cuatro buses dibujados con puntos y rayas en una ventana.
 * Cada bus avanza en su carril de izquierda a derecha, con velocidades y
 * posiciones iniciales aleatorias. Funciona en IntelliJ (botón Run).
 */
public class CarreraBuses extends JPanel {

    private static final int ANCHO = 900;
    private static final int ALTO = 500;
    private static final int NUM_BUSES = 4;
    private static final int LARGO_BUS = 140;
    private static final int ALTO_CUERPO = 50;
    private static final int META_X = ANCHO - 120;
    private static final int[] CARRIL_Y = {80, 180, 280, 380};
    private static final Color[] COLORES = {
        new Color(200, 40, 40),
        new Color(40, 90, 200),
        new Color(40, 150, 70),
        new Color(230, 140, 30)
    };
    private static final String[] NOMBRES = {"A", "B", "C", "D"};
    private static final int RETARDO_MS = 30;
    private static final int TICKS_POR_CAMBIO = 15;   // cada ~0,45 s cambian las velocidades

    private final Random random = new Random();
    private final Timer timer;
    private final double[] x = new double[NUM_BUSES];
    private final double[] velocidad = new double[NUM_BUSES];
    private int ticks = 0;
    private boolean terminado = false;
    private String mensaje = "";

    public CarreraBuses() {
        setPreferredSize(new Dimension(ANCHO, ALTO));
        setBackground(new Color(245, 245, 240));
        for (int i = 0; i < NUM_BUSES; i++) {
            x[i] = 20 + random.nextInt(40);
        }
        timer = new Timer(RETARDO_MS, e -> avanzar());
        timer.start();
    }

    private void avanzar() {
        if (terminado) {
            return;
        }

        // Cada cierto tiempo, cada bus elige una velocidad nueva al azar
        if (ticks % TICKS_POR_CAMBIO == 0) {
            for (int i = 0; i < NUM_BUSES; i++) {
                velocidad[i] = velocidadAleatoria();
            }
        }
        ticks++;

        List<String> ganadores = new ArrayList<>();
        for (int i = 0; i < NUM_BUSES; i++) {
            x[i] += velocidad[i];
            if (x[i] + LARGO_BUS >= META_X) {
                ganadores.add(NOMBRES[i]);
            }
        }

        if (!ganadores.isEmpty()) {
            terminado = true;
            timer.stop();
            if (ganadores.size() == 1) {
                mensaje = "Gana el Bus " + ganadores.get(0) + "!";
            } else {
                mensaje = "Empate entre los buses " + String.join(", ", ganadores) + "!";
            }
        }
        repaint();
    }

    // Entre 0,3 (casi parado) y 5 píxeles por fotograma
    private double velocidadAleatoria() {
        return 0.3 + random.nextDouble() * 4.7;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.DARK_GRAY);
        g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
        g2.drawString("Carrera de buses", 20, 40);

        // Línea de meta con puntos
        g2.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND, 1f, new float[]{1f, 10f}, 0f));
        g2.drawLine(META_X, 60, META_X, 470);

        // Carriles con rayas
        g2.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10f, new float[]{12f, 8f}, 0f));
        g2.setColor(Color.LIGHT_GRAY);
        for (int i = 0; i < NUM_BUSES; i++) {
            int yCarril = CARRIL_Y[i] + ALTO_CUERPO + 30;
            g2.drawLine(20, yCarril, META_X, yCarril);
        }

        for (int i = 0; i < NUM_BUSES; i++) {
            dibujarBus(g2, (int) x[i], CARRIL_Y[i], COLORES[i], NOMBRES[i]);
        }

        if (terminado) {
            g2.setColor(Color.BLACK);
            g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 22));
            g2.drawString(mensaje, 20, 490);
        }
        g2.dispose();
    }

    // Bus hecho con rayas (contorno), puntos (ventanas) y círculos (ruedas)
    private void dibujarBus(Graphics2D g2, int x, int y, Color color, String nombre) {
        g2.setColor(color);
        g2.setStroke(new BasicStroke(3, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND, 10f, new float[]{10f, 6f}, 0f));
        g2.drawRoundRect(x, y, LARGO_BUS, ALTO_CUERPO, 14, 14);

        // Ventanas como puntos
        g2.setStroke(new BasicStroke(1));
        for (int i = 0; i < 4; i++) {
            g2.fillOval(x + 16 + i * 28, y + 12, 12, 12);
        }

        // Letra del bus
        g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        g2.drawString(nombre, x + LARGO_BUS / 2 - 5, y + ALTO_CUERPO - 10);

        // Ruedas
        g2.setColor(Color.DARK_GRAY);
        g2.fillOval(x + 20, y + ALTO_CUERPO - 8, 24, 24);
        g2.fillOval(x + LARGO_BUS - 44, y + ALTO_CUERPO - 8, 24, 24);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Carrera de buses");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.add(new CarreraBuses());
            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
