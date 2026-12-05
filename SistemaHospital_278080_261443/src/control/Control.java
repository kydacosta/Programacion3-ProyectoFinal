/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import entidades.Consulta;
import entidades.EquipoMedico;
import entidades.Especialidad;
import entidades.Medico;
import entidades.Paciente;
import interfazUsuario.ConstantesGUI;
import interfazUsuario.DigBusquedas;
import interfazUsuario.DigConsulta;
import interfazUsuario.DigEquipoMedico;
import interfazUsuario.DigMedico;
import interfazUsuario.DigPaciente;
import java.io.IOException;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import persistencia.IPersistenciaFachada;
import persistencia.PersistenciaFachada;

/**
 *
 * @author anhedonico
 */
public class Control {

    private final IPersistenciaFachada fachada;

    public Control() {
        this.fachada = new PersistenciaFachada();
    }

    // Solicita un entero positivo mediante JOptionPane con manejo de NumberFormatException
    private Integer solicitarIdPositivo(JFrame frame, String mensaje) {
        String entrada = JOptionPane.showInputDialog(frame, mensaje);
        if (entrada == null) {
            return null;
        }
        try {
            int id = Integer.parseInt(entrada.trim());
            if (id <= 0) {
                JOptionPane.showMessageDialog(frame, "El ID debe ser un número entero positivo mayor a 0.", "Dato inválido", JOptionPane.ERROR_MESSAGE);
                return null;
            }
            return id;
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Entrada inválida: debe ingresar un número entero.", "Dato inválido", JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    public void agregaPaciente(JFrame frame) {
        Integer id = solicitarIdPositivo(frame, "Ingrese el ID del nuevo paciente:");
        if (id == null) {
            return;
        }
        try {
            if (fachada.obtenerPacientePorId(id) != null) {
                JOptionPane.showMessageDialog(frame, "Ya existe un paciente registrado con el ID " + id, "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            Paciente paciente = new Paciente();
            paciente.setId(id);
            StringBuffer respuesta = new StringBuffer();
            new DigPaciente(frame, "Agregar Paciente", true, paciente, ConstantesGUI.AGREGAR, respuesta);

            if (respuesta.toString().equals(ConstantesGUI.ACEPTAR)) {
                fachada.agregarPaciente(paciente);
                JOptionPane.showMessageDialog(frame, "Paciente agregado correctamente:\n" + paciente, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error de archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void actualizaPaciente(JFrame frame) {
        Integer id = solicitarIdPositivo(frame, "Ingrese el ID del paciente a actualizar:");
        if (id == null) {
            return;
        }
        try {
            Paciente paciente = fachada.obtenerPacientePorId(id);
            if (paciente == null) {
                JOptionPane.showMessageDialog(frame, "No existe ningún paciente con el ID " + id, "No encontrado", JOptionPane.WARNING_MESSAGE);
                return;
            }
            StringBuffer respuesta = new StringBuffer();
            new DigPaciente(frame, "Actualizar Paciente", true, paciente, ConstantesGUI.ACTUALIZAR, respuesta);

            if (respuesta.toString().equals(ConstantesGUI.ACEPTAR)) {
                fachada.actualizarPaciente(paciente);
                JOptionPane.showMessageDialog(frame, "Paciente actualizado correctamente:\n" + paciente, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error de archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void eliminaPaciente(JFrame frame) {
        Integer id = solicitarIdPositivo(frame, "Ingrese el ID del paciente a eliminar:");
        if (id == null) {
            return;
        }
        try {
            Paciente paciente = fachada.obtenerPacientePorId(id);
            if (paciente == null) {
                JOptionPane.showMessageDialog(frame, "No existe ningún paciente con el ID " + id, "No encontrado", JOptionPane.WARNING_MESSAGE);
                return;
            }
            StringBuffer respuesta = new StringBuffer();
            new DigPaciente(frame, "Eliminar Paciente", true, paciente, ConstantesGUI.ELIMINAR, respuesta);

            if (respuesta.toString().equals(ConstantesGUI.ACEPTAR)) {
                fachada.eliminarPaciente(id);
                JOptionPane.showMessageDialog(frame, "Paciente eliminado del sistema.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error de archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void consultaPacientePorId(JFrame frame) {
        Integer id = solicitarIdPositivo(frame, "Ingrese el ID del paciente a consultar:");
        if (id == null) {
            return;
        }
        try {
            Paciente paciente = fachada.obtenerPacientePorId(id);
            if (paciente == null) {
                JOptionPane.showMessageDialog(frame, "No se encontró el paciente con ID " + id, "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, paciente.toString(), "Información del Paciente", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error de archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void agregaEspecialidad(JFrame frame) {
        Integer id = solicitarIdPositivo(frame, "Ingrese el ID de la nueva especialidad:");
        if (id == null) {
            return;
        }
        String nombre = JOptionPane.showInputDialog(frame, "Ingrese el nombre de la especialidad:");
        if (nombre == null) {
            return;
        }
        if (!Medico.validaEspecialidad(nombre.trim())) {
            JOptionPane.showMessageDialog(frame, "Nombre inválido: solo letras y espacios (máximo 30 caracteres).", "Error de validación", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            fachada.agregarEspecialidad(new Especialidad(id, nombre.trim()));
            JOptionPane.showMessageDialog(frame, "Especialidad registrada correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error al guardar especialidad: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void agregaMedico(JFrame frame) {
        Integer id = solicitarIdPositivo(frame, "Ingrese el ID del nuevo médico:");
        if (id == null) {
            return;
        }
        try {
            if (fachada.obtenerMedicoPorId(id) != null) {
                JOptionPane.showMessageDialog(frame, "Ya existe un médico con el ID " + id, "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            List<Especialidad> especialidades = fachada.listarEspecialidades();
            Medico medico = new Medico();
            medico.setId(id);
            StringBuffer respuesta = new StringBuffer();
            new DigMedico(frame, "Agregar Médico", true, medico, especialidades, respuesta);

            if (respuesta.toString().equals(ConstantesGUI.ACEPTAR)) {
                fachada.agregarMedico(medico);
                JOptionPane.showMessageDialog(frame, "Médico registrado correctamente:\n" + medico, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error de archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void consultaMedicoPorId(JFrame frame) {
        Integer id = solicitarIdPositivo(frame, "Ingrese el ID del médico a consultar:");
        if (id == null) {
            return;
        }
        try {
            Medico medico = fachada.obtenerMedicoPorId(id);
            if (medico == null) {
                JOptionPane.showMessageDialog(frame, "No se encontró médico con ID " + id, "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, medico.toString(), "Información del Médico", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error de archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void agregaEquipoMedico(JFrame frame) {
        Integer id = solicitarIdPositivo(frame, "Ingrese el ID del nuevo equipo médico:");
        if (id == null) {
            return;
        }
        try {
            if (fachada.obtenerEquipoPorId(id) != null) {
                JOptionPane.showMessageDialog(frame, "Ya existe un equipo con el ID " + id, "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            EquipoMedico equipo = new EquipoMedico();
            equipo.setId(id);
            StringBuffer respuesta = new StringBuffer();
            new DigEquipoMedico(frame, "Registrar Equipo Médico", true, equipo, ConstantesGUI.AGREGAR, respuesta);

            if (respuesta.toString().equals(ConstantesGUI.ACEPTAR)) {
                fachada.agregarEquipoMedico(equipo);
                JOptionPane.showMessageDialog(frame, "Equipo médico registrado:\n" + equipo, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error de archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void inventariaEquipo(JFrame frame) {
        Integer id = solicitarIdPositivo(frame, "Ingrese el ID del equipo a inventariar:");
        if (id == null) {
            return;
        }
        try {
            EquipoMedico equipo = fachada.obtenerEquipoPorId(id);
            if (equipo == null) {
                JOptionPane.showMessageDialog(frame, "No existe equipo médico con ID " + id, "No encontrado", JOptionPane.WARNING_MESSAGE);
                return;
            }
            StringBuffer respuesta = new StringBuffer();
            DigEquipoMedico dialogo = new DigEquipoMedico(frame, "Inventariar Equipo", true, equipo, ConstantesGUI.INVENTARIAR, respuesta);

            if (respuesta.toString().equals(ConstantesGUI.ACEPTAR)) {
                int nuevoStock = equipo.getCantidad() + dialogo.getCantidadAjuste();
                fachada.actualizarCantidadEquipo(id, nuevoStock);
                JOptionPane.showMessageDialog(frame, "Stock actualizado. Nueva cantidad: " + nuevoStock, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error de archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void desinventariaEquipo(JFrame frame) {
        Integer id = solicitarIdPositivo(frame, "Ingrese el ID del equipo a desinventariar:");
        if (id == null) {
            return;
        }
        try {
            EquipoMedico equipo = fachada.obtenerEquipoPorId(id);
            if (equipo == null) {
                JOptionPane.showMessageDialog(frame, "No existe equipo médico con ID " + id, "No encontrado", JOptionPane.WARNING_MESSAGE);
                return;
            }
            StringBuffer respuesta = new StringBuffer();
            DigEquipoMedico dialogo = new DigEquipoMedico(frame, "Desinventariar Equipo", true, equipo, ConstantesGUI.DESINVENTARIAR, respuesta);

            if (respuesta.toString().equals(ConstantesGUI.ACEPTAR)) {
                int nuevoStock = equipo.getCantidad() - dialogo.getCantidadAjuste();
                fachada.actualizarCantidadEquipo(id, nuevoStock);
                JOptionPane.showMessageDialog(frame, "Stock actualizado. Nueva cantidad: " + nuevoStock, "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error de archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void consultaEquipoPorId(JFrame frame) {
        Integer id = solicitarIdPositivo(frame, "Ingrese el ID del equipo médico:");
        if (id == null) {
            return;
        }
        try {
            EquipoMedico equipo = fachada.obtenerEquipoPorId(id);
            if (equipo == null) {
                JOptionPane.showMessageDialog(frame, "No se encontró equipo con ID " + id, "Sin resultados", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(frame, equipo.toString(), "Detalle de Equipo Médico", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error de archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void agendaConsulta(JFrame frame) {
        Integer idConsulta = solicitarIdPositivo(frame, "Ingrese el ID para la nueva consulta:");
        if (idConsulta == null) {
            return;
        }
        Integer idPaciente = solicitarIdPositivo(frame, "Ingrese el ID del paciente:");
        if (idPaciente == null) {
            return;
        }
        Integer idMedico = solicitarIdPositivo(frame, "Ingrese el ID del médico:");
        if (idMedico == null) {
            return;
        }
        try {
            Paciente paciente = fachada.obtenerPacientePorId(idPaciente);
            if (paciente == null) {
                JOptionPane.showMessageDialog(frame, "El paciente con ID " + idPaciente + " no existe.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            Medico medico = fachada.obtenerMedicoPorId(idMedico);
            if (medico == null) {
                JOptionPane.showMessageDialog(frame, "El médico con ID " + idMedico + " no existe.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Consulta consulta = new Consulta();
            consulta.setId(idConsulta);
            StringBuffer respuesta = new StringBuffer();
            new DigConsulta(frame, "Agendar Consulta Médica", true, consulta, paciente, medico, respuesta);

            if (respuesta.toString().equals(ConstantesGUI.ACEPTAR)) {
                fachada.programarConsulta(consulta);
                JOptionPane.showMessageDialog(frame, "Consulta agendada con éxito:\n" + consulta, "Confirmación", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error al agendar consulta: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void cancelaConsulta(JFrame frame) {
        Integer idConsulta = solicitarIdPositivo(frame, "Ingrese el ID de la consulta a cancelar:");
        if (idConsulta == null) {
            return;
        }
        try {
            Consulta encontrada = null;
            for (Consulta c : fachada.listarConsultas()) {
                if (c.getId() == idConsulta) {
                    encontrada = c;
                    break;
                }
            }
            if (encontrada == null) {
                JOptionPane.showMessageDialog(frame, "No existe ninguna consulta con el ID " + idConsulta, "No encontrada", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int conf = JOptionPane.showConfirmDialog(frame, "¿Desea cancelar la siguiente consulta?\n" + encontrada, "Confirmar cancelación", JOptionPane.YES_NO_OPTION);
            if (conf == JOptionPane.YES_OPTION) {
                fachada.cancelarConsulta(idConsulta);
                JOptionPane.showMessageDialog(frame, "Consulta #" + idConsulta + " marcada como CANCELADA.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error al cancelar consulta: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void abreBusquedas(JFrame frame) {
        new DigBusquedas(frame, fachada, 0);
    }
}
