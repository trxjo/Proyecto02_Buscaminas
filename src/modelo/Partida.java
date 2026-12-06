package modelo;

import strategy.DificultadStrategy;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una partida de Buscaminas.
 * Contiene el tablero, el estado de la partida, los observadores y la lógica para revelar casillas y alternar banderas.
 * 
 * @author Carlos Aguilar Rosas, Luis Gustavo Cortez Leon, Ozkar Mauricio Trejo Garcia
 */
public class Partida 
{
    private final Tablero tablero;
    private final List<ObservadorPartida> observadores;
    private final GeneradorMinas generadorMinas;
    private EstadoPartida estado;
    private long tiempoInicial;
    private long tiempoFinal;
    private boolean minasGeneradas;

    /**
     * Crea una partida con la configuración de dificultad indicada.
     * @param dificultad la estrategia de dificultad que define el tamaño del tablero y la cantidad de minas
     * @throws IllegalArgumentException si la dificultad es null
     */
    public Partida(DificultadStrategy dificultad) 
    {
        if (dificultad == null) 
        {
            throw new IllegalArgumentException("La dificultad no puede ser null.");
        }
        tablero = new Tablero(
            dificultad.obtenerFilas(),
            dificultad.obtenerColumnas(),
            dificultad.obtenerCantidadMinas()
        );
        generadorMinas = new GeneradorMinas();
        observadores = new ArrayList<>();
        estado = EstadoPartida.LISTA;
    }

    /**
     * Agrega un observador si todavía no está registrado.
     * @param observador el observador a agregar
     * @throws IllegalArgumentException si el observador es null
     */
    public void agregarObservador(ObservadorPartida observador) 
    {
        if (observador == null) 
        {
            throw new IllegalArgumentException("El observador no puede ser null.");
        }
        if (!observadores.contains(observador)) 
        {
            observadores.add(observador);
        }
    }

    /**
     * Remueve un observador si está registrado.
     * @param observador el observador a remover
     * @throws IllegalArgumentException si el observador es null
     */
    public void removerObservador(ObservadorPartida observador) 
    {
        if (observador == null) 
        {
            throw new IllegalArgumentException("El observador no puede ser null.");
        }
        observadores.remove(observador);
    }

    /**
     * Notifica a todos los observadores registrados sobre un cambio en la partida.
     */
    private void notificarObservadores() 
    {
        for (ObservadorPartida observador : new ArrayList<>(observadores)) 
        {
            observador.alCambiar(this);
        }
    }

    /**
     * Revela la casilla indicada por su fila y columna.
     * @param fila la fila de la casilla
     * @param columna la columna de la casilla
     */
    public void revelarCasilla(int fila, int columna) 
    {
        if (estaTerminada()) return;
        Casilla casilla = tablero.obtenerCasilla(fila, columna);
        if (casilla.estaDescubierta() || casilla.tieneBandera()) return;

        if (!minasGeneradas) 
        {
            generadorMinas.generar(tablero);
            minasGeneradas = true;
            iniciar();
        }

        if (casilla.tieneMina()) 
        {
            casilla.descubrir();
            tablero.revelarTodasLasMinas();
            finalizar(EstadoPartida.PERDIDA);
            return;
        }

        tablero.revelar(fila, columna);
        comprobarGanador();
        notificarObservadores();
    }

    /**
     * Alterna la bandera de la casilla indicada.
     * @param fila la fila de la casilla
     * @param columna la columna de la casilla
     * @throws IllegalArgumentException si la fila o columna están fuera de los límites del tablero
     */
    public void alternarBandera(int fila, int columna) 
    {
        if (estaTerminada()) return;
        Casilla casilla = tablero.obtenerCasilla(fila, columna);
        if (casilla.estaDescubierta()) return;
        casilla.alternarBandera();
        notificarObservadores();
    }

    /**
     * Comprueba si todas las casillas sin minas han sido descubiertas.
     * Si es así, finaliza la partida con estado GANADA.
     */
    private void comprobarGanador() 
    {
        for (int fila = 0; fila < tablero.obtenerFilas(); fila++) 
        {
            for (int columna = 0; columna < tablero.obtenerColumnas(); columna++) 
            {
                Casilla casilla = tablero.obtenerCasilla(fila, columna);
                if (!casilla.tieneMina() && !casilla.estaDescubierta()) return;
            }
        }
        finalizar(EstadoPartida.GANADA);
    }

    /**
     * Inicia la partida si está en estado LISTA.
     * Registra el tiempo de inicio y notifica a los observadores.
     */
    private void iniciar() 
    {
        if (estado == EstadoPartida.LISTA) 
        {
            estado = EstadoPartida.JUGANDO;
            tiempoInicial = System.currentTimeMillis();
            notificarObservadores();
        }
    }

    /**
     * Finaliza la partida con el resultado indicado.
     * Registra el tiempo de finalización y notifica a los observadores.
     * @param resultado el estado final de la partida (GANADA o PERDIDA)
     */
    private void finalizar(EstadoPartida resultado) 
    {
        estado = resultado;
        tiempoFinal = System.currentTimeMillis();
        notificarObservadores();
    }

    /**
     * Devuelve la cantidad de segundos transcurridos desde el inicio de la partida.
     * @return los segundos transcurridos, o 0 si la partida está en estado LISTA
     */
    public long obtenerSegundosTranscurridos() 
    {
        if (estado == EstadoPartida.LISTA) return 0;
        long finMillis = estado == EstadoPartida.JUGANDO
            ? System.currentTimeMillis()
            : tiempoFinal;
        return (finMillis - tiempoInicial) / 1000;
    }

    /**
     * Devuelve el tablero de la partida.
     * @return el tablero actual
     */
    public Tablero obtenerTablero()
    { 
        return tablero; 
    }

    /**
     * Devuelve el estado actual de la partida.
     * @return el estado de la partida (LISTA, JUGANDO, GANADA o PERDIDA)
     */
    public EstadoPartida obtenerEstado() 
    { 
        return estado; 
    }

    /**
     * Indica si la partida ha terminado (ya sea ganada o perdida).
     * @return true si la partida ha terminado, false en caso contrario
     */
    public boolean estaTerminada() 
    {
        return estado == EstadoPartida.GANADA || estado == EstadoPartida.PERDIDA;
    }

    /**
     * Devuelve la cantidad de banderas restantes que se pueden colocar.
     * @return la cantidad de banderas restantes
     */
    public int obtenerBanderasRestantes() 
    {
        return tablero.obtenerMinasTotales() - tablero.contarBanderas();
    }
}
