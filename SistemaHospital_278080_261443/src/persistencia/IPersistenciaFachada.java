package persistencia;

import entidades.Consulta;
import entidades.EquipoMedico;
import entidades.Especialidad;
import entidades.Medico;
import entidades.Paciente;
import java.io.IOException;
import java.util.List;

public interface IPersistenciaFachada {

    void agregarPaciente(Paciente paciente) throws IOException;
    Paciente obtenerPacientePorId(int id) throws IOException;
    void actualizarPaciente(Paciente paciente) throws IOException;
    void eliminarPaciente(int id) throws IOException;
    List<Paciente> listarPacientes() throws IOException;
    List<Paciente> buscarPacientesPorNombre(String patron) throws IOException;

    void agregarMedico(Medico medico) throws IOException;
    Medico obtenerMedicoPorId(int id) throws IOException;
    List<Medico> listarMedicos() throws IOException;

    void agregarEspecialidad(Especialidad especialidad) throws IOException;
    Especialidad obtenerEspecialidadPorId(int id) throws IOException;
    List<Especialidad> listarEspecialidades() throws IOException;

    void agregarEquipoMedico(EquipoMedico equipo) throws IOException;
    EquipoMedico obtenerEquipoPorId(int id) throws IOException;
    void actualizarCantidadEquipo(int id, int cantidad) throws IOException;
    List<EquipoMedico> listarEquiposMedicos() throws IOException;

    void programarConsulta(Consulta consulta) throws IOException;
    void cancelarConsulta(int id) throws IOException;
    List<Consulta> listarConsultas() throws IOException;
    List<Consulta> buscarConsultasPorFecha(String patronFecha) throws IOException;
}