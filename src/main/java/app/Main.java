package app;
import ui.GUI;

import javax.swing.SwingUtilities;

/**
 * Punto de entrada de la aplicación Llanquihue Tour. Se encarga de iniciar
 * la interfaz gráfica principal.
 */
public class Main {

    /**
     * Arranca el programa lanzando la ventana principal
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GUI ventana = new GUI();
            ventana.setVisible(true);
        });
    }
}