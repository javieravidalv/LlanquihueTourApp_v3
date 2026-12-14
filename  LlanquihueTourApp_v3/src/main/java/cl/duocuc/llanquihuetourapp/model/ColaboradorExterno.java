package cl.duocuc.llanquihuetourapp.model;

/**
 * Representa un colaborador externo (proveedor, freelance, etc.)
 * que presta servicios a la agencia Llanquihue Tour.
 * Hereda los atributos personales de Persona e implementa Registrable
 * para participar en la colección polimórfica del sistema.
 */
public class ColaboradorExterno extends Persona implements Registrable {

    private String empresa;
    private String servicio;
    private String vigenciaContrato; // Ej: "2025-12-31"

    // Constructor vacío
    public ColaboradorExterno() {
        super();
        this.empresa          = "sin empresa";
        this.servicio         = "sin servicio";
        this.vigenciaContrato = "sin vigencia";
    }

    // Constructor con parámetros
    public ColaboradorExterno(String nombre, String apellido, String genero, String direccion,
                               String email, String tipodocumento, String id, String anionacimiento,
                               String telefono, String numdocumento,
                               String empresa, String servicio, String vigenciaContrato) {
        super(nombre, apellido, genero, direccion, email, tipodocumento, id, anionacimiento,
              telefono, numdocumento);
        this.empresa          = empresa;
        this.servicio         = servicio;
        this.vigenciaContrato = vigenciaContrato;
    }

    // Getters y Setters
    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }

    public String getServicio() { return servicio; }
    public void setServicio(String servicio) { this.servicio = servicio; }

    public String getVigenciaContrato() { return vigenciaContrato; }
    public void setVigenciaContrato(String vigenciaContrato) { this.vigenciaContrato = vigenciaContrato; }

    // Implementación del contrato Registrable
    @Override
    public void mostrarResumen() {
        System.out.println("[Colaborador Externo] " + getNombre() + " " + getApellido()
                + " | Empresa: " + empresa
                + " | Servicio: " + servicio
                + " | Vigencia: " + vigenciaContrato);
    }

    @Override
    public String toString() {
        return super.toString() + " | " + empresa + " | " + servicio + " | " + vigenciaContrato;
    }
}
