package service;

import model.*;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Se encarga de administrar todas las entidades registrables del sistema.
 * Maneja la lista en memoria y también se ocupa de leer y guardar los datos en un archivo de texto.
 */
public class GestorEntidades {

    // -------Atributo de clase-------
    private List<Registrable> listaEntidades = cargarEntidades();

    /**
     * Almacena una entidad nueva (chofer, guía, vehículo o colaborador) a la lista en memoria.
     *
     * @param entidad El objeto registrable que se quiere agregar.
     */
    public void agregar(Registrable entidad) {
        listaEntidades.add(entidad);
    }

    /**
     * Lee el archivo de texto línea por línea, identifica qué tipo de entidad es
     * según su identificador y arma la lista completa de objetos.
     *
     * @return Un ArrayList con todas las entidades cargadas desde el archivo.
     */
    public static ArrayList<Registrable> cargarEntidades() {
        ArrayList<Registrable> datos = new ArrayList<>();

        try (BufferedReader lector = new BufferedReader(new FileReader("src/main/resources/entidades.txt"))) {
            String linea;

            while ((linea = lector.readLine()) != null) {
                String[] fila = linea.split(";");
                String CLASS_ID = fila[0];
                 switch (CLASS_ID) {
                     case "CHOFER":
                         datos.add(new Chofer(
                                 fila[1],
                                 Double.parseDouble(fila[3]),
                                 fila[4]
                         ));
                         break;
                     case "GUIA_TURISTICO":
                         datos.add(new GuiaTuristico(
                                 fila[1],
                                 Double.parseDouble(fila[3]),
                                 fila[4]
                         ));
                         break;
                     case "COLABORADOR_EXTERNO":
                         datos.add(new ColaboradorExterno(
                                 fila[1],
                                 fila[2],
                                 Double.parseDouble(fila[3]),
                                 fila[4]
                         ));
                         break;
                     case "VEHICULO":
                         datos.add(new Vehiculo(
                                 fila[1],
                                 fila[2],
                                 Integer.parseInt(fila[3]),
                                 Integer.parseInt(fila[4])
                                 ));
                         break;

                     default:
                         System.err.println("CLASS_ID desconocido: " + CLASS_ID);
                 }
            }
        } catch (IOException e) {

            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return datos;
    }

    /**
     * Toma una entidad y la agrega al final del archivo de texto sin borrar lo que ya estaba guardado.
     *
     * @param entidad La entidad que se quiere persistir en el txt.
     */
    public static void guardarEntidad(Registrable entidad) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/resources/entidades.txt", true))) {
            writer.write(entidad.formatoTxt());
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Error appending to file: " + e.getMessage());
        }
    }

    /**
     * Constructor por defecto para inicializar el gestor.
     */
    public GestorEntidades() {
    }
}
