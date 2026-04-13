package vista;

import controlador.controlador;

public class Taller2Punto1 {
    public static void main(String[] args) {

        controlador controlador = new controlador("Mundial de Ciclismo Cali 2024");

        // Agregar equipos
        controlador.agregarEquipo("Team Colombia", "Colombia");
        controlador.agregarEquipo("Team Francia", "Francia");

        // Agregar competidores equipo 1
        controlador.agregarCompetidorVelocidad("Team Colombia", "Carlos Ramirez", 25, "Colombia", 5, 1.75, 68.0, "Sprint", 75.5, 10);
        controlador.agregarCompetidorResistencia("Team Colombia", "Andres Torres", 28, "Colombia", 8, 1.80, 72.0, 3000, 120, "Elite");

        // Agregar competidores equipo 2
        controlador.agregarCompetidorVelocidad("Team Francia", "Pierre Dupont", 23, "Francia", 3, 1.78, 70.0, "Keirin", 82.3, 15);
        controlador.agregarCompetidorResistencia("Team Francia", "Jean Martin", 30, "Francia", 2, 1.82, 74.0, 4500, 150, "Elite");

        // Mostrar reporte
        System.out.println("===== REPORTE GENERAL =====");
        System.out.println(controlador.obtenerReporte());

        // Obtener rendimiento
        System.out.println("===== RENDIMIENTO =====");
        System.out.println(controlador.obtenerRendimientoCompetidor("Carlos Ramirez"));
        System.out.println(controlador.obtenerRendimientoCompetidor("Andres Torres"));

        // Actualizar ranking
        System.out.println("===== ACTUALIZACION RANKING =====");
        controlador.actualizarRankingCompetidor("Carlos Ramirez", 50);
        System.out.println(controlador.obtenerReporte());
    }
}