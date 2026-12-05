package entidades;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Paciente {

    private int id;
    private String nombre;
    private int edad;
    private String direccion;

    public Paciente() {
    }

    public Paciente(int id, String nombre, int edad, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.direccion = direccion;
    }

    // Expresion regular que permite solo letras (incluyendo acentos y ñ) y espacios, maximo 50 caracteres
    public static boolean validaNombrePaciente(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        return nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]{1,50}$");
    }

    // Estructura condicional if para verificar el rango numerico entero entre 0 y 120
    public static boolean validaEdad(int edad) {
        return edad >= 0 && edad <= 120;
    }

    // Expresion regular que acepta letras, digitos, espacios, comas, puntos y guiones
    public static boolean validaDireccion(String direccion) {
        if (direccion == null || direccion.trim().isEmpty()) {
            return false;
        }
        return direccion.matches("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s.,#-]{1,100}$");
    }

    // Uso de Pattern y Matcher con CASE_INSENSITIVE para buscar coincidencias parciales o regex en el nombre
    public boolean buscarPorNombre(String patron) {
        if (patron == null || this.nombre == null) {
            return false;
        }
        Pattern pattern = Pattern.compile(patron, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(this.nombre);
        return matcher.find();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Edad: " + edad + " | Dirección: " + direccion;
    }
}