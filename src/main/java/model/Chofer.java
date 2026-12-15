package model;

/**
 * Representa a un chofer de la agencia. Extiende de Empleado y añade el dato
 * de su licencia de conducir para saber qué vehículos puede manejar.
 */
public class Chofer extends Empleado implements Registrable {

    // -------Atributos de clase-------
    private static final String CLASS_ID = "CHOFER";
    private String licencia;

    // -------Getters y Setters-------
    public String getLicencia() {
        return licencia;
    }
    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    /**
     * Crea un chofer nuevo fijando automáticamente su cargo como "Chofer".
     *
     * @param nombreCompleto Nombre y apellido del chofer.
     * @param sueldo         Sueldo.
     * @param licencia       Tipo de licencia de conducir.
     */
    public Chofer(String nombreCompleto, double sueldo, String licencia) {
        super(nombreCompleto,"Chofer", sueldo);
        this.licencia = licencia;
    }

    /**
     * Arma una frase rápida con el nombre del chofer y la muestra en la consola.
     *
     * @return El texto con el resumen del chofer.
     */
    @Override
    public String mostrarResumen() {
        String resumen = "Chofer de Llanquihue Tours de nombre %s.".formatted(
                getNombreCompleto());
        System.out.println(resumen);
        return resumen;
    }

    /**
     * Junta todos los datos del chofer separados por punto y coma para guardarlos en un txt.
     *
     * @return La línea de texto lista para exportar.
     */
    public String formatoTxt() {
        return String.join(
                ";",
                CLASS_ID,
                getNombreCompleto(),
                getCargo(),
                String.valueOf(getSueldo()),
                licencia);
    }
}
