package cl.duocuc.llanquihuetourapp.model;

/**
 * Representa un guía turístico de la agencia Llanquihue Tour.
 * Hereda los atributos personales de Persona e implementa Registrable
 * para participar en la colección polimórfica del sistema.
 */
public class GuiaTuristico extends Persona implements Registrable {

    private String idioma;
    private String zonaAsignada;
    private int    aniosExperiencia;

    // Constructor vacío
    public GuiaTuristico() {
        super();
        this.idioma           = "sin idioma";
        this.zonaAsignada     = "sin zona";
        this.aniosExperiencia = 0;
    }

    // Constructor con parámetros
    public GuiaTuristico(String nombre, String apellido, String genero, String direccion,
                         String email, String tipodocumento, String id, String anionacimiento,
                         String telefono, String numdocumento,
                         String idioma, String zonaAsignada, int aniosExperiencia) {
        super(nombre, apellido, genero, direccion, email, tipodocumento, id, anionacimiento,
              telefono, numdocumento);
        this.idioma           = idioma;
        this.zonaAsignada     = zonaAsignada;
        this.aniosExperiencia = aniosExperiencia;
    }

    // Getters y Setters
    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }

    public String getZonaAsignada() { return zonaAsignada; }
    public void setZonaAsignada(String zonaAsignada) { this.zonaAsignada = zonaAsignada; }

    public int getAniosExperiencia() { return aniosExperiencia; }
    public void setAniosExperiencia(int aniosExperiencia) { this.aniosExperiencia = aniosExperiencia; }

    // Implementación del contrato Registrable
    @Override
    public void mostrarResumen() {
        System.out.println("[Guía Turístico] " + getNombre() + " " + getApellido()
                + " | Idioma: " + idioma
                + " | Zona: " + zonaAsignada
                + " | Experiencia: " + aniosExperiencia + " año(s)");
    }

    @Override
    public String toString() {
        return super.toString() + " | " + idioma + " | " + zonaAsignada + " | " + aniosExperiencia + " año(s)";
    }
}
