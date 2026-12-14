package cl.duocuc.llanquihuetourapp.data;

import cl.duocuc.llanquihuetourapp.model.Cliente;
import cl.duocuc.llanquihuetourapp.model.ColaboradorExterno;
import cl.duocuc.llanquihuetourapp.model.Empleado;
import cl.duocuc.llanquihuetourapp.model.GuiaTuristico;
import cl.duocuc.llanquihuetourapp.model.Registrable;
import cl.duocuc.llanquihuetourapp.model.Vehiculo;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona una colección polimórfica de entidades del sistema.
 * Almacena cualquier objeto que implemente Registrable y permite
 * recorrerlos diferenciando su tipo con instanceof.
 */
public class GestorEntidades {

    // Colección genérica: acepta cualquier clase que implemente Registrable
    private final List<Registrable> entidades;

    // Constructor
    public GestorEntidades() {
        this.entidades = new ArrayList<>();
    }

    // Agregar cualquier entidad Registrable a la colección
    public void agregar(Registrable entidad) {
        entidades.add(entidad);
    }

    // Obtener la lista completa
    public List<Registrable> getEntidades() {
        return entidades;
    }

    /**
     * Recorre la colección y llama a mostrarResumen() de cada objeto.
     * Usa instanceof para aplicar lógica diferenciada según el tipo.
     */
    public void listarConTipo() {
        if (entidades.isEmpty()) {
            System.out.println("No hay entidades registradas.");
            return;
        }

        for (Registrable r : entidades) {

            // Lógica diferenciada por tipo usando instanceof
            if (r instanceof GuiaTuristico gt) {
                System.out.println(">> Tipo detectado: GuiaTuristico — Zona: " + gt.getZonaAsignada());

            } else if (r instanceof ColaboradorExterno ce) {
                System.out.println(">> Tipo detectado: ColaboradorExterno — Empresa: " + ce.getEmpresa());

            } else if (r instanceof Vehiculo v) {
                System.out.println(">> Tipo detectado: Vehículo — Patente: " + v.getPatente());

            } else if (r instanceof Cliente c) {
                System.out.println(">> Tipo detectado: Cliente — Email: " + c.getEmail());

            } else if (r instanceof Empleado e) {
                System.out.println(">> Tipo detectado: Empleado — Cargo: " + e.getCargo());
            }

            // Muestra el resumen definido por cada clase (polimorfismo)
            r.mostrarResumen();
            System.out.println("---");
        }
    }

    /**
     * Devuelve un String con los resúmenes de todas las entidades,
     * útil para mostrar en la GUI.
     */
    public String obtenerResumenCompleto() {
        if (entidades.isEmpty()) return "No hay entidades registradas.";

        StringBuilder sb = new StringBuilder();
        for (Registrable r : entidades) {

            if (r instanceof GuiaTuristico gt) {
                sb.append("[Guía Turístico] ").append(gt.getNombre()).append(" ").append(gt.getApellido())
                  .append(" | Idioma: ").append(gt.getIdioma())
                  .append(" | Zona: ").append(gt.getZonaAsignada())
                  .append(" | Exp: ").append(gt.getAniosExperiencia()).append(" año(s)");

            } else if (r instanceof ColaboradorExterno ce) {
                sb.append("[Colaborador Externo] ").append(ce.getNombre()).append(" ").append(ce.getApellido())
                  .append(" | Empresa: ").append(ce.getEmpresa())
                  .append(" | Servicio: ").append(ce.getServicio())
                  .append(" | Vigencia: ").append(ce.getVigenciaContrato());

            } else if (r instanceof Vehiculo v) {
                sb.append("[Vehículo] ").append(v.getMarca()).append(" ").append(v.getModelo())
                  .append(" | Patente: ").append(v.getPatente())
                  .append(" | Tipo: ").append(v.getTipo())
                  .append(" | Cap: ").append(v.getCapacidad());

            } else if (r instanceof Cliente c) {
                sb.append("[Cliente] ").append(c.getNombre()).append(" ").append(c.getApellido())
                  .append(" | Actividad: ").append(c.getActividad())
                  .append(" | Reserva activa: ").append(c.getReservaActiva());

            } else if (r instanceof Empleado e) {
                sb.append("[Empleado] ").append(e.getNombre()).append(" ").append(e.getApellido())
                  .append(" | Cargo: ").append(e.getCargo())
                  .append(" | Dpto: ").append(e.getDepartamento());
            }

            sb.append("\n");
        }
        return sb.toString();
    }
}
