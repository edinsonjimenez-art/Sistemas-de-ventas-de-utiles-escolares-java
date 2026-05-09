
package Utils;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import javax.swing.JLabel;
import javax.swing.Timer;


public class Hora {
    
    public static void iniciarReloj(JLabel etiquetaHora) {
        // Formato de hora: 24 horas (HH), 12 horas (hh)
        SimpleDateFormat formato = new SimpleDateFormat("HH:mm:ss");

        // Timer cada 1000 ms (1 segundo)
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Date horaActual = new Date();
                etiquetaHora.setText(formato.format(horaActual));
            }
        });

        timer.start();
    }
    


   public static void iniciarFecha(JLabel etiquetaFecha) {
    // Formato con día de la semana, día, mes y año
    SimpleDateFormat formato = new SimpleDateFormat("EEEE d 'de' MMMM 'de' yyyy", new Locale("es", "ES"));

    // Método para actualizar la etiqueta
    ActionListener actualizar = new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            Date fechaActual = new Date();
            String textoFecha = formato.format(fechaActual);
            
            // Capitalizar la primera letra (por si el día viene en minúscula)
            textoFecha = textoFecha.substring(0, 1).toUpperCase() + textoFecha.substring(1);

            etiquetaFecha.setText(textoFecha);
        }
    };

    // Mostrar fecha al iniciar
    actualizar.actionPerformed(null);

    // Actualizar cada minuto
    Timer timer = new Timer(60 * 1000, actualizar);
    timer.start();
}

    
}
