package entidades;

public class EquipoMedico {

    private int id;
    private String nombre;
    private int cantidad;

    public EquipoMedico() {
    }

    public EquipoMedico(int id, String nombre, int cantidad) {
        this.id = id;
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    // Expresion regular alfanumerica con espacios, sin simbolos especiales, maximo 30 caracteres
    public static boolean validaNombreEquipo(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        return nombre.matches("^[a-zA-Z0-9áéíóúÁÉÍÓÚñÑ\\s]{1,30}$");
    }

    // Condicional que valida entero positivo mayor a cero para cantidad de inventario
    public static boolean validaCantidadEquipo(int cantidad) {
        return cantidad > 0;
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

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Equipo: " + nombre + " | Stock: " + cantidad;
    }
}