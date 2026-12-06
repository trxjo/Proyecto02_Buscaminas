package vista;

import modelo.Casilla;
import modelo.EstadoPartida;

import javax.swing.JButton;
import java.awt.Dimension;

/**
 * Botón gráfico que representa una casilla del tablero del buscaminas.
 * Esta clase solo se encarga de dibujar la casilla (cubierta, con bandera,
 * con número, vacía o con mina); no contiene lógica del juego. La interacción
 * con el usuario es gestionada por {@link PanelTablero}.
 *
 * @author Carlos Aguilar Rosas, Luis Gustambo Cortez Leon, Ozkar Mauricio Trejo Garcia
 */
public class BotonCasilla extends JButton 
{
    /**
     * Crea un botón de casilla con tamaño y apariencia predeterminados.
     */
    public BotonCasilla() 
    {
        setPreferredSize(new Dimension(34, 34));
        setFocusable(false);
        setMargin(new java.awt.Insets(0, 0, 0, 0));
    }

    /**
     * Actualiza la apariencia del botón según el estado de la casilla y la partida.
     * @param casilla la casilla asociada al botón
     * @param estado el estado actual de la partida
     */
    public void mostrar(Casilla casilla, EstadoPartida estado) 
    {
        setText("");
        setEnabled(!casilla.estaDescubierta() &&
            estado != EstadoPartida.GANADA && estado != EstadoPartida.PERDIDA);
        if (casilla.tieneBandera() && !casilla.estaDescubierta()) 
        {
            setText("⚑");
            return;
        }
        if (!casilla.estaDescubierta()) return;
        setEnabled(false);
        if (casilla.tieneMina()) 
        {
            setText("✹");
        }
        else if (casilla.obtenerMinasVecinas() > 0)
        {
            setText(Integer.toString(casilla.obtenerMinasVecinas()));
        }
    }
}
