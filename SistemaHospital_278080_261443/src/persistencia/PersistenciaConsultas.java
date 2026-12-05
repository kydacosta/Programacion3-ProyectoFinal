/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import entidades.Consulta;
import entidades.Medico;
import entidades.Paciente;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author anhedonico
 */
public class PersistenciaConsultas {

    private final Path rutaArchivo = Paths.get("datos", "consultas.txt");
    private final PersistenciaPacientes persistenciaPacientes;
    private final PersistenciaMedicos persistenciaMedicos;

    public PersistenciaConsultas(PersistenciaPacientes persistenciaPacientes, PersistenciaMedicos persistenciaMedicos) {
        this.persistenciaPacientes = persistenciaPacientes;
        this.persistenciaMedicos = persistenciaMedicos;
        try {
            if (!Files.exists(rutaArchivo.getParent())) {
                Files.createDirectories(rutaArchivo.getParent());
            }
            if (!Files.exists(rutaArchivo)) {
                Files.createFile(rutaArchivo);
            }
        } catch (IOException e) {
            System.err.println("Error al inicializar archivo de consultas: " + e.getMessage());
        }
    }

    public void programarConsulta(Consulta consulta) throws IOException {
        for (Consulta c : listarConsultas()) {
            if (c.getId() == consulta.getId()) {
                throw new IOException("Ya existe una consulta con el ID " + consulta.getId());
            }
        }
        String linea = consulta.getId() + ";" + consulta.getPaciente().getId() + ";"
                + consulta.getMedico().getId() + ";" + consulta.getFecha() + ";"
                + consulta.getEstado() + System.lineSeparator();
        Files.writeString(rutaArchivo, linea, StandardOpenOption.APPEND);
    }

    // Modifica el estado de la consulta a CANCELADA y persiste el cambio en disco
    public void cancelarConsulta(int id) throws IOException {
        List<Consulta> lista = listarConsultas();
        boolean encontrada = false;
        for (Consulta c : lista) {
            if (c.getId() == id) {
                c.setEstado("CANCELADA");
                encontrada = true;
                break;
            }
        }
        if (!encontrada) {
            throw new IOException("No se encontró ninguna consulta con el ID " + id);
        }
        List<String> lineas = new ArrayList<>();
        for (Consulta c : lista) {
            lineas.add(c.getId() + ";" + c.getPaciente().getId() + ";"
                    + c.getMedico().getId() + ";" + c.getFecha() + ";" + c.getEstado());
        }
        Files.write(rutaArchivo, lineas, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    public List<Consulta> listarConsultas() throws IOException {
        List<Consulta> lista = new ArrayList<>();
        if (!Files.exists(rutaArchivo)) {
            return lista;
        }
        List<String> lineas = Files.readAllLines(rutaArchivo);
        for (String linea : lineas) {
            if (!linea.trim().isEmpty()) {
                String[] partes = linea.split(";");
                int id = Integer.parseInt(partes[0]);
                int idPaciente = Integer.parseInt(partes[1]);
                int idMedico = Integer.parseInt(partes[2]);
                String fecha = partes[3];
                String estado = partes[4];

                Paciente paciente = persistenciaPacientes.obtenerPacientePorId(idPaciente);
                Medico medico = persistenciaMedicos.obtenerMedicoPorId(idMedico);
                if (paciente != null && medico != null) {
                    lista.add(new Consulta(id, paciente, medico, fecha, estado));
                }
            }
        }
        return lista;
    }
}
