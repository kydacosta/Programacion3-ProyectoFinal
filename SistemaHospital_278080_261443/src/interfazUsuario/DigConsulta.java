/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfazUsuario;

import entidades.Consulta;
import entidades.Medico;
import entidades.Paciente;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author anhedonico
 */
public class DigConsulta extends JDialog implements ActionListener {

    private Consulta consulta;
    private StringBuffer respuesta;

    private JTextField campoTextoId;
    private JTextField campoTextoPaciente;
    private JTextField campoTextoMedico;
    private JTextField campoTextoFecha;

    private JButton botonAceptar;
    private JButton botonRestaurar;
    private JButton botonCancelar;

    public DigConsulta(JFrame parent, String title, boolean modal, Consulta consulta, Paciente paciente, Medico medico, StringBuffer respuesta) {
        super(parent, title, modal);
        this.consulta = consulta;
        this.consulta.setPaciente(paciente);
        this.consulta.setMedico(medico);
        this.respuesta = respuesta;

        inicializarComponentes();
        campoTextoId.setText(String.valueOf(consulta.getId()));
        campoTextoId.setEditable(false);
        campoTextoPaciente.setText(paciente.getId() + " - " + paciente.getNombre());
        campoTextoPaciente.setEditable(false);
        campoTextoMedico.setText(medico.getId() + " - " + medico.getNombre());
        campoTextoMedico.setEditable(false);

        setSize(450, 260);
        setLocationRelativeTo(parent);
        setVisible(true);
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 8, 8));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        panelCampos.add(new JLabel("ID Consulta:"));
        campoTextoId = new JTextField();
        panelCampos.add(campoTextoId);

        panelCampos.add(new JLabel("Paciente:"));
        campoTextoPaciente = new JTextField();
        panelCampos.add(campoTextoPaciente);

        panelCampos.add(new JLabel("Médico:"));
        campoTextoMedico = new JTextField();
        panelCampos.add(campoTextoMedico);

        panelCampos.add(new JLabel("Fecha (dd/MM/yyyy):"));
        campoTextoFecha = new JTextField();
        panelCampos.add(campoTextoFecha);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        botonAceptar = new JButton("Aceptar");
        botonRestaurar = new JButton("Restaurar");
        botonCancelar = new JButton("Cancelar");

        botonAceptar.addActionListener(this);
        botonRestaurar.addActionListener(this);
        botonCancelar.addActionListener(this);

        panelBotones.add(botonAceptar);
        panelBotones.add(botonRestaurar);
        panelBotones.add(botonCancelar);

        add(panelCampos, BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botonAceptar) {
            if (!Consulta.validaIdConsulta(consulta.getId())) {
                JOptionPane.showMessageDialog(this, "ID de consulta inválido: debe ser mayor a 0.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String fecha = campoTextoFecha.getText().trim();
            if (!Consulta.validaFechaConsulta(fecha)) {
                JOptionPane.showMessageDialog(this, "Fecha inválida: utilice el formato dd/MM/yyyy (ej. 07/01/2025).", "Error de validación", JOptionPane.ERROR_MESSAGE);
                campoTextoFecha.requestFocus();
                return;
            }
            int conf = JOptionPane.showConfirmDialog(this, "¿Confirma el agendamiento de la consulta?", "Confirmación", JOptionPane.YES_NO_OPTION);
            if (conf != JOptionPane.YES_OPTION) {
                return;
            }
            consulta.setFecha(fecha);
            consulta.setEstado("PROGRAMADA");
            respuesta.delete(0, respuesta.length());
            respuesta.append(ConstantesGUI.ACEPTAR);
            dispose();
        } else if (e.getSource() == botonRestaurar) {
            campoTextoFecha.setText("");
        } else if (e.getSource() == botonCancelar) {
            respuesta.delete(0, respuesta.length());
            respuesta.append(ConstantesGUI.CANCELAR);
            dispose();
        }
    }
}
