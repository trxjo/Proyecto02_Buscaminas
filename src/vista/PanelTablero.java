package vista;

import controlador.ControladorPartida;
import modelo.Partida;
import modelo.Tablero;

import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * Panel que dibuja el tablero del buscaminas como una cuadrícula de
 * {@link BotonCasilla}. Funciona como observador de la {@link Partida}: cada
 * vez que el modelo cambia, el panel vuelve a pintar todas sus casillas.
 * Las acciones del usuario se envían al {@link ControladorPartida} para que este las procese. El usuario puede interactuar con el:
 * clic izquierdo para destapar y clic derecho para colocar o quitar una bandera.
 *
 * @author Carlos Aguilar Rosas, Luis Gustavo Cortez Leon, Ozkar Mauricio Trejo Garcia
 */
public class PanelTablero extends JPanel 
{
    private final ControladorPartida controlador;
    private BotonCasilla[][] botones;

    /**
     * Crea un panel de tablero asociado a un controlador de partida.
     * @param controlador el controlador de la partida
     */
    public PanelTablero(ControladorPartida controlador) 
    {
        this.controlador = controlador;
    }

    /**
     * Construye todos los botones correspondientes al tablero.
     * @param partida la partida para la cual construir el tablero
     */
    public void construir(Partida partida) 
    {
        Tablero tablero = partida.obtenerTablero();
        removeAll();
        setLayout(new GridLayout(
            tablero.obtenerFilas(), tablero.obtenerColumnas(), 1, 1));
        botones = new BotonCasilla[tablero.obtenerFilas()][tablero.obtenerColumnas()];

        for (int fila = 0; fila < tablero.obtenerFilas(); fila++) 
        {
            for (int columna = 0; columna < tablero.obtenerColumnas(); columna++) 
            {
                int filaFinal = fila;
                int columnaFinal = columna;
                BotonCasilla boton = new BotonCasilla();
                boton.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent evento) 
                    {
                        if (evento.getButton() == MouseEvent.BUTTON1) 
                        {
                            controlador.revelarCasilla(filaFinal, columnaFinal);
                        } 
                        else if (evento.getButton() == MouseEvent.BUTTON3) 
                        {
                            controlador.alternarBandera(filaFinal, columnaFinal);
                        }
                    }
                });
                botones[fila][columna] = boton;
                add(boton);
            }
        }
        actualizar(partida);
        revalidate();
        repaint();
    }

    /**
     * Actualiza la apariencia de todos los botones según el estado de la partida.
     * @param partida la partida actual
     */
    public void actualizar(Partida partida) 
    {
        if (botones == null) return;
        Tablero tablero = partida.obtenerTablero();
        for (int fila = 0; fila < botones.length; fila++) 
        {
            for (int columna = 0; columna < botones[fila].length; columna++) 
            {
                botones[fila][columna].mostrar(
                    tablero.obtenerCasilla(fila, columna),
                    partida.obtenerEstado()
                );
            }
        }
        revalidate();
        repaint();
    }
}
