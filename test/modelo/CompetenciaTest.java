package modelo;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class CompetenciaTest {

    private Competencia competencia;

    @Before
    public void setUp() {
        competencia = new Competencia("Mundial Cali 2024");
    }

    @Test
    public void testGetNombreEvento() {
        assertEquals("Mundial Cali 2024", competencia.getNombreEvento());
    }

    @Test
    public void testAgregarEquipo() {
        Equipo e = new Equipo("Team Colombia", "Colombia");
        competencia.agregarEquipo(e);
        assertEquals(1, competencia.getEquipos().size());
    }

    @Test
    public void testGenerarReporte() {
        Equipo e = new Equipo("Team Colombia", "Colombia");
        competencia.agregarEquipo(e);
        String reporte = competencia.generarReporte();
        assertTrue(reporte.contains("Mundial Cali 2024"));
        assertTrue(reporte.contains("Team Colombia"));
    }
}