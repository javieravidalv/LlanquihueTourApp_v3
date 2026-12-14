package cl.duocuc.llanquihuetourapp.model;

/**
 * Interfaz de comportamiento común para todas las entidades gestionables
 * del sistema Llanquihue Tour.
 * Cualquier clase que represente una entidad del sistema debe implementar
 * este contrato para garantizar que pueda mostrar su resumen de forma uniforme.
 */
public interface Registrable {

    /**
     * Muestra un resumen con la información relevante de la entidad.
     * Cada clase que implemente esta interfaz debe personalizar el mensaje
     * según su tipo.
     */
    void mostrarResumen();
}
