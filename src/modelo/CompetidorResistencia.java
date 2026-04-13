package modelo;

public class CompetidorResistencia extends Competidor {
    private int distanciaRecorrida;
    private int tiempoEntrenamiento;
    private String categoria;

    public CompetidorResistencia(String nombre, int edad, String pais, int rankingMundial, 
                                  double estatura, double peso, int distanciaRecorrida, 
                                  int tiempoEntrenamiento, String categoria) {
        super(nombre, edad, pais, rankingMundial, estatura, peso);
        this.distanciaRecorrida = distanciaRecorrida;
        this.tiempoEntrenamiento = tiempoEntrenamiento;
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return super.toString() + "\nDistancia Recorrida: " + distanciaRecorrida + 
               "\nTiempo Entrenamiento: " + tiempoEntrenamiento + 
               "\nCategoria: " + categoria;
    }

    @Override
    public String calcularRendimiento() {
        return "Resistencia " + nombre + " - Distancia: " + distanciaRecorrida + " km";
    }

    public String calcularRendimiento(int sesiones, int minutosPorSesion) {
        String resultado = "";
        int totalMinutos = sesiones * minutosPorSesion;
        for (int i = 1; i <= sesiones; i++) {
            if (minutosPorSesion > tiempoEntrenamiento) {
                resultado += "Sesion " + i + ": Excede tiempo de entrenamiento\n";
            } else {
                resultado += "Sesion " + i + ": Dentro del tiempo optimo\n";
            }
        }
        resultado += "Total entrenado: " + totalMinutos + " minutos";
        return resultado;
    }

    public int getDistanciaRecorrida() { return distanciaRecorrida; }
    public void setDistanciaRecorrida(int distanciaRecorrida) { this.distanciaRecorrida = distanciaRecorrida; }
    public int getTiempoEntrenamiento() { return tiempoEntrenamiento; }
    public void setTiempoEntrenamiento(int tiempoEntrenamiento) { this.tiempoEntrenamiento = tiempoEntrenamiento; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}