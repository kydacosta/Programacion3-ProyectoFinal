/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import entidades.Consulta;
import entidades.EquipoMedico;
import entidades.Especialidad;
import entidades.Medico;
import entidades.Paciente;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author anhedonico
 */
public class PersistenciaFachada implements IPersistenciaFachada {

    private final PersistenciaPacientes persistenciaPacientes;
    private final PersistenciaMedicos persistenciaMedicos;
    private final PersistenciaEspecialidades persistenciaEspecialidades;
    private final PersistenciaInventarios persistenciaInventarios;
    private final PersistenciaConsultas persistenciaConsultas;

    public PersistenciaFachada() {
        this.persistenciaEspecialidades = new PersistenciaEspecialidades();
        this.persistenciaPacientes = new PersistenciaPacientes();
        this.persistenciaMedicos = new PersistenciaMedicos(persistenciaEspecialidades);
        this.persistenciaInventarios = new PersistenciaInventarios();
        this.persistenciaConsultas = new PersistenciaConsultas(persistenciaPacientes, persistenciaMedicos);
    }

    @Override
    public void agregarPaciente(Paciente paciente) throws IOException {
        persistenciaPacientes.agregarPaciente(paciente);
    }

    @Override
    public Paciente obtenerPacientePorId(int id) throws IOException {
        return persistenciaPacientes.obtenerPacientePorId(id);
    }

    @Override
    public void actualizarPaciente(Paciente paciente) throws IOException {
        persistenciaPacientes.actualizarPaciente(paciente);
    }

    @Override
    public void eliminarPaciente(int id) throws IOException {
        persistenciaPacientes.eliminarPaciente(id);
    }

    @Override
    public List<Paciente> listarPacientes() throws IOException {
        return persistenciaPacientes.listarPacientes();
    }

    // Ciclo for-each que aplica el filtro regex buscarPorNombre sobre los pacientes persistidos
    @Override
    public List<Paciente> buscarPacientesPorNombre(String patron) throws IOException {
        List<Paciente> resultados = new ArrayList<>();
        for (Paciente p : persistenciaPacientes.listarPacientes()) {
            if (p.buscarPorNombre(patron)) {
                resultados.add(p);
            }
        }
        return resultados;
    }

    @Override
    public void agregarMedico(Medico medico) throws IOException {
        persistenciaMedicos.agregarMedico(medico);
    }

    @Override
    public Medico obtenerMedicoPorId(int id) throws IOException {
        return persistenciaMedicos.obtenerMedicoPorId(id);
    }

    @Override
    public List<Medico> listarMedicos() throws IOException {
        return persistenciaMedicos.listarMedicos();
    }

    @Override
    public void agregarEspecialidad(Especialidad especialidad) throws IOException {
        persistenciaEspecialidades.agregarEspecialidad(especialidad);
    }

    @Override
    public Especialidad obtenerEspecialidadPorId(int id) throws IOException {
        return persistenciaEspecialidades.obtenerEspecialidadPorId(id);
    }

    @Override
    public List<Especialidad> listarEspecialidades() throws IOException {
        return persistenciaEspecialidades.listarEspecialidades();
    }

    @Override
    public void agregarEquipoMedico(EquipoMedico equipo) throws IOException {
        persistenciaInventarios.agregarEquipoMedico(equipo);
    }

    @Override
    public EquipoMedico obtenerEquipoPorId(int id) throws IOException {
        return persistenciaInventarios.obtenerEquipoPorId(id);
    }

    @Override
    public void actualizarCantidadEquipo(int id, int cantidad) throws IOException {
        persistenciaInventarios.actualizarCantidadEquipo(id, cantidad);
    }

    @Override
    public List<EquipoMedico> listarEquiposMedicos() throws IOException {
        return persistenciaInventarios.listarEquiposMedicos();
    }

    @Override
    public void programarConsulta(Consulta consulta) throws IOException {
        persistenciaConsultas.programarConsulta(consulta);
    }

    @Override
    public void cancelarConsulta(int id) throws IOException {
        persistenciaConsultas.cancelarConsulta(id);
    }

    @Override
    public List<Consulta> listarConsultas() throws IOException {
        return persistenciaConsultas.listarConsultas();
    }

    // Ciclo for-each que filtra consultas mediante el metodo buscarConsultasPorFecha
    @Override
    public List<Consulta> buscarConsultasPorFecha(String patronFecha) throws IOException {
        List<Consulta> resultados = new ArrayList<>();
        for (Consulta c : persistenciaConsultas.listarConsultas()) {
            if (c.buscarConsultasPorFecha(patronFecha)) {
                resultados.add(c);
            }
        }
        return resultados;
    }
}
