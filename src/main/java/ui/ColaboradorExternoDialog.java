package ui;

import model.Chofer;
import model.ColaboradorExterno;

import javax.swing.*;
import java.awt.*;

import static service.GestorEntidades.guardarEntidad;

/**
 * Ventana de diálogo que permite ingresar los datos de un nuevo colaborador externo
 * y registrarlo en el sistema.
 */
public class ColaboradorExternoDialog extends JDialog {

    private JTextField txtNombreCompleto;
    private JTextField txtSueldo;
    private JTextField txtCargo;
    private JTextField txtEmpresa;
    private ColaboradorExterno colaboradorExternoCreado = null;

    /**
     * Construye el formulario de registro para un colaborador externo, preparando sus campos
     * de texto y los botones de guardar o cancelar.
     */
    public ColaboradorExternoDialog(JFrame parent) {
        super(parent, "Registrar Nuevo Colaborador Externo", true);
        setSize(400, 250);
        setLocationRelativeTo(parent);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        formPanel.add(new JLabel("Nombre completo:"));
        txtNombreCompleto = new JTextField();
        formPanel.add(txtNombreCompleto);

        formPanel.add(new JLabel("Sueldo:"));
        txtSueldo = new JTextField();
        formPanel.add(txtSueldo);

        formPanel.add(new JLabel("Cargo:"));
        txtCargo = new JTextField();
        formPanel.add(txtCargo);

        formPanel.add(new JLabel("Empresa:"));
        txtEmpresa = new JTextField();
        formPanel.add(txtEmpresa);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnGuardar = new JButton("Guardar");
        JButton btnCancelar = new JButton("Cancelar");

        btnGuardar.addActionListener(e -> guardarColaboradorExterno());
        btnCancelar.addActionListener(e -> dispose()); // Closes dialog

        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnCancelar);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Verifica que todos los campos estén completos, crea la instancia de {@link ColaboradorExterno},
     * la guarda en el archivo de texto y cierra la ventana.
     */
    private void guardarColaboradorExterno() {
        String nombreCompleto = txtNombreCompleto.getText().trim();
        double sueldo = Double.parseDouble(txtSueldo.getText().trim());
        String cargo = txtCargo.getText().trim();
        String empresa = txtEmpresa.getText().trim();

        if (nombreCompleto.isEmpty() || sueldo == 0 || cargo.isEmpty() || empresa.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Los campos son obligatorios.",
                    "Error de validación",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        colaboradorExternoCreado = new ColaboradorExterno(nombreCompleto, cargo, sueldo, empresa);
        guardarEntidad(colaboradorExternoCreado);

        dispose();
    }

    /**
     * Devuelve el colaborador externo creado en el formulario, o {@code null}
     * si se canceló el registro.
     *
     * @return El colaborador externo registrado o null.
     */
    public ColaboradorExterno getColaboradorExternoCreado() {
        return colaboradorExternoCreado;
    }
}