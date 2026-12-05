/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import entidades.EquipoMedico;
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
public class PersistenciaInventarios {

    private final Path rutaArchivo = Paths.get("datos", "inventarios.txt");

    public PersistenciaInventarios() {
        try {
            if (!Files.exists(rutaArchivo.getParent())) {
                Files.createDirectories(rutaArchivo.getParent());
            }
            if (!Files.exists(rutaArchivo)) {
                Files.createFile(rutaArchivo);
            }
        } catch (IOException e) {
            System.err.println("Error al inicializar archivo de inventarios: " + e.getMessage());
        }
    }

    public void agregarEquipoMedico(EquipoMedico equipo) throws IOException {
        if (obtenerEquipoPorId(equipo.getId()) != null) {
            throw new IOException("Ya existe un equipo médico con el ID " + equipo.getId());
        }
        String linea = equipo.getId() + ";" + equipo.getNombre() + ";" + equipo.getCantidad() + System.lineSeparator();
        Files.writeString(rutaArchivo, linea, StandardOpenOption.APPEND);
    }

    public EquipoMedico obtenerEquipoPorId(int id) throws IOException {
        for (EquipoMedico eq : listarEquiposMedicos()) {
            if (eq.getId() == id) {
                return eq;
            }
        }
        return null;
    }

    // Actualiza la cantidad disponible de un equipo y reescribe el archivo de inventario
    public void actualizarCantidadEquipo(int id, int nuevaCantidad) throws IOException {
        if (nuevaCantidad < 0) {
            throw new IOException("La cantidad en inventario no puede ser negativa.");
        }
        List<EquipoMedico> lista = listarEquiposMedicos();
        boolean encontrado = false;
        for (EquipoMedico eq : lista) {
            if (eq.getId() == id) {
                eq.setCantidad(nuevaCantidad);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            throw new IOException("No se encontró equipo médico con el ID " + id);
        }
        List<String> lineas = new ArrayList<>();
        for (EquipoMedico eq : lista) {
            lineas.add(eq.getId() + ";" + eq.getNombre() + ";" + eq.getCantidad());
        }
        Files.write(rutaArchivo, lineas, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }

    public List<EquipoMedico> listarEquiposMedicos() throws IOException {
        List<EquipoMedico> lista = new ArrayList<>();
        if (!Files.exists(rutaArchivo)) {
            return lista;
        }
        List<String> lineas = Files.readAllLines(rutaArchivo);
        for (String linea : lineas) {
            if (!linea.trim().isEmpty()) {
                String[] partes = linea.split(";");
                int id = Integer.parseInt(partes[0]);
                String nombre = partes[1];
                int cantidad = Integer.parseInt(partes[2]);
                lista.add(new EquipoMedico(id, nombre, cantidad));
            }
        }
        return lista;
    }
}
