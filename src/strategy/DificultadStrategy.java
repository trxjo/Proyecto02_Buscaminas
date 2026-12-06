package strategy;

/**
 * Interfaz que define la estrategia de dificultad para el juego de buscaminas.
 * @author Carlos Aguilar Rosas, Luis Gustavo Cortez Leon, Ozkar Mauricio Trejo Garcia
 */
public interface DificultadStrategy 
{
    /** 
     * Devuelve la cantidad de filas del tablero.
     */
    int obtenerFilas();

    /** 
     * Devuelve la cantidad de columnas del tablero. 
     */
    int obtenerColumnas();

    /** 
     * Devuelve la cantidad de minas del tablero.
     */
    int obtenerCantidadMinas();

    /** 
     * Devuelve el nombre visible de la dificultad. 
     */
    String obtenerNombre();
}
