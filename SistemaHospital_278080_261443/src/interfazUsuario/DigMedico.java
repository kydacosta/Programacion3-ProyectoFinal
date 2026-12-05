/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfazUsuario;

import entidades.Especialidad;
import entidades.Medico;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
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
public class DigMedico extends JDialog implements ActionListener {

    private Medico medico;
    private DefaultComboBoxModel<Especialidad> listaEspecialidades;
    private StringBuffer respuesta;

    private JTextField campoTextoId;
    private JTextField campoTextoNombre;
    private JComboBox<Especialidad> cajaCombinadaEspecialidades;

    private JButton botonAceptar;
    private JButton botonRestaurar;
    private JButton botonCancelar;

    public DigMedico(JFrame parent, String title, boolean modal, Medico medico, List<Especialidad> especialidades, StringBuffer respuesta) {
        super(parent, title, modal);
        this.medico = medico;
        this.respuesta = respuesta;
        this.listaEspecialidades = new DefaultComboBoxModel<>();
        for (Especialidad esp : especialidades) {
            this.listaEspecialidades.addElement(esp);
        }

        inicializarComponentes();
        campoTextoId.setText(String.valueOf(medico.getId()));
        campoTextoId.setEditable(false);

        setSize(420, 230);
        setLocationRelativeTo(parent);
        setVisible(true);
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(3, 2, 8, 8));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        panelCampos.add(new JLabel("ID Médico:"));
        campoTextoId = new JTextField();
        panelCampos.add(campoTextoId);

        panelCampos.add(new JLabel("Nombre:"));
        campoTextoNombre = new JTextField();
        panelCampos.add(campoTextoNombre);

        panelCampos.add(new JLabel("Especialidad:"));
        cajaCombinadaEspecialidades = new JComboBox<>(listaEspecialidades);
        panelCampos.add(cajaCombinadaEspecialidades);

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
            String nombre = campoTextoNombre.getText().trim();
            if (!Medico.validaNombreMedico(nombre)) {
                JOptionPane.showMessageDialog(this, "Nombre inválido: solo letras, puntos y espacios (máximo 50 caracteres).", "Error de validación", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Especialidad espSeleccionada = (Especialidad) cajaCombinadaEspecialidades.getSelectedItem();
            if (espSeleccionada == null || !Medico.validaEspecialidad(espSeleccionada.getNombre())) {
                JOptionPane.showMessageDialog(this, "Especialidad inválida.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                return;
            }
            medico.setNombre(nombre);
            medico.setEspecialidad(espSeleccionada);
            respuesta.delete(0, respuesta.length());
            respuesta.append(ConstantesGUI.ACEPTAR);
            dispose();
        } else if (e.getSource() == botonRestaurar) {
            campoTextoNombre.setText("");
            if (cajaCombinadaEspecialidades.getItemCount() > 0) {
                cajaCombinadaEspecialidades.setSelectedIndex(0);
            }
        } else if (e.getSource() == botonCancelar) {
            respuesta.delete(0, respuesta.length());
            respuesta.append(ConstantesGUI.CANCELAR);
            dispose();
        }
    }
}
