package controlador;

import modelo.Partida;
import vista.VentanaPrincipal;
import strategy.DificultadStrategy;

/**
 * Conecta las acciones de la interfaz con el modelo de la partida.
 * @author Carlos Aguilar Rosas, Luis Gustavo Cortez Leon, Ozkar Mauricio Trejo Garcia
 */
public class ControladorPartida 
{
    private final VentanaPrincipal vista;
    private Partida partida;

    /**
     * Crea un controlador de partida asociado a una ventana principal.
     * @param vista la ventana principal que recibirá las actualizaciones de la partida
     */
    public ControladorPartida(VentanaPrincipal vista) 
    {
        this.vista = vista;
    }

    /**
     * Inicia un nuevo juego con la dificultad especificada.
     * @param dificultad la estrategia de dificultad a utilizar para la nueva partida
     */
    public void nuevoJuego(DificultadStrategy dificultad) 
    {
        if (partida != null) partida.removerObservador(vista);

        partida = new Partida(dificultad);
        partida.agregarObservador(vista);
        vista.establecerPartida(partida);
    }

    /**
     * Solicita revelar una casilla en la partida actual.
     * @param fila la fila de la casilla a revelar
     * @param columna la columna de la casilla a revelar
     */
    public void revelarCasilla(int fila, int columna) 
    {
        if (partida != null) partida.revelarCasilla(fila, columna);
    }

    /**
     * Solicita alternar la bandera de una casilla en la partida actual.
     * @param fila la fila de la casilla a alternar
     * @param columna la columna de la casilla a alternar
     */
    public void alternarBandera(int fila, int columna) 
    {
        if (partida != null) partida.alternarBandera(fila, columna);
    }

    /**
     * Devuelve la partida administrada actualmente.
     * @return la partida administrada actualmente
     */
    public Partida obtenerPartida() 
    {
        return partida;
    }
}
