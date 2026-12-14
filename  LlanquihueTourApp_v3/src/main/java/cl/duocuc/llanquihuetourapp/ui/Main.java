package cl.duocuc.llanquihuetourapp.ui;

import javax.swing.SwingUtilities;

import cl.duocuc.llanquihuetourapp.data.GestorClienteEmpleado;
import cl.duocuc.llanquihuetourapp.data.GestorEntidades;
import cl.duocuc.llanquihuetourapp.model.Persona;
import cl.duocuc.llanquihuetourapp.model.Registrable;

/**
 * Clase principal del sistema Llanquihue Tour.
 * Carga los datos del Excel, los traspasa al GestorEntidades
 * y lanza la interfaz gráfica.
 */
public class Main {

    public static void main(String[] args) {

        // ── 1. Cargar clientes y empleados desde el Excel ─────────────────
        GestorClienteEmpleado gestorExcel = new GestorClienteEmpleado();
        gestorExcel.cargarDesdeExcel("personas.xlsx");

        System.out.println("=== Registros cargados desde Excel ===");
        gestorExcel.listarTodos();

        System.out.println("\n=== Personas de género Femenino ===");
        for (Persona per : gestorExcel.buscarPorGenero("Femenino")) {
            System.out.println(per);
        }

        // ── 2. Crear el GestorEntidades y traspasar los registros del Excel ──
        GestorEntidades gestorEntidades = new GestorEntidades();

        for (Registrable r : gestorExcel.getClientes())   gestorEntidades.agregar(r);
        for (Registrable r : gestorExcel.getEmpleados())  gestorEntidades.agregar(r);

        System.out.println("\n=== Resumen polimórfico (instanceof) ===");
        gestorEntidades.listarConTipo();

        // ── 3. Lanzar la GUI en el hilo de Swing ─────────────────────────
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal(gestorEntidades);
            ventana.setVisible(true);
        });
    }
}
