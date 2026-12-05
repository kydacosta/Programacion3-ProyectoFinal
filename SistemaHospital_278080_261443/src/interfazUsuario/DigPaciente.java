/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfazUsuario;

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
public class DigPaciente extends JDialog implements ActionListener {

    private Paciente paciente;
    private int operacion;
    private StringBuffer respuesta;

    private JTextField campoTextoId;
    private JTextField campoTextoNombre;
    private JTextField campoTextoEdad;
    private JTextField campoTextoDireccion;

    private JButton botonAceptar;
    private JButton botonRestaurar;
    private JButton botonCancelar;

    // Constructor que configura el cuadro de dialogo segun el tipo de operacion CRUD
    public DigPaciente(JFrame parent, String title, boolean modal, Paciente paciente, int operacion, StringBuffer respuesta) {
        super(parent, title, modal);
        this.paciente = paciente;
        this.operacion = operacion;
        this.respuesta = respuesta;

        inicializarComponentes();
        configurarOperacion();

        setSize(420, 260);
        setLocationRelativeTo(parent);
        setVisible(true);
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 8, 8));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        panelCampos.add(new JLabel("ID Paciente:"));
        campoTextoId = new JTextField();
        panelCampos.add(campoTextoId);

        panelCampos.add(new JLabel("Nombre:"));
        campoTextoNombre = new JTextField();
        panelCampos.add(campoTextoNombre);

        panelCampos.add(new JLabel("Edad:"));
        campoTextoEdad = new JTextField();
        panelCampos.add(campoTextoEdad);

        panelCampos.add(new JLabel("Dirección:"));
        campoTextoDireccion = new JTextField();
        panelCampos.add(campoTextoDireccion);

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

    // Estructura switch para habilitar o bloquear campos segun si es alta, edicion o baja
    private void configurarOperacion() {
        switch (operacion) {
            case ConstantesGUI.AGREGAR:
                campoTextoId.setText(String.valueOf(paciente.getId()));
                campoTextoId.setEditable(false);
                break;
            case ConstantesGUI.ACTUALIZAR:
                cargarDatos();
                campoTextoId.setEditable(false);
                break;
            case ConstantesGUI.ELIMINAR:
            case ConstantesGUI.DESPLEGAR:
                cargarDatos();
                campoTextoId.setEditable(false);
                campoTextoNombre.setEditable(false);
                campoTextoEdad.setEditable(false);
                campoTextoDireccion.setEditable(false);
                botonRestaurar.setEnabled(false);
                break;
        }
    }

    private void cargarDatos() {
        campoTextoId.setText(String.valueOf(paciente.getId()));
        campoTextoNombre.setText(paciente.getNombre());
        campoTextoEdad.setText(String.valueOf(paciente.getEdad()));
        campoTextoDireccion.setText(paciente.getDireccion());
    }

    // Valida entradas con los metodos regex de Paciente antes de confirmar la operacion
    private boolean validarEntradas() {
        String nombre = campoTextoNombre.getText().trim();
        if (!Paciente.validaNombrePaciente(nombre)) {
            JOptionPane.showMessageDialog(this, "Nombre inválido: solo letras y espacios (máximo 50 caracteres).", "Error de validación", JOptionPane.ERROR_MESSAGE);
            campoTextoNombre.requestFocus();
            return false;
        }

        int edad;
        try {
            edad = Integer.parseInt(campoTextoEdad.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "La edad debe ser un número entero.", "Error de validación", JOptionPane.ERROR_MESSAGE);
            campoTextoEdad.requestFocus();
            return false;
        }

        if (!Paciente.validaEdad(edad)) {
            JOptionPane.showMessageDialog(this, "Edad inválida: debe estar en el rango de 0 a 120 años.", "Error de validación", JOptionPane.ERROR_MESSAGE);
            campoTextoEdad.requestFocus();
            return false;
        }

        String direccion = campoTextoDireccion.getText().trim();
        if (!Paciente.validaDireccion(direccion)) {
            JOptionPane.showMessageDialog(this, "Dirección inválida: use letras, números y símbolos comunes (.,#-).", "Error de validación", JOptionPane.ERROR_MESSAGE);
            campoTextoDireccion.requestFocus();
            return false;
        }

        paciente.setNombre(nombre);
        paciente.setEdad(edad);
        paciente.setDireccion(direccion);
        return true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botonAceptar) {
            if (operacion == ConstantesGUI.AGREGAR || operacion == ConstantesGUI.ACTUALIZAR) {
                if (!validarEntradas()) {
                    return;
                }
            }
            if (operacion == ConstantesGUI.ACTUALIZAR || operacion == ConstantesGUI.ELIMINAR) {
                int conf = JOptionPane.showConfirmDialog(this, "¿Confirma que desea realizar esta operación?", "Confirmación", JOptionPane.YES_NO_OPTION);
                if (conf != JOptionPane.YES_OPTION) {
                    return;
                }
            }
            respuesta.delete(0, respuesta.length());
            respuesta.append(ConstantesGUI.ACEPTAR);
            dispose();
        } else if (e.getSource() == botonRestaurar) {
            if (operacion == ConstantesGUI.AGREGAR) {
                campoTextoNombre.setText("");
                campoTextoEdad.setText("");
                campoTextoDireccion.setText("");
            } else {
                cargarDatos();
            }
        } else if (e.getSource() == botonCancelar) {
            respuesta.delete(0, respuesta.length());
            respuesta.append(ConstantesGUI.CANCELAR);
            dispose();
        }
    }
}
