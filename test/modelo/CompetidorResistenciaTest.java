package modelo;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class CompetidorResistenciaTest {

    private CompetidorResistencia cr;

    @Before
    public void setUp() {
        cr = new CompetidorResistencia("Luis", 30, "Argentina", 7, 1.80, 72.0, 3000, 90, "Elite");
    }

    @Test
    public void testGetDistanciaRecorrida() {
        assertEquals(3000, cr.getDistanciaRecorrida());
    }

    @Test
    public void testGetTiempoEntrenamiento() {
        assertEquals(90, cr.getTiempoEntrenamiento());
    }

    @Test
    public void testGetCategoria() {
        assertEquals("Elite", cr.getCategoria());
    }

    @Test
    public void testToStringContieneSuper() {
        String resultado = cr.toString();
        assertTrue(resultado.contains("Luis"));
        assertTrue(resultado.contains("Elite"));
        assertTrue(resultado.contains("3000"));
    }

    @Test
    public void testCalcularRendimientoSinParametros() {
        String resultado = cr.calcularRendimiento();
        assertTrue(resultado.contains("Luis"));
        assertTrue(resultado.contains("3000"));
    }

    @Test
    public void testCalcularRendimientoConParametros() {
        String resultado = cr.calcularRendimiento(4, 60);
        assertTrue(resultado.contains("Total entrenado: 240 minutos"));
    }
}