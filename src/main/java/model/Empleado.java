package model;

/**
 * Representa la base para cualquier trabajador de la agencia Llanquihue Tour e implementa {@link Registrable}.
 */
public abstract class Empleado implements Registrable{

    // -------Atributos de clase-------
    private String nombreCompleto;
    private String cargo;
    private double sueldo;

    // -------Getters y Setters-------
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSueldo() {
        return sueldo;
    }

    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    /**
     * Construye un nuevo empleado inicializando sus datos.
     *
     * @param nombreCompleto Nombre y apellido del trabajador.
     * @param cargo          Rol o puesto.
     * @param sueldo         Sueldo.
     */
    public Empleado(String nombreCompleto, String cargo, double sueldo) {
        this.nombreCompleto = nombreCompleto;
        this.cargo = cargo;
        this.sueldo = sueldo;
    }
}
