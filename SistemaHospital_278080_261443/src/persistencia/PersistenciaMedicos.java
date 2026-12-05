/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import entidades.Especialidad;
import entidades.Medico;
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
public class PersistenciaMedicos {

    private final Path rutaArchivo = Paths.get("datos", "medicos.txt");
    private final PersistenciaEspecialidades persistenciaEspecialidades;

    public PersistenciaMedicos(PersistenciaEspecialidades persistenciaEspecialidades) {
        this.persistenciaEspecialidades = persistenciaEspecialidades;
        try {
            if (!Files.exists(rutaArchivo.getParent())) {
                Files.createDirectories(rutaArchivo.getParent());
            }
            if (!Files.exists(rutaArchivo)) {
                Files.createFile(rutaArchivo);
            }
        } catch (IOException e) {
            System.err.println("Error al inicializar archivo de médicos: " + e.getMessage());
        }
    }

    // Almacena el ID de especialidad como clave foranea dentro del archivo de medicos
    public void agregarMedico(Medico medico) throws IOException {
        if (obtenerMedicoPorId(medico.getId()) != null) {
            throw new IOException("Ya existe un médico registrado con el ID " + medico.getId());
        }
        int idEsp = (medico.getEspecialidad() != null) ? medico.getEspecialidad().getId() : 0;
        String linea = medico.getId() + ";" + medico.getNombre() + ";" + idEsp + System.lineSeparator();
        Files.writeString(rutaArchivo, linea, StandardOpenOption.APPEND);
    }

    public Medico obtenerMedicoPorId(int id) throws IOException {
        for (Medico m : listarMedicos()) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    // Reconstruye cada objeto Medico vinculando su Especialidad correspondiente desde archivo
    public List<Medico> listarMedicos() throws IOException {
        List<Medico> lista = new ArrayList<>();
        if (!Files.exists(rutaArchivo)) {
            return lista;
        }
        List<String> lineas = Files.readAllLines(rutaArchivo);
        for (String linea : lineas) {
            if (!linea.trim().isEmpty()) {
                String[] partes = linea.split(";");
                int id = Integer.parseInt(partes[0]);
                String nombre = partes[1];
                int idEsp = Integer.parseInt(partes[2]);
                Especialidad esp = persistenciaEspecialidades.obtenerEspecialidadPorId(idEsp);
                lista.add(new Medico(id, nombre, esp));
            }
        }
        return lista;
    }
}
