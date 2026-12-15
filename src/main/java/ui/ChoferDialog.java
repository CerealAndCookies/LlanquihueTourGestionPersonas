package ui;

import model.Chofer;
import javax.swing.*;
import java.awt.*;

import static service.GestorEntidades.guardarEntidad;

/**
 * Ventana de diálogo modal que permite ingresar los datos de un nuevo chofer
 * y registrarlo en el sistema.
 */
public class ChoferDialog extends JDialog {

    private JTextField txtNombreCompleto;
    private JTextField txtSueldo;
    private JTextField txtLicencia;
    private Chofer choferCreado = null;

    /**
     * Construye el formulario de registro para un chofer, configurando sus campos de texto
     * y los botones de acción.
     */
    public ChoferDialog(JFrame parent) {
        super(parent, "Registrar Nuevo Chofer", true);
        setSize(400, 250);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        formPanel.add(new JLabel("Nombre completo:"));
        txtNombreCompleto = new JTextField();
        formPanel.add(txtNombreCompleto);

        formPanel.add(new JLabel("Sueldo:"));
        txtSueldo = new JTextField();
        formPanel.add(txtSueldo);

        formPanel.add(new JLabel("Licencia:"));
        txtLicencia = new JTextField();
        formPanel.add(txtLicencia);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.addActionListener(e -> guardarChofer());
        btnCancelar.addActionListener(e -> dispose()); // Closes dialog

        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Valida que los campos no estén vacíos, crea la instancia de {@link Chofer},
     * la guarda en el archivo de texto y cierra la ventana.
     */
    private void guardarChofer() {
        String nombreCompleto = txtNombreCompleto.getText().trim();
        double sueldo = Double.parseDouble(txtSueldo.getText().trim());
        String licencia = txtLicencia.getText().trim();

        if (nombreCompleto.isEmpty() || sueldo == 0 || licencia.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Los campos son obligatorios.",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        choferCreado = new Chofer(nombreCompleto, sueldo, licencia);
        guardarEntidad(choferCreado);
        dispose();
    }

    /**
     * Devuelve el objeto chofer que se creó en el formulario, o {@code null}
     * si el usuario canceló la operación.
     *
     * @return El chofer registrado o null.
     */
    public Chofer getChoferCreado() {
        return choferCreado;
    }
}