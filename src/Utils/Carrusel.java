package Utils;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Carrusel extends JLayeredPane {

    private JLabel imagenActual;
    private JLabel imagenSiguiente;
    private Timer cambioTimer;
    private Timer animacionTimer;

    private String[] rutas = {"Utiles.png", "utiles2.png", "utiles3.png"};
    private int index = 0;
    private int desplazamiento = 0;

    private final int ANCHO = 1080;
    private final int ALTO = 650;

    private final int FPS = 36;
    private final int DELAY = 15;

    private int pasoActual;
    private int pasosNecesarios;

    private JLabel titulo;
    private JLabel subtitulo;
    private JPanel indicadores;

    public Carrusel() {
        setLayout(null);
        setPreferredSize(new Dimension(ANCHO, ALTO + 200));
        setBackground(new Color(255, 255, 255));  // Fondo gris claro
        setOpaque(true);

        // Título con efecto "sombra"
        titulo = new JLabel("Bienvenido a EduMarket", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 36));
        titulo.setForeground(Color.BLACK);
        titulo.setBounds(2, 22, ANCHO, 45);
        add(titulo, JLayeredPane.PALETTE_LAYER); // Capa superior para simular sombra

        JLabel tituloSombra = new JLabel("Bienvenido a EduMarket", SwingConstants.CENTER);
        tituloSombra.setFont(new Font("Segoe UI", Font.BOLD, 36));
        tituloSombra.setForeground(new Color(100, 100, 100, 120));
        tituloSombra.setBounds(0, 20, ANCHO, 45);
        add(tituloSombra, JLayeredPane.DEFAULT_LAYER);

        // Subtítulo
        subtitulo = new JLabel("Tu sistema de ventas listo para comenzar", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        subtitulo.setForeground(new Color(60, 60, 60));
        subtitulo.setBounds(0, 70, ANCHO, 30);
        add(subtitulo, JLayeredPane.DEFAULT_LAYER);

        imagenActual = new JLabel();
        imagenSiguiente = new JLabel();

        int carruselAncho = 880;
        int carruselAlto = ALTO - 80;
        int carruselIzquierda = (ANCHO - carruselAncho) / 2;
        int carruselTop = 130;

        imagenActual.setBounds(carruselIzquierda, carruselTop, carruselAncho, carruselAlto);
        imagenSiguiente.setBounds(ANCHO, carruselTop, carruselAncho, carruselAlto);

        add(imagenActual, JLayeredPane.DEFAULT_LAYER);
        add(imagenSiguiente, JLayeredPane.PALETTE_LAYER);

        cargarImagen(imagenActual, rutas[index]);

        // Indicadores de imagen
        indicadores = new JPanel();
        indicadores.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));
        indicadores.setOpaque(false);
        indicadores.setBounds(0, carruselTop + carruselAlto + 15, ANCHO, 20);
        add(indicadores, JLayeredPane.MODAL_LAYER);
        crearIndicadores();

        cambioTimer = new Timer(4000, e -> iniciarTransicion());
        cambioTimer.start();

        // Pausar al pasar el mouse
        this.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                cambioTimer.stop();
            }
            public void mouseExited(MouseEvent e) {
                cambioTimer.start();
            }
        });
    }

    private void iniciarTransicion() {
        int siguienteIndex = (index + 1) % rutas.length;
        cargarImagen(imagenSiguiente, rutas[siguienteIndex]);

        desplazamiento = 0;
        pasoActual = 0;
        pasosNecesarios = (int) Math.ceil((double) ANCHO / FPS);

        if (animacionTimer != null && animacionTimer.isRunning()) {
            animacionTimer.stop();
        }

        int carruselTop = 130;
        int carruselAncho = 880;
        int carruselIzquierda = (ANCHO - carruselAncho) / 2;

        animacionTimer = new Timer(DELAY, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                pasoActual++;
                desplazamiento = Math.min(pasoActual * FPS, ANCHO);

                imagenActual.setLocation(carruselIzquierda - desplazamiento, carruselTop);
                imagenSiguiente.setLocation(ANCHO - desplazamiento + carruselIzquierda, carruselTop);

                if (desplazamiento >= ANCHO) {
                    animacionTimer.stop();

                    imagenActual.setLocation(carruselIzquierda, carruselTop);

                    JLabel temp = imagenActual;
                    imagenActual = imagenSiguiente;
                    imagenSiguiente = temp;

                    index = (index + 1) % rutas.length;
                    actualizarIndicadores();

                    int siguienteIndex = (index + 1) % rutas.length;
                    cargarImagen(imagenSiguiente, rutas[siguienteIndex]);

                    imagenSiguiente.setBounds(ANCHO + carruselIzquierda, carruselTop, carruselAncho, ALTO - 80);
                    repaint();
                }
            }
        });

        animacionTimer.start();
    }

    private void cargarImagen(JLabel label, String ruta) {
        int carruselAncho = 880;
        int carruselAlto = ALTO - 80;

        ImageIcon icon = new ImageIcon(getClass().getResource("/Img/" + ruta));
        Image img = icon.getImage().getScaledInstance(carruselAncho, carruselAlto, Image.SCALE_SMOOTH);
        label.setIcon(new ImageIcon(img));
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setVerticalAlignment(JLabel.CENTER);
        label.setBounds(label.getX(), label.getY(), carruselAncho, carruselAlto);
    }

    private void crearIndicadores() {
        indicadores.removeAll();
        for (int i = 0; i < rutas.length; i++) {
            JLabel punto = new JLabel("\u25CF"); // Círculo
            punto.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            punto.setForeground(i == index ? new Color(30, 144, 255) : new Color(180, 180, 180));
            indicadores.add(punto);
        }
        indicadores.revalidate();
        indicadores.repaint();
    }

    private void actualizarIndicadores() {
        Component[] componentes = indicadores.getComponents();
        for (int i = 0; i < componentes.length; i++) {
            if (componentes[i] instanceof JLabel lbl) {
                lbl.setForeground(i == index ? new Color(30, 144, 255) : new Color(180, 180, 180));
            }
        }
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(ANCHO, ALTO + 200);
    }


}
