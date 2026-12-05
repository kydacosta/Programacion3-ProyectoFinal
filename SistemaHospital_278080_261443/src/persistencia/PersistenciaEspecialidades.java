/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import entidades.Especialidad;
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
public class PersistenciaEspecialidades {

    private final Path rutaArchivo = Paths.get("datos", "especialidades.txt");

    // Constructor que crea el directorio y archivo si no existen, cargando especialidades base
    public PersistenciaEspecialidades() {
        try {
            if (!Files.exists(rutaArchivo.getParent())) {
                Files.createDirectories(rutaArchivo.getParent());
            }
            if (!Files.exists(rutaArchivo)) {
                Files.createFile(rutaArchivo);
                agregarEspecialidad(new Especialidad(1, "Medicina General"));
                agregarEspecialidad(new Especialidad(2, "Cardiología"));
                agregarEspecialidad(new Especialidad(3, "Pediatría"));
            }
        } catch (IOException e) {
            System.err.println("Error al inicializar archivo de especialidades: " + e.getMessage());
        }
    }

    // Uso de Files.writeString con APPEND para agregar un registro al final del archivo
    public void agregarEspecialidad(Especialidad especialidad) throws IOException {
        if (obtenerEspecialidadPorId(especialidad.getId()) != null) {
            throw new IOException("Ya existe una especialidad con el ID " + especialidad.getId());
        }
        String linea = especialidad.getId() + ";" + especialidad.getNombre() + System.lineSeparator();
        Files.writeString(rutaArchivo, linea, StandardOpenOption.APPEND);
    }

    // Ciclo for-each sobre la lista leida del archivo para localizar por identificador
    public Especialidad obtenerEspecialidadPorId(int id) throws IOException {
        for (Especialidad esp : listarEspecialidades()) {
            if (esp.getId() == id) {
                return esp;
            }
        }
        return null;
    }

    // Lectura de todas las lineas con Files.readAllLines y separacion por delimitador
    public List<Especialidad> listarEspecialidades() throws IOException {
        List<Especialidad> lista = new ArrayList<>();
        if (!Files.exists(rutaArchivo)) {
            return lista;
        }
        List<String> lineas = Files.readAllLines(rutaArchivo);
        for (String linea : lineas) {
            if (!linea.trim().isEmpty()) {
                String[] partes = linea.split(";");
                int id = Integer.parseInt(partes[0]);
                String nombre = partes[1];
                lista.add(new Especialidad(id, nombre));
            }
        }
        return lista;
    }
}
