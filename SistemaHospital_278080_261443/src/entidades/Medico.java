package entidades;

public class Medico {

    private int id;
    private String nombre;
    private Especialidad especialidad;

    public Medico() {
    }

    public Medico(int id, String nombre, Especialidad especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    // Expresion regular para letras, puntos (ej. Dr.) y espacios con longitud maxima de 50
    public static boolean validaNombreMedico(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        return nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ.\\s]{1,50}$");
    }

    // Expresion regular que restringe la especialidad a letras y espacios hasta 30 caracteres
    public static boolean validaEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            return false;
        }
        return especialidad.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]{1,30}$");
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

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        String nomEsp = (especialidad != null) ? especialidad.getNombre() : "Sin especialidad";
        return "ID: " + id + " | Nombre: " + nombre + " | Especialidad: " + nomEsp;
    }
}