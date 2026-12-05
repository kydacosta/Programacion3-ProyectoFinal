package entidades;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Consulta {

    private int id;
    private Paciente paciente;
    private Medico medico;
    private String fecha;
    private String estado;

    public Consulta() {
        this.estado = "PROGRAMADA";
    }

    public Consulta(int id, Paciente paciente, Medico medico, String fecha) {
        this.id = id;
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.estado = "PROGRAMADA";
    }

    public Consulta(int id, Paciente paciente, Medico medico, String fecha, String estado) {
        this.id = id;
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.estado = estado;
    }

    // Expresion regular para validar formato estricto dd/MM/yyyy (dias 01-31, meses 01-12, año 4 digitos)
    public static boolean validaFechaConsulta(String fecha) {
        if (fecha == null) {
            return false;
        }
        return fecha.matches("^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/\\d{4}$");
    }

    // Validacion de identificador entero estrictamente mayor a cero
    public static boolean validaIdConsulta(int id) {
        return id > 0;
    }

    // Uso de Pattern y Matcher para evaluar coincidencias de fecha contra el patron recibido
    public boolean buscarConsultasPorFecha(String patronFecha) {
        if (patronFecha == null || this.fecha == null) {
            return false;
        }
        Pattern pattern = Pattern.compile(patronFecha);
        Matcher matcher = pattern.matcher(this.fecha);
        return matcher.find();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Consulta #" + id + " | Fecha: " + fecha + " | Paciente: " + paciente.getNombre()
                + " | Médico: " + medico.getNombre() + " | Estado: " + estado;
    }
}