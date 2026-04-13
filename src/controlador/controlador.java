package controlador;

import modelo.Competencia;
import modelo.Equipo;
import modelo.Competidor;
import modelo.CompetidorVelocidad;
import modelo.CompetidorResistencia;

public class controlador {
    
    private Competencia competencia;

    public controlador(String nombreEvento) {
        this.competencia = new Competencia(nombreEvento);
    }

    public void agregarEquipo(String nombre, String pais) {
        Equipo equipo = new Equipo(nombre, pais);
        competencia.agregarEquipo(equipo);
    }

    public void agregarCompetidorVelocidad(String nombreEquipo, String nombre, int edad, 
                                            String pais, int rankingMundial, double estatura, 
                                            double peso, String especialidad, 
                                            double velocidadMaxima, int numeroCarreras) {
        for (Equipo e : competencia.getEquipos()) {
            if (e.getNombre().equals(nombreEquipo)) {
                CompetidorVelocidad cv = new CompetidorVelocidad(
                    nombre, edad, pais, rankingMundial, 
                    estatura, peso, especialidad, velocidadMaxima, numeroCarreras
                );
                e.agregarCompetidor(cv);
            }
        }
    }

    public void agregarCompetidorResistencia(String nombreEquipo, String nombre, int edad, 
                                              String pais, int rankingMundial, double estatura, 
                                              double peso, int distanciaRecorrida, 
                                              int tiempoEntrenamiento, String categoria) {
        for (Equipo e : competencia.getEquipos()) {
            if (e.getNombre().equals(nombreEquipo)) {
                CompetidorResistencia cr = new CompetidorResistencia(
                    nombre, edad, pais, rankingMundial, 
                    estatura, peso, distanciaRecorrida, tiempoEntrenamiento, categoria
                );
                e.agregarCompetidor(cr);
            }
        }
    }

    public void actualizarRankingCompetidor(String nombreCompetidor, int puntosObtenidos) {
        for (Equipo e : competencia.getEquipos()) {
            for (Competidor c : e.getCompetidores()) {
                if (c.getNombre().equals(nombreCompetidor)) {
                    c.actualizarRanking(puntosObtenidos);
                }
            }
        }
    }

    public String obtenerReporte() {
        return competencia.generarReporte();
    }

    public String obtenerRendimientoCompetidor(String nombreCompetidor) {
        for (Equipo e : competencia.getEquipos()) {
            for (Competidor c : e.getCompetidores()) {
                if (c.getNombre().equals(nombreCompetidor)) {
                    return c.calcularRendimiento();
                }
            }
        }
        return "Competidor no encontrado";
    }

    public Competencia getCompetencia() {
        return competencia;
    }
}