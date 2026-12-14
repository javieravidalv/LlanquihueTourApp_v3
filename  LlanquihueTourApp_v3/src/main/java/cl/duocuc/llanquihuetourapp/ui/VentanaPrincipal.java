package cl.duocuc.llanquihuetourapp.ui;

import cl.duocuc.llanquihuetourapp.data.GestorEntidades;
import cl.duocuc.llanquihuetourapp.model.ColaboradorExterno;
import cl.duocuc.llanquihuetourapp.model.GuiaTuristico;
import cl.duocuc.llanquihuetourapp.model.Vehiculo;

import javax.swing.*;
import java.awt.*;

/**
 * Interfaz gráfica principal del sistema Llanquihue Tour.
 * Permite ingresar GuiaTuristico, Vehiculo y ColaboradorExterno,
 * y visualizar el resumen de todas las entidades registradas.
 */
public class VentanaPrincipal extends JFrame {

    private final GestorEntidades gestor;

    // Área de texto donde se muestran los registros
    private final JTextArea areaResumen;

    public VentanaPrincipal(GestorEntidades gestor) {
        this.gestor = gestor;

        setTitle("Llanquihue Tour — Gestión de Entidades");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // ── Panel de botones (izquierda) ──────────────────────────────────
        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 8, 8));
        panelBotones.setBorder(BorderFactory.createTitledBorder("Registrar entidad"));
        panelBotones.setPreferredSize(new Dimension(200, 0));

        JButton btnGuia        = new JButton("Guía Turístico");
        JButton btnVehiculo    = new JButton("Vehículo");
        JButton btnColaborador = new JButton("Colaborador Externo");
        JButton btnMostrar     = new JButton("Mostrar todos");

        panelBotones.add(btnGuia);
        panelBotones.add(btnVehiculo);
        panelBotones.add(btnColaborador);
        panelBotones.add(btnMostrar);

        // ── Área de texto (centro) ────────────────────────────────────────
        areaResumen = new JTextArea();
        areaResumen.setEditable(false);
        areaResumen.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(areaResumen);
        scroll.setBorder(BorderFactory.createTitledBorder("Registros actuales"));

        add(panelBotones, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);

        // ── Acciones de botones ───────────────────────────────────────────
        btnGuia.addActionListener(e -> ingresarGuia());
        btnVehiculo.addActionListener(e -> ingresarVehiculo());
        btnColaborador.addActionListener(e -> ingresarColaborador());
        btnMostrar.addActionListener(e -> actualizarArea());
    }

    // Formulario para registrar un GuiaTuristico
    private void ingresarGuia() {
        JTextField fNombre    = new JTextField();
        JTextField fApellido  = new JTextField();
        JTextField fIdioma    = new JTextField();
        JTextField fZona      = new JTextField();
        JTextField fExp       = new JTextField("0");

        Object[] campos = {
            "Nombre:",           fNombre,
            "Apellido:",         fApellido,
            "Idioma:",           fIdioma,
            "Zona asignada:",    fZona,
            "Años experiencia:", fExp
        };

        int resultado = JOptionPane.showConfirmDialog(
                this, campos, "Registrar Guía Turístico", JOptionPane.OK_CANCEL_OPTION);

        if (resultado == JOptionPane.OK_OPTION) {
            try {
                int exp = Integer.parseInt(fExp.getText().trim());
                GuiaTuristico gt = new GuiaTuristico(
                        fNombre.getText().trim(), fApellido.getText().trim(),
                        "", "", "", "", "", "", "", "",
                        fIdioma.getText().trim(), fZona.getText().trim(), exp
                );
                gestor.agregar(gt);
                actualizarArea();
                JOptionPane.showMessageDialog(this, "Guía registrado correctamente.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "El campo 'Años experiencia' debe ser un número entero.",
                        "Error de formato", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Formulario para registrar un Vehiculo
    private void ingresarVehiculo() {
        JTextField fPatente   = new JTextField();
        JTextField fMarca     = new JTextField();
        JTextField fModelo    = new JTextField();
        JTextField fTipo      = new JTextField();
        JTextField fCapacidad = new JTextField("0");

        Object[] campos = {
            "Patente:",   fPatente,
            "Marca:",     fMarca,
            "Modelo:",    fModelo,
            "Tipo:",      fTipo,
            "Capacidad:", fCapacidad
        };

        int resultado = JOptionPane.showConfirmDialog(
                this, campos, "Registrar Vehículo", JOptionPane.OK_CANCEL_OPTION);

        if (resultado == JOptionPane.OK_OPTION) {
            try {
                int cap = Integer.parseInt(fCapacidad.getText().trim());
                Vehiculo v = new Vehiculo(
                        fPatente.getText().trim(), fMarca.getText().trim(),
                        fModelo.getText().trim(), cap, fTipo.getText().trim()
                );
                gestor.agregar(v);
                actualizarArea();
                JOptionPane.showMessageDialog(this, "Vehículo registrado correctamente.");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "El campo 'Capacidad' debe ser un número entero.",
                        "Error de formato", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // Formulario para registrar un ColaboradorExterno
    private void ingresarColaborador() {
        JTextField fNombre    = new JTextField();
        JTextField fApellido  = new JTextField();
        JTextField fEmpresa   = new JTextField();
        JTextField fServicio  = new JTextField();
        JTextField fVigencia  = new JTextField("2025-12-31");

        Object[] campos = {
            "Nombre:",   fNombre,
            "Apellido:", fApellido,
            "Empresa:",  fEmpresa,
            "Servicio:", fServicio,
            "Vigencia:", fVigencia
        };

        int resultado = JOptionPane.showConfirmDialog(
                this, campos, "Registrar Colaborador Externo", JOptionPane.OK_CANCEL_OPTION);

        if (resultado == JOptionPane.OK_OPTION) {
            ColaboradorExterno ce = new ColaboradorExterno(
                    fNombre.getText().trim(), fApellido.getText().trim(),
                    "", "", "", "", "", "", "", "",
                    fEmpresa.getText().trim(), fServicio.getText().trim(),
                    fVigencia.getText().trim()
            );
            gestor.agregar(ce);
            actualizarArea();
            JOptionPane.showMessageDialog(this, "Colaborador registrado correctamente.");
        }
    }

    // Refresca el área de texto con el resumen actual del gestor
    private void actualizarArea() {
        areaResumen.setText(gestor.obtenerResumenCompleto());
    }
}
