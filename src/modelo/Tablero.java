package modelo;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Representa el tablero del juego Buscaminas.
 * Contiene una matriz de casillas y proporciona métodos para interactuar con ellas.
 * 
 * @author Carlos Aguilar Rosas, Luis Gustavo Cortez Leon, Ozkar Mauricio Trejo Garcia
 */
public class Tablero 
{
    private final Casilla[][] casillas;
    private final int filas;
    private final int columnas;
    private final int minasTotales;

    /**
     * Crea un tablero con las dimensiones y cantidad de minas indicadas.
     * @param filas cantidad de filas del tablero
     * @param columnas cantidad de columnas del tablero
     * @param minasTotales cantidad total de minas en el tablero
     * @throws IllegalArgumentException si las dimensiones o la cantidad de minas son inválidas
     */
    public Tablero(int filas, int columnas, int minasTotales) 
    {
        if (filas <= 0 || columnas <= 0 || minasTotales < 0 ||
            minasTotales >= filas * columnas) 
        {
            throw new IllegalArgumentException("Configuración de tablero inválida.");
        }
        this.filas = filas;
        this.columnas = columnas;
        this.minasTotales = minasTotales;
        this.casillas = new Casilla[filas][columnas];
        for (int fila = 0; fila < filas; fila++) 
        {
            for (int columna = 0; columna < columnas; columna++) 
            {
                casillas[fila][columna] = new Casilla();
            }
        }
    }

    /**
     * Devuelve la cantidad de filas del tablero.
     * @return la cantidad de filas
     */
    public int obtenerFilas() 
    { 
        return filas; 
    }

    /**
     * Devuelve la cantidad de columnas del tablero.
     * @return la cantidad de columnas
     */
    public int obtenerColumnas() 
    { 
        return columnas; 
    }

    /**
     * Devuelve la cantidad total de minas en el tablero.
     * @return la cantidad de minas
     */
    public int obtenerMinasTotales() 
    { 
        return minasTotales; 
    }

    /**
     * Devuelve la casilla en la posición indicada.
     * @param fila la fila de la casilla
     * @param columna la columna de la casilla
     * @return la casilla en la posición especificada
     * @throws IllegalArgumentException si la fila o columna están fuera de los límites del tablero
     */
    public Casilla obtenerCasilla(int fila, int columna) 
    {
        comprobarPosicion(fila, columna);
        return casillas[fila][columna];
    }

    /**
     * Comprueba si la posición indicada está dentro de los límites del tablero.
     * @param fila la fila a comprobar
     * @param columna la columna a comprobar
     * @return true si la posición está dentro del tablero, false en caso contrario
     */
    boolean estaDentro(int fila, int columna) 
    {
        return fila >= 0 && fila < filas && columna >= 0 && columna < columnas;
    }

    /**
     * Comprueba si la posición indicada está dentro de los límites del tablero.
     * @param fila la fila a comprobar
     * @param columna la columna a comprobar
     * @throws IllegalArgumentException si la posición está fuera del tablero
     */
    private void comprobarPosicion(int fila, int columna) 
    {
        if (!estaDentro(fila, columna)) 
        {
            throw new IllegalArgumentException("Posición fuera del tablero.");
        }
    }

    /**
     * Coloca una mina en la casilla indicada.
     * @param fila la fila de la casilla
     * @param columna la columna de la casilla
     * @throws IllegalArgumentException si la fila o columna están fuera de los límites del tablero
     */
    void colocarMina(int fila, int columna) 
    {
        comprobarPosicion(fila, columna);
        casillas[fila][columna].colocarMina();
    }

    /**
     * Calcula la cantidad de minas vecinas de cada casilla segura.
     */
    public void calcularMinasVecinas() 
    {
        for (int fila = 0; fila < filas; fila++) 
        {
            for (int columna = 0; columna < columnas; columna++) 
            {
                if (!casillas[fila][columna].tieneMina()) 
                {
                    casillas[fila][columna].establecerMinasVecinas(
                        contarMinasVecinas(fila, columna));
                }
            }
        }
    }

    /**
     * Cuenta la cantidad de minas vecinas a la casilla indicada.
     * @param fila la fila de la casilla
     * @param columna la columna de la casilla
     * @return la cantidad de minas adyacentes
     */
    private int contarMinasVecinas(int fila, int columna) 
    {
        int cantidad = 0;
        for (int df = -1; df <= 1; df++) 
        {
            for (int dc = -1; dc <= 1; dc++) 
            {
                if (df == 0 && dc == 0) continue;
                int nf = fila + df;
                int nc = columna + dc;
                if (estaDentro(nf, nc) && casillas[nf][nc].tieneMina()) 
                {
                    cantidad++;
                }
            }
        }
        return cantidad;
    }

    /**
     * Descubre una casilla y expande las regiones vacías adyacentes.
     *
     * @param fila fila de la casilla
     * @param columna columna de la casilla
     * @return posiciones que cambiaron a descubiertas
     */
    public List<Posicion> revelar(int fila, int columna) 
    {
        comprobarPosicion(fila, columna);
        List<Posicion> cambiadas = new ArrayList<>();
        Casilla inicial = casillas[fila][columna];
        if (inicial.estaDescubierta() || inicial.tieneBandera()) return cambiadas;

        if (inicial.tieneMina()) 
        {
            inicial.descubrir();
            cambiadas.add(new Posicion(fila, columna));
            return cambiadas;
        }

        Queue<Posicion> cola = new LinkedList<>();
        inicial.descubrir();
        cambiadas.add(new Posicion(fila, columna));
        if (inicial.obtenerMinasVecinas() > 0) return cambiadas;
        cola.add(new Posicion(fila, columna));

        while (!cola.isEmpty()) 
        {
            Posicion actual = cola.poll();
            for (int df = -1; df <= 1; df++) 
            {
                for (int dc = -1; dc <= 1; dc++) 
                {
                    if (df == 0 && dc == 0) continue;
                    int nf = actual.fila() + df;
                    int nc = actual.columna() + dc;
                    if (!estaDentro(nf, nc)) continue;
                    Casilla vecina = casillas[nf][nc];
                    if (vecina.estaDescubierta() || vecina.tieneBandera() ||
                        vecina.tieneMina()) continue;
                    vecina.descubrir();
                    cambiadas.add(new Posicion(nf, nc));
                    if (vecina.obtenerMinasVecinas() == 0) 
                    {
                        cola.add(new Posicion(nf, nc));
                    }
                }
            }
        }
        return cambiadas;
    }

    /**
     * Revela todas las minas en el tablero.
     */
    public void revelarTodasLasMinas() 
    {
        for (int fila = 0; fila < filas; fila++) 
        {
            for (int columna = 0; columna < columnas; columna++) 
            {
                if (casillas[fila][columna].tieneMina()) 
                {
                    casillas[fila][columna].descubrir();
                }
            }
        }
    }

    /**
     * Cuenta las casillas seguras que han sido descubiertas.
     * @return la cantidad de casillas seguras descubiertas
     */
    public int contarCasillasSegurasDescubiertas() 
    {
        int cantidad = 0;
        for (int fila = 0; fila < filas; fila++) 
        {
            for (int columna = 0; columna < columnas; columna++) 
            {
                Casilla casilla = casillas[fila][columna];
                if (casilla.estaDescubierta() && !casilla.tieneMina()) 
                {
                    cantidad++;
                }
            }
        }
        return cantidad;
    }

    /**
     * Cuenta la cantidad de banderas colocadas en el tablero.
     * @return la cantidad de banderas
     */
    public int contarBanderas() 
    {
        int cantidad = 0;
        for (int fila = 0; fila < filas; fila++) 
        {
            for (int columna = 0; columna < columnas; columna++) 
            {
                if (casillas[fila][columna].tieneBandera()) cantidad++;
            }
        }
        return cantidad;
    }
}
