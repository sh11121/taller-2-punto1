/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package modelo;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class CompetidorVelocidadTest {

    private CompetidorVelocidad cv;

    @Before
    public void setUp() {
        cv = new CompetidorVelocidad("Pedro", 22, "Mexico", 3, 1.70, 65.0, "Sprint", 80.0, 5);
    }

    @Test
    public void testGetEspecialidad() {
        assertEquals("Sprint", cv.getEspecialidad());
    }

    @Test
    public void testGetVelocidadMaxima() {
        assertEquals(80.0, cv.getVelocidadMaxima(), 0.01);
    }

    @Test
    public void testGetNumeroCarreras() {
        assertEquals(5, cv.getNumeroCarreras());
    }

    @Test
    public void testToStringContieneSuper() {
        String resultado = cv.toString();
        assertTrue(resultado.contains("Pedro"));
        assertTrue(resultado.contains("Sprint"));
        assertTrue(resultado.contains("80.0"));
    }

    @Test
    public void testCalcularRendimientoSinParametros() {
        String resultado = cv.calcularRendimiento();
        assertTrue(resultado.contains("Pedro"));
        assertTrue(resultado.contains("80.0"));
    }

    @Test
    public void testCalcularRendimientoConParametros() {
        String resultado = cv.calcularRendimiento(3, 150.0);
        assertNotNull(resultado);
        assertTrue(resultado.contains("Etapa"));
    }
}