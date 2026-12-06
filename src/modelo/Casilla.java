package modelo;

/**
 * Representa una casilla del tablero del buscaminas.
 * Cada casilla puede contener una mina, estar descubierta o tener una bandera,
 * y conserva el número de minas situadas en sus casillas vecinas.
 * 
 * @author Carlos Aguilar Rosas, Luis Gustavo Cortez Leon, Ozkar Mauricio Trejo Garcia
 */
public class Casilla 
{
    private boolean mina;
    private boolean descubierta;
    private boolean tieneBandera;
    private int minasVecinas;

    /**
     * Indica si la casilla contiene una mina.
     * @return true si la casilla tiene una mina, false en caso contrario
     */
    public boolean tieneMina()
    {
        return mina; 
    }

    /**
     * Indica si la casilla ya fue descubierta.
     * @return true si la casilla está descubierta, false en caso contrario
     */
    public boolean estaDescubierta() 
    { 
        return descubierta; 
    }

    /**
     * Indica si la casilla tiene una bandera colocada.
     * @return true si la casilla tiene una bandera, false en caso contrario
     */
    public boolean tieneBandera() 
    { 
        return tieneBandera; 
    }

    /**
     * Devuelve la cantidad de minas adyacentes.
     * @return la cantidad de minas adyacentes
     */
    public int obtenerMinasVecinas() 
    { 
        return minasVecinas; 
    }

    /**
     * Coloca una mina en la casilla.
     * @return true si la mina fue colocada, false en caso contrario
     */
    void colocarMina() 
    { 
        mina = true; 
    }

    /**
     * Establece la cantidad de minas vecinas.
     * @param cantidad la cantidad de minas adyacentes
     */
    void establecerMinasVecinas(int cantidad)
    {
        minasVecinas = cantidad; 
    }

    /**
     * Marca la casilla como descubierta.
     * @return true si la casilla fue descubierta, false en caso contrario
     */
    void descubrir() 
    { 
        descubierta = true; 
    }

    /**
     * Cambia el estado de la bandera de la casilla.
     * @return true si la bandera fue alternada, false en caso contrario
     */
    void alternarBandera() 
    { 
        tieneBandera = !tieneBandera; 
    }
}
    
