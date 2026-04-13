package modelo;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

public class IntegracionCiclismoTest {

    private Competencia competencia;
    private Equipo equipo1;
    private Equipo equipo2;
    private CompetidorVelocidad cv1;
    private CompetidorResistencia cr1;
    private CompetidorVelocidad cv2;
    private CompetidorResistencia cr2;

    @Before
    public void setUp() {
        // Crear competencia
        competencia = new Competencia("Mundial de Ciclismo Cali 2024");

        // Crear equipos
        equipo1 = new Equipo("Team Colombia", "Colombia");
        equipo2 = new Equipo("Team Francia", "Francia");

        // Crear competidores
        cv1 = new CompetidorVelocidad("Carlos", 25, "Colombia", 5, 1.75, 68.0, "Sprint", 75.5, 10);
        cr1 = new CompetidorResistencia("Andres", 28, "Colombia", 8, 1.80, 72.0, 3000, 120, "Elite");
        cv2 = new CompetidorVelocidad("Pierre", 23, "Francia", 3, 1.78, 70.0, "Keirin", 82.3, 15);
        cr2 = new CompetidorResistencia("Jean", 30, "Francia", 2, 1.82, 74.0, 4500, 150, "Elite");

        // Agregar competidores a equipos
        equipo1.agregarCompetidor(cv1);
        equipo1.agregarCompetidor(cr1);
        equipo2.agregarCompetidor(cv2);
        equipo2.agregarCompetidor(cr2);

        // Agregar equipos a competencia
        competencia.agregarEquipo(equipo1);
        competencia.agregarEquipo(equipo2);
    }

    // ── Integracion Competencia - Equipo ──

    @Test
    public void testCompetenciaTieneEquipos() {
        assertEquals(2, competencia.getEquipos().size());
    }

    @Test
    public void testCompetenciaContieneEquipo1() {
        assertTrue(competencia.getEquipos().contains(equipo1));
    }

    @Test
    public void testCompetenciaContieneEquipo2() {
        assertTrue(competencia.getEquipos().contains(equipo2));
    }

    @Test
    public void testReporteContieneNombreEquipos() {
        String reporte = competencia.generarReporte();
        assertTrue(reporte.contains("Team Colombia"));
        assertTrue(reporte.contains("Team Francia"));
    }

    @Test
    public void testReporteContieneNombreCompetidores() {
        String reporte = competencia.generarReporte();
        assertTrue(reporte.contains("Carlos"));
        assertTrue(reporte.contains("Andres"));
        assertTrue(reporte.contains("Pierre"));
        assertTrue(reporte.contains("Jean"));
    }

    // ── Integracion Equipo - Competidor ──

    @Test
    public void testEquipo1TieneDosCcompetidores() {
        assertEquals(2, equipo1.getCompetidores().size());
    }

    @Test
    public void testEquipo2TieneDosCompetidores() {
        assertEquals(2, equipo2.getCompetidores().size());
    }

    @Test
    public void testEquipo1ContieneVelocidad() {
        assertTrue(equipo1.getCompetidores().contains(cv1));
    }

    @Test
    public void testEquipo1ContieneResistencia() {
        assertTrue(equipo1.getCompetidores().contains(cr1));
    }

    @Test
    public void testDatosEquipoContieneCompetidores() {
        String datos = equipo1.obtenerDatosEquipo();
        assertTrue(datos.contains("Carlos"));
        assertTrue(datos.contains("Andres"));
    }

    // ── Integracion Competidor - ActualizarRanking ──

    @Test
    public void testActualizarRankingAfectaPuntos() {
        cv1.actualizarRanking(30);
        assertEquals(30, cv1.getPuntos());
    }

    @Test
    public void testActualizarRankingAfectaRanking() {
        int rankingInicial = cv1.getRankingMundial();
        cv1.actualizarRanking(30);
        assertTrue(cv1.getRankingMundial() < rankingInicial);
    }

    @Test
    public void testActualizarRankingVariasVeces() {
        cv1.actualizarRanking(20);
        cv1.actualizarRanking(30);
        assertEquals(50, cv1.getPuntos());
    }

    // ── Integracion Herencia ──

    @Test
    public void testCompetidorVelocidadEsCompetidor() {
        assertTrue(cv1 instanceof Competidor);
    }

    @Test
    public void testCompetidorResistenciaEsCompetidor() {
        assertTrue(cr1 instanceof Competidor);
    }

    @Test
    public void testToStringVelocidadContieneAtributosSuper() {
        String resultado = cv1.toString();
        assertTrue(resultado.contains("Carlos"));
        assertTrue(resultado.contains("Colombia"));
        assertTrue(resultado.contains("Sprint"));
    }

    @Test
    public void testToStringResistenciaContieneAtributosSuper() {
        String resultado = cr1.toString();
        assertTrue(resultado.contains("Andres"));
        assertTrue(resultado.contains("Colombia"));
        assertTrue(resultado.contains("Elite"));
    }

    // ── Integracion Sobrecarga ──

    @Test
    public void testSobrecargaVelocidadSinParametros() {
        String resultado = cv1.calcularRendimiento();
        assertTrue(resultado.contains("Carlos"));
        assertTrue(resultado.contains("75.5"));
    }

    @Test
    public void testSobrecargaVelocidadConParametros() {
        String resultado = cv1.calcularRendimiento(3, 200.0);
        assertTrue(resultado.contains("Etapa"));
    }

    @Test
    public void testSobrecargaResistenciaSinParametros() {
        String resultado = cr1.calcularRendimiento();
        assertTrue(resultado.contains("Andres"));
        assertTrue(resultado.contains("3000"));
    }

    @Test
    public void testSobrecargaResistenciaConParametros() {
        String resultado = cr1.calcularRendimiento(3, 60);
        assertTrue(resultado.contains("Total entrenado: 180 minutos"));
    }
}