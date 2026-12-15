package model;

/**
 * Define el contrato básico para cualquier entidad del sistema que necesite
 * ser registrada, listada o mostrada (como guías, vehículos o colaboradores).
 */
public interface Registrable {
    /**
     * Genera un resumen legible con los datos principales de la entidad
     * para mostrarlo en pantalla.
     *
     * @return Un texto con la información resumida del registro.
     */
    String mostrarResumen();

    /**
     * Convierte los datos de la entidad en una línea de texto unido por ";".
     *
     * @return Los datos del registro listos para escribirse en un .txt.
     */
    String formatoTxt();
}
