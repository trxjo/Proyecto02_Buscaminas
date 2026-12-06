import vista.VentanaPrincipal;

import javax.swing.SwingUtilities;

/**
 * Punto de entrada de la aplicación Buscaminas.
 */
public class Main 
{
    /**
     * Inicia la interfaz gráfica en el hilo de eventos de Swing.
     * @param argumentos argumentos recibidos desde la línea de comandos
     */
    public static void main(String[] argumentos) 
    {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}