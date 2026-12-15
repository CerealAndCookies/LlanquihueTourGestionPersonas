package ui;

import model.*;

import javax.swing.*;
import java.awt.*;

import static service.GestorEntidades.cargarEntidades;

/**
 * Ventana principal del sistema. Muestra los botones para agregar distintas entidades
 * y un área de texto donde se van listando los registros cargados y los nuevos.
 */
public class GUI extends JFrame {

    private JTextArea displayArea;

    /**
     * Arma toda la ventana principal: configura la barra superior con botones,
     * carga los registros guardados en el área de texto y conecta los eventos de clic.
     */
    public GUI() {
        setTitle("Llanquihue Tour - Gestión de Personas");
        setSize(700, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JButton btnNuevoGuiaTuristico = new JButton("+ Nuevo Guía Turístico");
        JButton btnNuevoChofer = new JButton("+ Nuevo Chofer");
        JButton btnNuevoColaboradorExterno = new JButton("+ Nuevo Colaborador Externo");
        JButton btnNuevoVehiculo = new JButton("+ Nuevo Vehículo");


        toolbar.add(btnNuevoGuiaTuristico);
        toolbar.add(btnNuevoChofer);
        toolbar.add(btnNuevoColaboradorExterno);
        toolbar.add(btnNuevoVehiculo);

        add(toolbar, BorderLayout.NORTH);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);
        for (Registrable entidad : cargarEntidades()) {
            displayArea.append(entidad.mostrarResumen() + "\n");
        }

        btnNuevoGuiaTuristico.addActionListener(e -> abrirDialogoGuiaTuristico());
        btnNuevoChofer.addActionListener(e -> abrirDialogoChofer());
        btnNuevoColaboradorExterno.addActionListener(e -> abrirColaboradorExterno());
        btnNuevoVehiculo.addActionListener(e -> abrirDialogoVehiculo());


    }

    /**
     * Abre el formulario para agregar un guía turístico y suma su resumen a la pantalla
     * si el usuario completó el registro.
     */
    private void abrirDialogoGuiaTuristico() {
        GuiaTuristicoDialog dialog = new GuiaTuristicoDialog(this);
        dialog.setVisible(true);

        GuiaTuristico nuevo = dialog.getGuiaTuristicoCreado();
        if (nuevo != null) {
            displayArea.append("Guía turístico registrado: " + nuevo.mostrarResumen() + "\n");
        }
    }

    /**
     * Abre el formulario para agregar un chofer y suma su resumen a la pantalla
     * si el usuario completó el registro.
     */
    private void abrirDialogoChofer() {
        ChoferDialog dialog = new ChoferDialog(this);
        dialog.setVisible(true);

        Chofer nuevo = dialog.getChoferCreado();
        if (nuevo != null) {
            displayArea.append("Chofer registrado: " + nuevo.mostrarResumen() + "\n");
        }
    }

    /**
     * Abre el formulario para agregar un colaborador externo y suma su resumen a la pantalla
     * si el usuario completó el registro.
     */
    private void abrirColaboradorExterno() {
        ColaboradorExternoDialog dialog = new ColaboradorExternoDialog(this);
        dialog.setVisible(true);

        ColaboradorExterno nuevo = dialog.getColaboradorExternoCreado();
        if (nuevo != null) {
            displayArea.append("Colaborador Externo registrado: " + nuevo.mostrarResumen() + "\n");
        }
    }

    /**
     * Abre el formulario para agregar un vehículo y suma su resumen a la pantalla
     * si el usuario completó el registro.
     */
    private void abrirDialogoVehiculo() {
        VehiculoDialog dialog = new VehiculoDialog(this);
        dialog.setVisible(true);

        Vehiculo nuevo = dialog.getGuiaTuristicoCreado();
        if (nuevo != null) {

            displayArea.append("Vehiculo registrado: " + nuevo.mostrarResumen() + "\n");
        }
    }
}