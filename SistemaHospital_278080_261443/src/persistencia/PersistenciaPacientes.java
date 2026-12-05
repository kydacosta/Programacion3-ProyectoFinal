/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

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
public class PersistenciaPacientes {

    private final Path rutaArchivo = Paths.get("datos", "pacientes.txt");

    public PersistenciaPacientes() {
        try {
            if (!Files.exists(rutaArchivo.getParent())) {
                Files.createDirectories(rutaArchivo.getParent());
            }
            if (!Files.exists(rutaArchivo)) {
                Files.createFile(rutaArchivo);
            }
        } catch (IOException e) {
            System.err.println("Error al inicializar archivo de pacientes: " + e.getMessage());
        }
    }

    // Valida duplicado de ID y escribe la nueva linea en disco usando Java NIO
    public void agregarPaciente(Paciente paciente) throws IOException {
        if (obtenerPacientePorId(paciente.getId()) != null) {
            throw new IOException("Ya existe un paciente registrado con el ID " + paciente.getId());
        }
        String linea = paciente.getId() + ";" + paciente.getNombre() + ";"
                + paciente.getEdad() + ";" + paciente.getDireccion() + System.lineSeparator();
        Files.writeString(rutaArchivo, linea, StandardOpenOption.APPEND);
    }

    public Paciente obtenerPacientePorId(int id) throws IOException {
        for (Paciente p : listarPacientes()) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // Ciclo for indexado para reemplazar el registro en memoria y reescribir el archivo completo
    public void actualizarPaciente(Paciente pacienteActualizado) throws IOException {
        List<Paciente> lista = listarPacientes();
        boolean encontrado = false;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getId() == pacienteActualizado.getId()) {
                lista.set(i, pacienteActualizado);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            throw new IOException("No se encontró el paciente con ID " + pacienteActualizado.getId());
        }
        guardarListaCompleta(lista);
    }

    // Recorre la lista filtrando el ID a eliminar y persiste los registros restantes
    public void eliminarPaciente(int id) throws IOException {
        List<Paciente> lista = listarPacientes();
        List<Paciente> nuevaLista = new ArrayList<>();
        boolean eliminado = false;
        for (Paciente p : lista) {
            if (p.getId() == id) {
                eliminado = true;
            } else {
                nuevaLista.add(p);
            }
        }
        if (!eliminado) {
            throw new IOException("No se encontró el paciente con ID " + id);
        }
        guardarListaCompleta(nuevaLista);
    }

    public List<Paciente> listarPacientes() throws IOException {
        List<Paciente> lista = new ArrayList<>();
        if (!Files.exists(rutaArchivo)) {
            return lista;
        }
        List<String> lineas = Files.readAllLines(rutaArchivo);
        for (String linea : lineas) {
            if (!linea.trim().isEmpty()) {
                String[] partes = linea.split(";");
                int id = Integer.parseInt(partes[0]);
                String nombre = partes[1];
                int edad = Integer.parseInt(partes[2]);
                String direccion = partes[3];
                lista.add(new Paciente(id, nombre, edad, direccion));
            }
        }
        return lista;
    }

    // Uso de Files.write con TRUNCATE_EXISTING para sobrescribir el archivo tras editar o eliminar
    private void guardarListaCompleta(List<Paciente> lista) throws IOException {
        List<String> lineas = new ArrayList<>();
        for (Paciente p : lista) {
            lineas.add(p.getId() + ";" + p.getNombre() + ";" + p.getEdad() + ";" + p.getDireccion());
        }
        Files.write(rutaArchivo, lineas, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
}
