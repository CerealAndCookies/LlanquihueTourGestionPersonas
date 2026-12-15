package model;

/**
 * Sirve para registrar a gente que apoya en los tours pero que pertenece a otra empresa.
 */
public class ColaboradorExterno extends Empleado implements Registrable {

    // -------Atributos de clase-------
    private static final String CLASS_ID = "COLABORADOR_EXTERNO";
    private String empresa;

    // -------Getters y Setters-------
    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    /**
     * Crea un colaborador externo con sus datos básicos y su empresa de origen.
     *
     * @param nombreCompleto Nombre y apellido del colaborador.
     * @param cargo          Qué función cumple.
     * @param sueldo         Sueldo.
     * @param empresa        Empresa para la que trabaja.
     */
    public ColaboradorExterno(String nombreCompleto, String cargo, double sueldo, String empresa) {
        super(nombreCompleto, cargo, sueldo);
        this.empresa = empresa;
    }

    /**
     * Muestra por consola y devuelve un resumen con el nombre, cargo y empresa del colaborador.
     *
     * @return El texto resumido del colaborador.
     */
    @Override
    public String mostrarResumen() {
        String resumen = "Colaborador externo %s con cargo %s y empresa %s.".formatted(
                getNombreCompleto(), getCargo(), empresa);
        System.out.println(resumen);
        return resumen;
    }

    /**
     * Empaqueta los datos del colaborador en una línea separada por punto y coma para archivo plano.
     *
     * @return La línea formateada para guardar en txt.
     */
    @Override
    public String formatoTxt() {
        return String.join(
                ";",
                CLASS_ID,
                getNombreCompleto(),
                getCargo(),
                String.valueOf(getSueldo()),
                getEmpresa());
    }
}
