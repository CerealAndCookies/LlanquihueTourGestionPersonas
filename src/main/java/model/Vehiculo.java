package model;

/**
 * Modela los vehículos de la flota de Llanquihue Tour con sus datos técnicos básicos.
 */
public class Vehiculo implements Registrable {

    // -------Atributos de clase-------
    private static final String CLASS_ID = "VEHICULO";
    private String modeloMarca;
    private String patente;
    private int litros;
    private int capacidad;

    // -------Getters y Setters-------

    public String getModeloMarca() {
        return modeloMarca;
    }

    public void setModeloMarca(String modeloMarca) {
        this.modeloMarca = modeloMarca;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public int getLitros() {
        return litros;
    }

    public void setLitros(int litros) {
        this.litros = litros;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    /**
     * Crea un vehículo nuevo con todos sus datos listos.
     *
     * @param modeloMarca Marca y modelo del vehículo.
     * @param patente     Patente única.
     * @param litros      Litros de combustible.
     * @param capacidad   Cantidad máxima de pasajeros.
     */
    public Vehiculo(String modeloMarca, String patente, int litros, int capacidad) {
        this.modeloMarca = modeloMarca;
        this.patente = patente;
        this.litros = litros;
        this.capacidad = capacidad;
    }

    /**
     * Tira por consola y devuelve una descripción completa del vehículo.
     *
     * @return El resumen del vehículo.
     */
    @Override
    public String mostrarResumen() {
        String resumen = "Vehículo de marca y modelo %s, patente %s, %d litros de combustible y capacidad para %d pasajeros.".formatted(
                modeloMarca, patente, litros, capacidad);
        System.out.println(resumen);
        return resumen;
    }

    /**
     * Junta los datos del vehículo con punto y coma para guardarlos en un archivo de texto.
     *
     * @return La línea formateada para exportar.
     */
    @Override
    public String formatoTxt() {
        return String.join(
                ";",
                CLASS_ID,
                modeloMarca,
                patente,
                String.valueOf(litros),
                String.valueOf(capacidad));
    }
}
