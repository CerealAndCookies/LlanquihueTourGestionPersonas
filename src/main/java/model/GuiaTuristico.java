package model;

/**
 * Representa a un guía turístico de la agencia, guardando qué tours tiene a cargo.
 */
public class GuiaTuristico extends Empleado implements Registrable {

    // -------Atributos de clase-------
    private final static String CLASS_ID = "GUIA_TURISTICO";
    private String tours;

    // -------Getters y Setters-------
    public String getTours() {
        return tours;
    }

    public void setTours(String tours) {
        this.tours = tours;
    }

    /**
     * Crea un guía turístico nuevo dejándole el cargo listo como "Guía Turístico".
     *
     * @param nombreCompleto Nombre y apellido del guía.
     * @param sueldo         Su remuneración.
     * @param tours          Tours en los que trabaja.
     */
    public GuiaTuristico(String nombreCompleto, double sueldo, String tours) {
        super(nombreCompleto, "Guía Turístico", sueldo);
        this.tours = tours;
        super.setCargo("Guía Turístico");
    }

    /**
     * Imprime en consola y devuelve un resumen con el nombre del guía y sus tours.
     *
     * @return El texto con el resumen del guía.
     */
    @Override
    public String mostrarResumen() {
        String resumen = "Guía turístico de Llanquihue Tours de nombre %s y tour %s.".formatted(
                getNombreCompleto(), tours);
        System.out.println(resumen);
        return resumen;
    }

    /**
     * Prepara los datos del guía separados por punto y coma para guardarlos en un txt.
     *
     * @return La línea de texto lista para el archivo.
     */
    @Override
    public String formatoTxt() {
        return String.join(
                ";",
                CLASS_ID,
                getNombreCompleto(),
                getCargo(),
                String.valueOf(getSueldo()),
                tours);
    }
}
