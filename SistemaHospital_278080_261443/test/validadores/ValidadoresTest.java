/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package validadores;

import entidades.Consulta;
import entidades.EquipoMedico;
import entidades.Medico;
import entidades.Paciente;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author anhedonico
 */
public class ValidadoresTest {

    // Prueba de casos validos e invalidos para nombre de paciente
    @Test
    public void testValidaNombrePaciente() {
        assertTrue(Paciente.validaNombrePaciente("María López"));
        assertFalse(Paciente.validaNombrePaciente("María123"));
        assertFalse(Paciente.validaNombrePaciente(""));
    }

    // Prueba de rango permitido de edad entre 0 y 120 años
    @Test
    public void testValidaEdad() {
        assertTrue(Paciente.validaEdad(25));
        assertTrue(Paciente.validaEdad(0));
        assertFalse(Paciente.validaEdad(-5));
        assertFalse(Paciente.validaEdad(130));
    }

    // Prueba de caracteres permitidos en direccion
    @Test
    public void testValidaDireccion() {
        assertTrue(Paciente.validaDireccion("Calle 123, Colonia Centro"));
        assertFalse(Paciente.validaDireccion("@#$%"));
    }

    // Prueba de nombre y especialidad del medico
    @Test
    public void testValidaMedico() {
        assertTrue(Medico.validaNombreMedico("Dr. Juan Pérez"));
        assertFalse(Medico.validaNombreMedico("Dr123"));
        assertTrue(Medico.validaEspecialidad("Cardiología"));
        assertFalse(Medico.validaEspecialidad("Cardio123"));
    }

    // Prueba de nombre alfanumerico y cantidad entera positiva de equipo medico
    @Test
    public void testValidaEquipoMedico() {
        assertTrue(EquipoMedico.validaNombreEquipo("Electrocardiograma"));
        assertFalse(EquipoMedico.validaNombreEquipo("ECG!!!"));
        assertTrue(EquipoMedico.validaCantidadEquipo(5));
        assertFalse(EquipoMedico.validaCantidadEquipo(-1));
    }

    // Prueba de formato estricto dd/MM/yyyy e ID positivo de consulta
    @Test
    public void testValidaConsulta() {
        assertTrue(Consulta.validaFechaConsulta("07/01/2025"));
        assertFalse(Consulta.validaFechaConsulta("2025-01-07"));
        assertTrue(Consulta.validaIdConsulta(100));
        assertFalse(Consulta.validaIdConsulta(-10));
    }

    // Prueba de busqueda por patrones en Paciente y Consulta
    @Test
    public void testBusquedasPorPatron() {
        Paciente p = new Paciente(1, "María López", 30, "Centro");
        assertTrue(p.buscarPorNombre("María"));
        assertFalse(p.buscarPorNombre("Carlos"));

        Medico m = new Medico(1, "Dr. Juan Pérez", null);
        Consulta c = new Consulta(10, p, m, "07/01/2025");
        assertTrue(c.buscarConsultasPorFecha("07/01/2025"));
        assertTrue(c.buscarConsultasPorFecha("/01/2025"));
        assertFalse(c.buscarConsultasPorFecha("15/08/2025"));
    }
}
