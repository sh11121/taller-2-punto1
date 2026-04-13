/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package modelo;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class CompetidorTest {

    private Competidor competidor;

    @Before
    public void setUp() {
        competidor = new Competidor("Carlos", 25, "Colombia", 5, 1.75, 68.0);
    }

    @Test
    public void testGetNombre() {
        assertEquals("Carlos", competidor.getNombre());
    }

    @Test
    public void testGetEdad() {
        assertEquals(25, competidor.getEdad());
    }

    @Test
    public void testGetPuntos() {
        assertEquals(0, competidor.getPuntos());
    }

    @Test
    public void testActualizarRanking() {
        competidor.actualizarRanking(50);
        assertEquals(50, competidor.getPuntos());
    }

    @Test
    public void testCalcularRendimientoSinParametros() {
        String resultado = competidor.calcularRendimiento();
        assertNotNull(resultado);
        assertTrue(resultado.contains("Carlos"));
    }

    @Test
    public void testCalcularRendimientoConParametros() {
        String resultado = competidor.calcularRendimiento(4, 200.0);
        assertNotNull(resultado);
        assertTrue(resultado.contains("4"));
    }

    @Test
    public void testToString() {
        String resultado = competidor.toString();
        assertTrue(resultado.contains("Carlos"));
        assertTrue(resultado.contains("Colombia"));
    }
}