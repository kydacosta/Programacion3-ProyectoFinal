package interfazUsuario;

import control.Control;
import entidades.Consulta;
import entidades.EquipoMedico;
import entidades.Medico;
import entidades.Paciente;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import persistencia.IPersistenciaFachada;
import persistencia.PersistenciaFachada;

public class FrmHospital extends javax.swing.JFrame {

    private final Control control;
    private final IPersistenciaFachada fachada;

    public FrmHospital() {
        initComponents();
        this.control = new Control();
        this.fachada = new PersistenciaFachada();
        cargarTodasLasTablas();
    }

    // Actualiza las cuatro tablas de la vista con los registros leidos desde los archivos
    private void cargarTodasLasTablas() {
        try {
            DefaultTableModel modPac = (DefaultTableModel) tablaPacientes.getModel();
            modPac.setRowCount(0);
            for (Paciente p : fachada.listarPacientes()) {
                modPac.addRow(new Object[]{p.getId(), p.getNombre(), p.getEdad(), p.getDireccion()});
            }

            DefaultTableModel modMed = (DefaultTableModel) tablaMedicos.getModel();
            modMed.setRowCount(0);
            for (Medico m : fachada.listarMedicos()) {
                modMed.addRow(new Object[]{m.getId(), m.getNombre(), m.getEspecialidad().getNombre()});
            }

            DefaultTableModel modEq = (DefaultTableModel) tablaEquipos.getModel();
            modEq.setRowCount(0);
            for (EquipoMedico eq : fachada.listarEquiposMedicos()) {
                modEq.addRow(new Object[]{eq.getId(), eq.getNombre(), eq.getCantidad()});
            }

            DefaultTableModel modCon = (DefaultTableModel) tablaConsultas.getModel();
            modCon.setRowCount(0);
            for (Consulta c : fachada.listarConsultas()) {
                modCon.addRow(new Object[]{c.getId(), c.getFecha(), c.getPaciente().getNombre(), c.getMedico().getNombre(), c.getEstado()});
            }
        } catch (IOException ex) {
            System.err.println("Error al cargar tablas: " + ex.getMessage());
        }
    }

    private void limpiarFormulario() {
        txtIdPaciente.setText("");
        txtNombrePaciente.setText("");
        txtEdadPaciente.setText("");
        txtDireccionPaciente.setText("");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelFondo = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        lblId = new javax.swing.JLabel();
        lblNombre = new javax.swing.JLabel();
        lblEdad = new javax.swing.JLabel();
        lblDireccion = new javax.swing.JLabel();
        txtIdPaciente = new javax.swing.JTextField();
        txtNombrePaciente = new javax.swing.JTextField();
        txtEdadPaciente = new javax.swing.JTextField();
        txtDireccionPaciente = new javax.swing.JTextField();
        btnGuardarPaciente = new javax.swing.JButton();
        btnLimpiarPaciente = new javax.swing.JButton();
        btnVerDatos = new javax.swing.JButton();
        lblPatron = new javax.swing.JLabel();
        txtFiltroPatron = new javax.swing.JTextField();
        btnFiltrar = new javax.swing.JButton();
        pestanasDatos = new javax.swing.JTabbedPane();
        scrollPacientes = new javax.swing.JScrollPane();
        tablaPacientes = new javax.swing.JTable();
        scrollMedicos = new javax.swing.JScrollPane();
        tablaMedicos = new javax.swing.JTable();
        scrollEquipos = new javax.swing.JScrollPane();
        tablaEquipos = new javax.swing.JTable();
        scrollConsultas = new javax.swing.JScrollPane();
        tablaConsultas = new javax.swing.JTable();
        lblTitulo1 = new javax.swing.JLabel();
        menuBar = new javax.swing.JMenuBar();
        menuCatalogos = new javax.swing.JMenu();
        menuCatalogoPacientes = new javax.swing.JMenu();
        opcionMenuAgregarPaciente = new javax.swing.JMenuItem();
        opcionMenuActualizarPaciente = new javax.swing.JMenuItem();
        opcionMenuEliminarPaciente = new javax.swing.JMenuItem();
        opcionMenuConsultarPacienteId = new javax.swing.JMenuItem();
        menuCatalogoMedicos = new javax.swing.JMenu();
        opcionMenuAgregarMedico = new javax.swing.JMenuItem();
        opcionMenuConsultarMedicoId = new javax.swing.JMenuItem();
        menuCatalogoEspecialidades = new javax.swing.JMenu();
        opcionMenuAgregarEspecialidad = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        opcionMenuSalir = new javax.swing.JMenuItem();
        menuInventarios = new javax.swing.JMenu();
        opcionMenuAgregarEquipo = new javax.swing.JMenuItem();
        opcionMenuInventariarEquipo = new javax.swing.JMenuItem();
        opcionMenuDesinventariarEquipo = new javax.swing.JMenuItem();
        opcionMenuConsultarEquipoId = new javax.swing.JMenuItem();
        menuConsultas = new javax.swing.JMenu();
        opcionMenuAgendarConsulta = new javax.swing.JMenuItem();
        opcionMenuCancelarConsulta = new javax.swing.JMenuItem();
        jSeparator2 = new javax.swing.JPopupMenu.Separator();
        opcionMenuBuscarPatrones = new javax.swing.JMenuItem();
        menuAyuda = new javax.swing.JMenu();
        opcionMenuAcercaDe = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema de Gestión Hospitalaria");

        panelFondo.setBackground(new java.awt.Color(10, 48, 85));

        lblTitulo.setFont(new java.awt.Font("SansSerif", 1, 20)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo.setText("Gestión Hospitalaria");

        lblId.setForeground(new java.awt.Color(255, 255, 255));
        lblId.setText("ID Paciente:");

        lblNombre.setForeground(new java.awt.Color(255, 255, 255));
        lblNombre.setText("Nombre:");

        lblEdad.setForeground(new java.awt.Color(255, 255, 255));
        lblEdad.setText("Edad:");

        lblDireccion.setForeground(new java.awt.Color(255, 255, 255));
        lblDireccion.setText("Dirección:");

        btnGuardarPaciente.setText("Guardar");
        btnGuardarPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarPacienteActionPerformed(evt);
            }
        });

        btnLimpiarPaciente.setText("Limpiar");
        btnLimpiarPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarPacienteActionPerformed(evt);
            }
        });

        btnVerDatos.setText("Ver Datos Actualizados");
        btnVerDatos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerDatosActionPerformed(evt);
            }
        });

        lblPatron.setForeground(new java.awt.Color(255, 255, 255));
        lblPatron.setText("Buscar:");

        btnFiltrar.setText("Filtrar");
        btnFiltrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrarActionPerformed(evt);
            }
        });

        tablaPacientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Edad", "Dirección"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollPacientes.setViewportView(tablaPacientes);

        pestanasDatos.addTab("Pacientes", scrollPacientes);

        tablaMedicos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Especialidad"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollMedicos.setViewportView(tablaMedicos);

        pestanasDatos.addTab("Médicos", scrollMedicos);

        tablaEquipos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Equipo Médico", "Cantidad"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollEquipos.setViewportView(tablaEquipos);

        pestanasDatos.addTab("Inventario", scrollEquipos);

        tablaConsultas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Fecha", "Paciente", "Médico", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollConsultas.setViewportView(tablaConsultas);

        pestanasDatos.addTab("Consultas", scrollConsultas);

        lblTitulo1.setFont(new java.awt.Font("SansSerif", 1, 14)); // NOI18N
        lblTitulo1.setForeground(new java.awt.Color(255, 255, 255));
        lblTitulo1.setText("TelleBoys");

        javax.swing.GroupLayout panelFondoLayout = new javax.swing.GroupLayout(panelFondo);
        panelFondo.setLayout(panelFondoLayout);
        panelFondoLayout.setHorizontalGroup(
            panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFondoLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(panelFondoLayout.createSequentialGroup()
                        .addComponent(btnLimpiarPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnGuardarPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(51, 51, 51))
                    .addGroup(panelFondoLayout.createSequentialGroup()
                        .addGroup(panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTitulo)
                            .addGroup(panelFondoLayout.createSequentialGroup()
                                .addGroup(panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblNombre)
                                    .addComponent(lblEdad)
                                    .addComponent(lblDireccion))
                                .addGap(31, 31, 31)
                                .addGroup(panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtNombrePaciente)
                                    .addComponent(txtEdadPaciente)
                                    .addComponent(txtDireccionPaciente, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)))
                            .addComponent(lblTitulo1)
                            .addGroup(panelFondoLayout.createSequentialGroup()
                                .addComponent(lblId)
                                .addGap(18, 18, 18)
                                .addComponent(txtIdPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(32, 32, 32)))
                .addGroup(panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelFondoLayout.createSequentialGroup()
                        .addComponent(btnVerDatos)
                        .addGap(18, 18, 18)
                        .addComponent(lblPatron)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtFiltroPatron, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnFiltrar))
                    .addComponent(pestanasDatos, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(25, 25, 25))
        );
        panelFondoLayout.setVerticalGroup(
            panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFondoLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitulo)
                    .addComponent(btnVerDatos)
                    .addComponent(lblPatron)
                    .addComponent(txtFiltroPatron, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFiltrar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTitulo1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelFondoLayout.createSequentialGroup()
                        .addGap(33, 33, 33)
                        .addGroup(panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblId)
                            .addComponent(txtIdPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblNombre)
                            .addComponent(txtNombrePaciente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblEdad)
                            .addComponent(txtEdadPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblDireccion)
                            .addComponent(txtDireccionPaciente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(90, 90, 90)
                        .addGroup(panelFondoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnLimpiarPaciente)
                            .addComponent(btnGuardarPaciente))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(pestanasDatos, javax.swing.GroupLayout.DEFAULT_SIZE, 428, Short.MAX_VALUE))
                .addGap(24, 24, 24))
        );

        menuCatalogos.setText("Catálogos");

        menuCatalogoPacientes.setText("Pacientes");

        opcionMenuAgregarPaciente.setText("Agregar (Ventana)");
        opcionMenuAgregarPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuAgregarPacienteActionPerformed(evt);
            }
        });
        menuCatalogoPacientes.add(opcionMenuAgregarPaciente);

        opcionMenuActualizarPaciente.setText("Actualizar");
        opcionMenuActualizarPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuActualizarPacienteActionPerformed(evt);
            }
        });
        menuCatalogoPacientes.add(opcionMenuActualizarPaciente);

        opcionMenuEliminarPaciente.setText("Eliminar");
        opcionMenuEliminarPaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuEliminarPacienteActionPerformed(evt);
            }
        });
        menuCatalogoPacientes.add(opcionMenuEliminarPaciente);

        opcionMenuConsultarPacienteId.setText("Consultar por ID");
        opcionMenuConsultarPacienteId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuConsultarPacienteIdActionPerformed(evt);
            }
        });
        menuCatalogoPacientes.add(opcionMenuConsultarPacienteId);

        menuCatalogos.add(menuCatalogoPacientes);

        menuCatalogoMedicos.setText("Médicos");

        opcionMenuAgregarMedico.setText("Agregar");
        opcionMenuAgregarMedico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuAgregarMedicoActionPerformed(evt);
            }
        });
        menuCatalogoMedicos.add(opcionMenuAgregarMedico);

        opcionMenuConsultarMedicoId.setText("Consultar por ID");
        opcionMenuConsultarMedicoId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuConsultarMedicoIdActionPerformed(evt);
            }
        });
        menuCatalogoMedicos.add(opcionMenuConsultarMedicoId);

        menuCatalogos.add(menuCatalogoMedicos);

        menuCatalogoEspecialidades.setText("Especialidades");

        opcionMenuAgregarEspecialidad.setText("Agregar");
        opcionMenuAgregarEspecialidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuAgregarEspecialidadActionPerformed(evt);
            }
        });
        menuCatalogoEspecialidades.add(opcionMenuAgregarEspecialidad);

        menuCatalogos.add(menuCatalogoEspecialidades);
        menuCatalogos.add(jSeparator1);

        opcionMenuSalir.setText("Salir");
        opcionMenuSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuSalirActionPerformed(evt);
            }
        });
        menuCatalogos.add(opcionMenuSalir);

        menuBar.add(menuCatalogos);

        menuInventarios.setText("Inventarios");

        opcionMenuAgregarEquipo.setText("Registrar Equipo Médico");
        opcionMenuAgregarEquipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuAgregarEquipoActionPerformed(evt);
            }
        });
        menuInventarios.add(opcionMenuAgregarEquipo);

        opcionMenuInventariarEquipo.setText("Inventariar (Añadir Stock)");
        opcionMenuInventariarEquipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuInventariarEquipoActionPerformed(evt);
            }
        });
        menuInventarios.add(opcionMenuInventariarEquipo);

        opcionMenuDesinventariarEquipo.setText("Desinventariar (Reducir Stock)");
        opcionMenuDesinventariarEquipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuDesinventariarEquipoActionPerformed(evt);
            }
        });
        menuInventarios.add(opcionMenuDesinventariarEquipo);

        opcionMenuConsultarEquipoId.setText("Consultar Equipo por ID");
        opcionMenuConsultarEquipoId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuConsultarEquipoIdActionPerformed(evt);
            }
        });
        menuInventarios.add(opcionMenuConsultarEquipoId);

        menuBar.add(menuInventarios);

        menuConsultas.setText("Consultas");

        opcionMenuAgendarConsulta.setText("Agendar Consulta");
        opcionMenuAgendarConsulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuAgendarConsultaActionPerformed(evt);
            }
        });
        menuConsultas.add(opcionMenuAgendarConsulta);

        opcionMenuCancelarConsulta.setText("Cancelar Consulta");
        opcionMenuCancelarConsulta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuCancelarConsultaActionPerformed(evt);
            }
        });
        menuConsultas.add(opcionMenuCancelarConsulta);
        menuConsultas.add(jSeparator2);

        opcionMenuBuscarPatrones.setText("Ventana Avanzada de Búsquedas");
        opcionMenuBuscarPatrones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuBuscarPatronesActionPerformed(evt);
            }
        });
        menuConsultas.add(opcionMenuBuscarPatrones);

        menuBar.add(menuConsultas);

        menuAyuda.setText("Ayuda");

        opcionMenuAcercaDe.setText("Acerca de");
        opcionMenuAcercaDe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                opcionMenuAcercaDeActionPerformed(evt);
            }
        });
        menuAyuda.add(opcionMenuAcercaDe);

        menuBar.add(menuAyuda);

        setJMenuBar(menuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(panelFondo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarPacienteActionPerformed
        int id;
        int edad;
        try {
            id = Integer.parseInt(txtIdPaciente.getText().trim());
            if (id <= 0) {
                JOptionPane.showMessageDialog(this, "El ID debe ser mayor a 0.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El ID debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String nombre = txtNombrePaciente.getText().trim();
        if (!Paciente.validaNombrePaciente(nombre)) {
            JOptionPane.showMessageDialog(this, "Nombre inválido: solo letras y espacios (máx. 50 caracteres).", "Validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            edad = Integer.parseInt(txtEdadPaciente.getText().trim());
            if (!Paciente.validaEdad(edad)) {
                JOptionPane.showMessageDialog(this, "Edad inválida: debe ser entre 0 y 120.", "Validación", JOptionPane.ERROR_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La edad debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String direccion = txtDireccionPaciente.getText().trim();
        if (!Paciente.validaDireccion(direccion)) {
            JOptionPane.showMessageDialog(this, "Dirección inválida: use letras, números y símbolos comunes.", "Validación", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            fachada.agregarPaciente(new Paciente(id, nombre, edad, direccion));
            JOptionPane.showMessageDialog(this, "Paciente guardado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarFormulario();
            cargarTodasLasTablas();
            pestanasDatos.setSelectedIndex(0);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error de archivo", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnGuardarPacienteActionPerformed

    private void btnLimpiarPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarPacienteActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarPacienteActionPerformed

    private void btnVerDatosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerDatosActionPerformed
        txtFiltroPatron.setText("");
        cargarTodasLasTablas();
    }//GEN-LAST:event_btnVerDatosActionPerformed

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        String patron = txtFiltroPatron.getText().trim();
        if (patron.isEmpty()) {
            cargarTodasLasTablas();
            return;
        }
        int pestana = pestanasDatos.getSelectedIndex();
        try {
            if (pestana == 0) {
                DefaultTableModel modPac = (DefaultTableModel) tablaPacientes.getModel();
                modPac.setRowCount(0);
                for (Paciente p : fachada.buscarPacientesPorNombre(patron)) {
                    modPac.addRow(new Object[]{p.getId(), p.getNombre(), p.getEdad(), p.getDireccion()});
                }
            } else if (pestana == 3) {
                DefaultTableModel modCon = (DefaultTableModel) tablaConsultas.getModel();
                modCon.setRowCount(0);
                for (Consulta c : fachada.buscarConsultasPorFecha(patron)) {
                    modCon.addRow(new Object[]{c.getId(), c.getFecha(), c.getPaciente().getNombre(), c.getMedico().getNombre(), c.getEstado()});
                }
            } else {
                JOptionPane.showMessageDialog(this, "El filtro por patrón aplica en Pacientes (nombre) y Consultas (fecha).", "Aviso", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Patrón inválido: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnFiltrarActionPerformed

    private void opcionMenuAgregarPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuAgregarPacienteActionPerformed
        control.agregaPaciente(this);
        cargarTodasLasTablas();
    }//GEN-LAST:event_opcionMenuAgregarPacienteActionPerformed

    private void opcionMenuActualizarPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuActualizarPacienteActionPerformed
        control.actualizaPaciente(this);
        cargarTodasLasTablas();
    }//GEN-LAST:event_opcionMenuActualizarPacienteActionPerformed

    private void opcionMenuEliminarPacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuEliminarPacienteActionPerformed
        control.eliminaPaciente(this);
        cargarTodasLasTablas();
    }//GEN-LAST:event_opcionMenuEliminarPacienteActionPerformed

    private void opcionMenuConsultarPacienteIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuConsultarPacienteIdActionPerformed
        control.consultaPacientePorId(this);
    }//GEN-LAST:event_opcionMenuConsultarPacienteIdActionPerformed

    private void opcionMenuAgregarMedicoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuAgregarMedicoActionPerformed
        control.agregaMedico(this);
        cargarTodasLasTablas();
    }//GEN-LAST:event_opcionMenuAgregarMedicoActionPerformed

    private void opcionMenuConsultarMedicoIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuConsultarMedicoIdActionPerformed
        control.consultaMedicoPorId(this);
    }//GEN-LAST:event_opcionMenuConsultarMedicoIdActionPerformed

    private void opcionMenuAgregarEspecialidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuAgregarEspecialidadActionPerformed
        control.agregaEspecialidad(this);
    }//GEN-LAST:event_opcionMenuAgregarEspecialidadActionPerformed

    private void opcionMenuSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_opcionMenuSalirActionPerformed

    private void opcionMenuAgregarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuAgregarEquipoActionPerformed
        control.agregaEquipoMedico(this);
        cargarTodasLasTablas();
    }//GEN-LAST:event_opcionMenuAgregarEquipoActionPerformed

    private void opcionMenuInventariarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuInventariarEquipoActionPerformed
        control.inventariaEquipo(this);
        cargarTodasLasTablas();
    }//GEN-LAST:event_opcionMenuInventariarEquipoActionPerformed

    private void opcionMenuDesinventariarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuDesinventariarEquipoActionPerformed
        control.desinventariaEquipo(this);
        cargarTodasLasTablas();
    }//GEN-LAST:event_opcionMenuDesinventariarEquipoActionPerformed

    private void opcionMenuConsultarEquipoIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuConsultarEquipoIdActionPerformed
        control.consultaEquipoPorId(this);
    }//GEN-LAST:event_opcionMenuConsultarEquipoIdActionPerformed

    private void opcionMenuAgendarConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuAgendarConsultaActionPerformed
        control.agendaConsulta(this);
        cargarTodasLasTablas();
    }//GEN-LAST:event_opcionMenuAgendarConsultaActionPerformed

    private void opcionMenuCancelarConsultaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuCancelarConsultaActionPerformed
        control.cancelaConsulta(this);
        cargarTodasLasTablas();
    }//GEN-LAST:event_opcionMenuCancelarConsultaActionPerformed

    private void opcionMenuBuscarPatronesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuBuscarPatronesActionPerformed
        control.abreBusquedas(this);
    }//GEN-LAST:event_opcionMenuBuscarPatronesActionPerformed

    private void opcionMenuAcercaDeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_opcionMenuAcercaDeActionPerformed
        JOptionPane.showMessageDialog(this, "Sistema de Gestión Hospitalaria\nProgramación III - ITSON", "Acerca de", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_opcionMenuAcercaDeActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnGuardarPaciente;
    private javax.swing.JButton btnLimpiarPaciente;
    private javax.swing.JButton btnVerDatos;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JPopupMenu.Separator jSeparator2;
    private javax.swing.JLabel lblDireccion;
    private javax.swing.JLabel lblEdad;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPatron;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTitulo1;
    private javax.swing.JMenu menuAyuda;
    private javax.swing.JMenuBar menuBar;
    private javax.swing.JMenu menuCatalogoEspecialidades;
    private javax.swing.JMenu menuCatalogoMedicos;
    private javax.swing.JMenu menuCatalogoPacientes;
    private javax.swing.JMenu menuCatalogos;
    private javax.swing.JMenu menuConsultas;
    private javax.swing.JMenu menuInventarios;
    private javax.swing.JMenuItem opcionMenuAcercaDe;
    private javax.swing.JMenuItem opcionMenuActualizarPaciente;
    private javax.swing.JMenuItem opcionMenuAgendarConsulta;
    private javax.swing.JMenuItem opcionMenuAgregarEquipo;
    private javax.swing.JMenuItem opcionMenuAgregarEspecialidad;
    private javax.swing.JMenuItem opcionMenuAgregarMedico;
    private javax.swing.JMenuItem opcionMenuAgregarPaciente;
    private javax.swing.JMenuItem opcionMenuBuscarPatrones;
    private javax.swing.JMenuItem opcionMenuCancelarConsulta;
    private javax.swing.JMenuItem opcionMenuConsultarEquipoId;
    private javax.swing.JMenuItem opcionMenuConsultarMedicoId;
    private javax.swing.JMenuItem opcionMenuConsultarPacienteId;
    private javax.swing.JMenuItem opcionMenuDesinventariarEquipo;
    private javax.swing.JMenuItem opcionMenuEliminarPaciente;
    private javax.swing.JMenuItem opcionMenuInventariarEquipo;
    private javax.swing.JMenuItem opcionMenuSalir;
    private javax.swing.JPanel panelFondo;
    private javax.swing.JTabbedPane pestanasDatos;
    private javax.swing.JScrollPane scrollConsultas;
    private javax.swing.JScrollPane scrollEquipos;
    private javax.swing.JScrollPane scrollMedicos;
    private javax.swing.JScrollPane scrollPacientes;
    private javax.swing.JTable tablaConsultas;
    private javax.swing.JTable tablaEquipos;
    private javax.swing.JTable tablaMedicos;
    private javax.swing.JTable tablaPacientes;
    private javax.swing.JTextField txtDireccionPaciente;
    private javax.swing.JTextField txtEdadPaciente;
    private javax.swing.JTextField txtFiltroPatron;
    private javax.swing.JTextField txtIdPaciente;
    private javax.swing.JTextField txtNombrePaciente;
    // End of variables declaration//GEN-END:variables
}
