package modelo;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class EquipoTest {

    private Equipo equipo;

    @Before
    public void setUp() {
        equipo = new Equipo("Team Colombia", "Colombia");
    }

    @Test
    public void testGetNombre() {
        assertEquals("Team Colombia", equipo.getNombre());
    }

    @Test
    public void testGetPais() {
        assertEquals("Colombia", equipo.getPais());
    }

    @Test
    public void testAgregarCompetidor() {
        Competidor c = new Competidor("Ana", 24, "Colombia", 2, 1.65, 55.0);
        equipo.agregarCompetidor(c);
        assertEquals(1, equipo.getCompetidores().size());
    }

    @Test
    public void testObtenerDatosEquipo() {
        Competidor c = new Competidor("Ana", 24, "Colombia", 2, 1.65, 55.0);
        equipo.agregarCompetidor(c);
        String datos = equipo.obtenerDatosEquipo();
        assertTrue(datos.contains("Team Colombia"));
        assertTrue(datos.contains("Ana"));
    }
}