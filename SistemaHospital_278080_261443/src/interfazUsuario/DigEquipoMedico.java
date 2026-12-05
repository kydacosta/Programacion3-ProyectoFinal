/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfazUsuario;

import entidades.EquipoMedico;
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
public class DigEquipoMedico extends JDialog implements ActionListener {

    private EquipoMedico equipo;
    private int operacion;
    private StringBuffer respuesta;
    private int cantidadAjuste;

    private JTextField campoTextoId;
    private JTextField campoTextoNombre;
    private JTextField campoTextoCantidadActual;
    private JTextField campoTextoCantidadAjuste;

    private JButton botonAceptar;
    private JButton botonRestaurar;
    private JButton botonCancelar;

    public DigEquipoMedico(JFrame parent, String title, boolean modal, EquipoMedico equipo, int operacion, StringBuffer respuesta) {
        super(parent, title, modal);
        this.equipo = equipo;
        this.operacion = operacion;
        this.respuesta = respuesta;

        inicializarComponentes();
        configurarOperacion();

        setSize(430, 260);
        setLocationRelativeTo(parent);
        setVisible(true);
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 8, 8));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        panelCampos.add(new JLabel("ID Equipo:"));
        campoTextoId = new JTextField();
        panelCampos.add(campoTextoId);

        panelCampos.add(new JLabel("Nombre Equipo:"));
        campoTextoNombre = new JTextField();
        panelCampos.add(campoTextoNombre);

        panelCampos.add(new JLabel("Stock Actual:"));
        campoTextoCantidadActual = new JTextField();
        panelCampos.add(campoTextoCantidadActual);

        String etiquetaAjuste = (operacion == ConstantesGUI.DESINVENTARIAR) ? "Cantidad a retirar:" : "Cantidad a ingresar:";
        panelCampos.add(new JLabel(etiquetaAjuste));
        campoTextoCantidadAjuste = new JTextField();
        panelCampos.add(campoTextoCantidadAjuste);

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

    private void configurarOperacion() {
        campoTextoId.setText(String.valueOf(equipo.getId()));
        campoTextoId.setEditable(false);
        campoTextoCantidadActual.setEditable(false);

        if (operacion == ConstantesGUI.AGREGAR) {
            campoTextoCantidadActual.setText("0");
        } else {
            campoTextoNombre.setText(equipo.getNombre());
            campoTextoNombre.setEditable(false);
            campoTextoCantidadActual.setText(String.valueOf(equipo.getCantidad()));
        }
    }

    public int getCantidadAjuste() {
        return cantidadAjuste;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botonAceptar) {
            if (operacion == ConstantesGUI.AGREGAR) {
                String nombre = campoTextoNombre.getText().trim();
                if (!EquipoMedico.validaNombreEquipo(nombre)) {
                    JOptionPane.showMessageDialog(this, "Nombre inválido: solo letras y números (máximo 30 caracteres).", "Error de validación", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                equipo.setNombre(nombre);
            }

            int cant;
            try {
                cant = Integer.parseInt(campoTextoCantidadAjuste.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser un número entero.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!EquipoMedico.validaCantidadEquipo(cant)) {
                JOptionPane.showMessageDialog(this, "Cantidad inválida: debe ser un entero positivo mayor a 0.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (operacion == ConstantesGUI.DESINVENTARIAR && cant > equipo.getCantidad()) {
                JOptionPane.showMessageDialog(this, "Stock insuficiente. Disponible: " + equipo.getCantidad(), "Error de inventario", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int conf = JOptionPane.showConfirmDialog(this, "¿Confirma el ajuste de inventario?", "Confirmación", JOptionPane.YES_NO_OPTION);
            if (conf != JOptionPane.YES_OPTION) {
                return;
            }

            this.cantidadAjuste = cant;
            if (operacion == ConstantesGUI.AGREGAR) {
                equipo.setCantidad(cant);
            }
            respuesta.delete(0, respuesta.length());
            respuesta.append(ConstantesGUI.ACEPTAR);
            dispose();
        } else if (e.getSource() == botonRestaurar) {
            if (operacion == ConstantesGUI.AGREGAR) {
                campoTextoNombre.setText("");
            }
            campoTextoCantidadAjuste.setText("");
        } else if (e.getSource() == botonCancelar) {
            respuesta.delete(0, respuesta.length());
            respuesta.append(ConstantesGUI.CANCELAR);
            dispose();
        }
    }
}
