package modelo;

/**
 * Observador que recibe cambios producidos durante una partida.
 * 
 * Clase que seria una iterfaz del patrón Observador.
 * Define el método que se ejecutará cuando
 * ocurra un cambio en la partida.
 *
 * @author Carlos Aguilar Rosas, Luis Gustavo Cortez Leon, Ozkar Mauricio Trejo Garcia
 */
public interface ObservadorPartida 
{
    /**
     * Actualiza el observador después de un cambio en la partida.
     * @param partida partida que produjo el cambio
     */
    void alCambiar(Partida partida);
}
