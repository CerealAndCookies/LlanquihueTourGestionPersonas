package ui;

import model.Vehiculo;

import javax.swing.*;
import java.awt.*;

import static service.GestorEntidades.guardarEntidad;

/**
 * Ventana de diálogo modal que permite registrar un nuevo vehículo en la flota
 * de la agencia.
 */
public class VehiculoDialog extends JDialog {

    private JTextField txtModeloMarca;
    private JTextField txtPatente;
    private JTextField txtLitros;
    private JTextField txtCapacidad;
    private Vehiculo vehiculoCreado = null;

    /**
     * Construye el formulario de registro para un vehículo, organizando los campos
     * técnicos y los botones de acción.
     */
    public VehiculoDialog(JFrame parent) {
        super(parent, "Registrar Nuevo Vehiculo", true);
        setSize(400, 250);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        formPanel.add(new JLabel("Marco y modelo:"));
        txtModeloMarca = new JTextField();
        formPanel.add(txtModeloMarca);

        formPanel.add(new JLabel("Patente:"));
        txtPatente = new JTextField();
        formPanel.add(txtPatente);

        formPanel.add(new JLabel("Litros:"));
        txtLitros = new JTextField();
        formPanel.add(txtLitros);

        formPanel.add(new JLabel("Capacidad:"));
        txtCapacidad = new JTextField();
        formPanel.add(txtCapacidad);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.addActionListener(e -> guardarVehiculo());
        btnCancelar.addActionListener(e -> dispose());

        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Valida que los campos obligatorios tengan datos, instancia el {@link Vehiculo},
     * lo guarda en el archivo de texto y cierra la ventana.
     */
    private void guardarVehiculo() {
        String modeloMarca = txtModeloMarca.getText().trim();
        String patente = txtPatente.getText().trim();
        int litros = Integer.parseInt(txtLitros.getText().trim());
        int capacidad = Integer.parseInt(txtCapacidad.getText().trim());

        if (modeloMarca.isEmpty() || patente.isEmpty() || litros == 0 || capacidad == 0) {
            JOptionPane.showMessageDialog(this,
                    "Los campos son obligatorios.",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        vehiculoCreado = new Vehiculo(modeloMarca, patente, litros, capacidad);
        guardarEntidad(vehiculoCreado);

        dispose();
    }

    /**
     * Devuelve el vehículo creado en el formulario, o {@code null}
     * si se canceló la operación.
     *
     * @return El vehículo registrado o null.
     */
    public Vehiculo getGuiaTuristicoCreado() {
        return vehiculoCreado;
    }
}