package vista;

import modelo.EstadoPartida;

import javax.swing.JLabel;
import javax.swing.Timer;

/**
 * Panel que muestra el tiempo transcurrido de la partida, en segundos.
 * El cronómetro se activa cuando la partida pasa a {@link EstadoPartida#EN_CURSO}
 * y se detiene cuando la partida termina. El valor mostrado se toma de
 * {@link Partida#getTiempoJuego()}, por lo que el modelo es quien lleva
 * realmente la cuenta del tiempo.
 *
 * @author Carlos Aguilar Rosas, Luis Gustavo Cortez Leon, Ozkar Mauricio Trejo Garcia
 */
public class PanelCronometro extends JLabel 
{
    private final Timer temporizador;
    private long inicioMillis;
    private boolean iniciado;

    /**
     * Crea el panel con el cronómetro inicializado en cero.
     */
    public PanelCronometro() 
    {
        super("000");
        temporizador = new Timer(250, evento -> actualizarPantalla());
    }

    /**
     * Actualiza el cronómetro según el estado de la partida.
     * @param estado el estado actual de la partida
     */
    public void actualizarParaEstado(EstadoPartida estado) 
    {
        if (estado == EstadoPartida.JUGANDO && !iniciado) 
        {
            iniciado = true;
            inicioMillis = System.currentTimeMillis();
            temporizador.start();
        }
        if (estado == EstadoPartida.GANADA || estado == EstadoPartida.PERDIDA) 
        {
            temporizador.stop();
            actualizarPantalla();
        }
    }

    /**
     * Reinicia el cronómetro a cero y detiene la cuenta.
     */
    public void reiniciar() 
    {
        temporizador.stop();
        iniciado = false;
        inicioMillis = 0;
        setText("000");
    }

    /**
     * Actualiza la pantalla del cronómetro mostrando los segundos transcurridos.
     */
    private void actualizarPantalla() 
    {
        if (!iniciado) return;
        long segundos = (System.currentTimeMillis() - inicioMillis) / 1000;
        setText(String.format("%03d", Math.min(segundos, 999)));
    }
}
