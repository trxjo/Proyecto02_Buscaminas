package vista;

import controlador.ControladorPartida;
import modelo.EstadoPartida;
import modelo.ObservadorPartida;
import modelo.Partida;
import strategy.DificultadStrategy;
import strategy.FacilStrategy;
import strategy.IntermedioStrategy;
import strategy.DificilStrategy;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

/**
 * Ventana principal del buscaminas. Reúne el contador de minas, el botón de
 * nueva partida, el cronómetro ({@link PanelCronometro}) y el tablero
 * ({@link PanelTablero}). Incluye un menú para elegir la dificultad
 * (patrón Strategy) y, al ser observadora de la {@link Partida}, avisa
 * al usuario cuando gana o pierde.
 *
 * @author Carlos Aguilar Rosas, Luis Gustavo Cortez Leon, Ozkar Mauricio Trejo Garcia
 */
public class VentanaPrincipal extends JFrame implements ObservadorPartida 
{
    private final ControladorPartida controlador;
    private final PanelTablero panelTablero;
    private final PanelCronometro panelCronometro;
    private final JLabel etiquetaMinas;
    private final JLabel etiquetaEstado;
    private final JComboBox<DificultadStrategy> cajaDificultad;

    /**
     * Crea la ventana principal, inicializa los componentes y comienza una nueva partida.
     */
    public VentanaPrincipal() 
    {
        super("Buscaminas");
        controlador = new ControladorPartida(this);
        panelTablero = new PanelTablero(controlador);
        panelCronometro = new PanelCronometro();
        etiquetaMinas = new JLabel("Minas: 010");
        etiquetaEstado = new JLabel("Selecciona una casilla");
        cajaDificultad = new JComboBox<>(new DificultadStrategy[] {
            new FacilStrategy(), new IntermedioStrategy(), new DificilStrategy()
        });
        construirVentana();
        controlador.nuevoJuego(
            (DificultadStrategy) cajaDificultad.getSelectedItem());
    }

    /**
     * Configura la ventana principal y sus componentes.
     */
    private void construirVentana() 
    {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        JPanel superior = new JPanel(new FlowLayout(FlowLayout.CENTER, 18, 8));
        JButton reiniciar = new JButton("Nueva partida");
        superior.add(new JLabel("Dificultad:"));
        superior.add(cajaDificultad);
        superior.add(reiniciar);
        superior.add(etiquetaMinas);
        superior.add(new JLabel("Tiempo:"));
        superior.add(panelCronometro);
        add(superior, BorderLayout.NORTH);
        add(new JScrollPane(panelTablero), BorderLayout.CENTER);
        add(etiquetaEstado, BorderLayout.SOUTH);
        ((JPanel) getContentPane().getComponent(0)).setBorder(BorderFactory.createEmptyBorder());

        reiniciar.addActionListener(evento ->
            controlador.nuevoJuego(
                (DificultadStrategy) cajaDificultad.getSelectedItem()));
        cajaDificultad.addActionListener(evento -> {
            if (isVisible()) 
            {
                controlador.nuevoJuego(
                    (DificultadStrategy) cajaDificultad.getSelectedItem());
            }
        });
        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Asigna una partida nueva a todos los componentes visuales.
     * @param partida la nueva partida a establecer
     */
    public void establecerPartida(Partida partida) 
    {
        panelCronometro.reiniciar();
        panelTablero.construir(partida);
        actualizarEtiquetas(partida);
        etiquetaEstado.setText("¡Buena suerte!");
        pack();
        setLocationRelativeTo(null);
    }

    /**
     * Actualiza la apariencia de los componentes según el estado de la partida.
     * @param partida la partida actual
     */
    @Override
    public void alCambiar(Partida partida) 
    {
        Runnable actualizar = () -> {
            panelTablero.actualizar(partida);
            actualizarEtiquetas(partida);
            panelCronometro.actualizarParaEstado(partida.obtenerEstado());
            if (partida.obtenerEstado() == EstadoPartida.GANADA) {
                etiquetaEstado.setText("¡Ganaste!");
            } else if (partida.obtenerEstado() == EstadoPartida.PERDIDA) {
                etiquetaEstado.setText("¡Perdiste!");
            } else {
                etiquetaEstado.setText("Partida en curso");
            }
        };
        if (SwingUtilities.isEventDispatchThread()) actualizar.run();
        else SwingUtilities.invokeLater(actualizar);
    }

    /**
     * Actualiza las etiquetas de minas restantes según la partida.
     * @param partida la partida actual
     */
    private void actualizarEtiquetas(Partida partida) 
    {
        etiquetaMinas.setText("Minas: " +
            String.format("%03d", partida.obtenerBanderasRestantes()));
    }
}
