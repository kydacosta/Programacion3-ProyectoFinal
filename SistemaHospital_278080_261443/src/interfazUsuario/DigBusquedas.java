/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfazUsuario;

import entidades.Consulta;
import entidades.EquipoMedico;
import entidades.Medico;
import entidades.Paciente;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.IOException;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import persistencia.IPersistenciaFachada;

/**
 *
 * @author anhedonico
 */
public class DigBusquedas extends JDialog {

    private final IPersistenciaFachada fachada;

    public DigBusquedas(JFrame parent, IPersistenciaFachada fachada, int pestanaInicial) {
        super(parent, "Consultas y Búsqueda de Patrones", true);
        this.fachada = fachada;

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Pacientes (Patrón Nombre)", crearPanelPacientes());
        pestanas.addTab("Consultas (Patrón Fecha)", crearPanelConsultas());
        pestanas.addTab("Médicos", crearPanelMedicos());
        pestanas.addTab("Inventario Equipos", crearPanelInventario());

        if (pestanaInicial >= 0 && pestanaInicial < pestanas.getTabCount()) {
            pestanas.setSelectedIndex(pestanaInicial);
        }

        add(pestanas, BorderLayout.CENTER);
        setSize(680, 420);
        setLocationRelativeTo(parent);
        setVisible(true);
    }

    // Construye la pestaña de busqueda de pacientes con filtro de expresion regular y JTable
    private JPanel crearPanelPacientes() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JTextField txtPatron = new JTextField(20);
        JButton btnBuscar = new JButton("Buscar Patrón");
        JButton btnTodos = new JButton("Mostrar Todos");

        panelSuperior.add(new JLabel("Patrón en Nombre (ej. María|^Dr|López):"));
        panelSuperior.add(txtPatron);
        panelSuperior.add(btnBuscar);
        panelSuperior.add(btnTodos);

        String[] columnas = {"ID", "Nombre", "Edad", "Dirección"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modelo);

        btnBuscar.addActionListener(e -> {
            try {
                modelo.setRowCount(0);
                String patron = txtPatron.getText().trim();
                List<Paciente> lista = patron.isEmpty() ? fachada.listarPacientes() : fachada.buscarPacientesPorNombre(patron);
                for (Paciente p : lista) {
                    modelo.addRow(new Object[]{p.getId(), p.getNombre(), p.getEdad(), p.getDireccion()});
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en búsqueda o patrón inválido: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnTodos.addActionListener(e -> {
            txtPatron.setText("");
            btnBuscar.doClick();
        });

        btnTodos.doClick();
        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return panel;
    }

    // Construye la pestaña de busqueda de consultas por patron de fecha dd/MM/yyyy
    private JPanel crearPanelConsultas() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JTextField txtPatronFecha = new JTextField(15);
        JButton btnBuscar = new JButton("Buscar Fecha");
        JButton btnTodas = new JButton("Mostrar Todas");

        panelSuperior.add(new JLabel("Patrón Fecha (ej. 07/01/2025 o /01/2025):"));
        panelSuperior.add(txtPatronFecha);
        panelSuperior.add(btnBuscar);
        panelSuperior.add(btnTodas);

        String[] columnas = {"ID", "Fecha", "Paciente", "Médico", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modelo);

        btnBuscar.addActionListener(e -> {
            try {
                modelo.setRowCount(0);
                String patron = txtPatronFecha.getText().trim();
                List<Consulta> lista = patron.isEmpty() ? fachada.listarConsultas() : fachada.buscarConsultasPorFecha(patron);
                for (Consulta c : lista) {
                    modelo.addRow(new Object[]{c.getId(), c.getFecha(), c.getPaciente().getNombre(), c.getMedico().getNombre(), c.getEstado()});
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error en búsqueda o patrón inválido: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnTodas.addActionListener(e -> {
            txtPatronFecha.setText("");
            btnBuscar.doClick();
        });

        btnTodas.doClick();
        panel.add(panelSuperior, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelMedicos() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        String[] columnas = {"ID", "Nombre", "Especialidad"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modelo);

        try {
            for (Medico m : fachada.listarMedicos()) {
                modelo.addRow(new Object[]{m.getId(), m.getNombre(), m.getEspecialidad().getNombre()});
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar médicos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelInventario() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        String[] columnas = {"ID", "Equipo Médico", "Cantidad Disponible"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modelo);

        try {
            for (EquipoMedico eq : fachada.listarEquiposMedicos()) {
                modelo.addRow(new Object[]{eq.getId(), eq.getNombre(), eq.getCantidad()});
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar inventario: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return panel;
    }
}
