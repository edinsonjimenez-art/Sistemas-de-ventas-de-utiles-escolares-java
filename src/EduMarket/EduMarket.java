
package EduMarket;

import loginedumarket.Login;

public class  EduMarket{

   public static void main(String[] args) {
        // Ejecuta en el hilo de eventos de Swing
        javax.swing.SwingUtilities.invokeLater(() -> {
            new Login().setVisible(true);
        });
    }
}
 