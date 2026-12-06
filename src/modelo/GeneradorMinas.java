package modelo;

import java.util.Random;

/**
 * Genera aleatoriamente las minas y calcula las minas adyacentes.
 * @author Carlos Aguilar Rosas, Luis Gustavo Cortez Leon, Ozkar Mauricio Trejo Garcia
 */
public class GeneradorMinas 
{
    private final Random random;

    /**
     * Crea un generador que utiliza una fuente aleatoria nueva.
     */
    public GeneradorMinas() 
    {
        this(new Random());
    }

    /**
     * Crea un generador con la fuente aleatoria indicada.
     * @param random fuente aleatoria que se utilizará
     */
    public GeneradorMinas(Random random) 
    {
        this.random = random;
    }

    /**
     * Coloca las minas sin proteger ninguna posición del tablero.
     *
     * @param tablero tablero donde se colocarán las minas
     */
    public void generar(Tablero tablero)
    {
        generar(tablero, null);
    }

    /**
     * Coloca las minas y calcula los valores de las casillas vecinas.
     *
     * @param tablero tablero donde se colocarán las minas
     * @param posicionInicial posición que no debe contener una mina
     */
    public void generar(Tablero tablero, Posicion posicionInicial) 
    {
        int colocada = 0;

        while (colocada < tablero.obtenerMinasTotales()) 
        {
            int fila = random.nextInt(tablero.obtenerFilas());
            int columna = random.nextInt(tablero.obtenerColumnas());

            if (posicionInicial != null &&
                fila == posicionInicial.fila() &&
                columna == posicionInicial.columna()) 
            {
                continue;
            }

            if (!tablero.obtenerCasilla(fila, columna).tieneMina()) 
            {
                tablero.colocarMina(fila, columna);
                colocada++;
            }
        }

        tablero.calcularMinasVecinas();
    }
}
