package cl.duocuc.llanquihuetourapp.model;

/**
 * Representa un vehículo de la flota de la agencia Llanquihue Tour.
 * Implementa Registrable para ser gestionado en la colección polimórfica.
 * No extiende Persona porque un vehículo no es una persona; usa RecursoAgencia
 * como clase base implícita al implementar directamente la interfaz.
 */
public class Vehiculo implements Registrable {

    private String patente;
    private String marca;
    private String modelo;
    private int    capacidad;
    private String tipo; // Ej: "minibus", "van", "automovil"

    // Constructor vacío
    public Vehiculo() {
        this.patente   = "sin patente";
        this.marca     = "sin marca";
        this.modelo    = "sin modelo";
        this.capacidad = 0;
        this.tipo      = "sin tipo";
    }

    // Constructor con parámetros
    public Vehiculo(String patente, String marca, String modelo, int capacidad, String tipo) {
        this.patente   = patente;
        this.marca     = marca;
        this.modelo    = modelo;
        this.capacidad = capacidad;
        this.tipo      = tipo;
    }

    // Getters y Setters
    public String getPatente() { return patente; }
    public void setPatente(String patente) { this.patente = patente; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    // Implementación del contrato Registrable
    @Override
    public void mostrarResumen() {
        System.out.println("[Vehículo] " + marca + " " + modelo
                + " | Patente: " + patente
                + " | Tipo: " + tipo
                + " | Capacidad: " + capacidad + " pasajero(s)");
    }

    @Override
    public String toString() {
        return patente + " | " + marca + " | " + modelo + " | " + tipo + " | " + capacidad + " pasajero(s)";
    }
}
