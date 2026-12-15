package ui;

import model.GuiaTuristico;

import javax.swing.*;
import java.awt.*;

import static service.GestorEntidades.guardarEntidad;

/**
 * Ventana de diálogo modal que permite ingresar los datos de un nuevo guía turístico
 * y guardarlo en el sistema.
 */
public class GuiaTuristicoDialog extends JDialog {

    private JTextField txtNombreCompleto;
    private JTextField txtSueldo;
    private JTextField txtTours;
    private GuiaTuristico guiaTuristicoCreado = null;

    /**
     * Construye el formulario de registro para un guía turístico, configurando los campos
     * necesarios y sus botones de acción.
     */
    public GuiaTuristicoDialog(JFrame parent) {
        super(parent, "Registrar Nuevo Guía Turístico", true);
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

        formPanel.add(new JLabel("Tours:"));
        txtTours = new JTextField();
        formPanel.add(txtTours);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.addActionListener(e -> guardarGuiaTuristico());
        btnCancelar.addActionListener(e -> dispose());

        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Construye el formulario de registro para un guía turístico, configurando los campos
     * necesarios y sus botones de acción.
     */
    private void guardarGuiaTuristico() {
        String nombreCompleto = txtNombreCompleto.getText().trim();
        double sueldo = Double.parseDouble(txtSueldo.getText().trim());
        String tours = txtTours.getText().trim();

        if (nombreCompleto.isEmpty() || sueldo == 0 || tours.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Los campos son obligatorios.",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        guiaTuristicoCreado = new GuiaTuristico(nombreCompleto, sueldo, tours);
        guardarEntidad(guiaTuristicoCreado);

        dispose();
    }

    /**
     * Devuelve el guía turístico creado en el formulario, o {@code null}
     * si el usuario cerró o canceló la ventana.
     *
     * @return El guía turístico registrado o null.
     */
    public GuiaTuristico getGuiaTuristicoCreado() {
        return guiaTuristicoCreado;
    }
}