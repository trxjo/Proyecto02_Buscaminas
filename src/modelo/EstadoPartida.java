package modelo;

/**
 * Estados posibles de una partida.
 * @author Carlos Aguilar Rosas, Luis Gustavo Cortez Leon, Ozkar Mauricio Trejo Garcia
 */
public enum EstadoPartida 
{
    /** La partida aún no ha comenzado. */
    LISTA,
    /** La partida está en curso. */
    JUGANDO,
    /** Todas las casillas seguras fueron descubiertas. */
    GANADA,
    /** El jugador descubrió una mina. */
    PERDIDA
}
