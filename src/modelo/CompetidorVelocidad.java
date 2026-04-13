package modelo;

public class CompetidorVelocidad extends Competidor {
    private String especialidad;
    private double velocidadMaxima;
    private int numeroCarreras;

    public CompetidorVelocidad(String nombre, int edad, String pais, int rankingMundial, 
                                double estatura, double peso, String especialidad, 
                                double velocidadMaxima, int numeroCarreras) {
        super(nombre, edad, pais, rankingMundial, estatura, peso);
        this.especialidad = especialidad;
        this.velocidadMaxima = velocidadMaxima;
        this.numeroCarreras = numeroCarreras;
    }

    @Override
    public String toString() {
        return super.toString() + "\nEspecialidad: " + especialidad + 
               "\nVelocidad Maxima: " + velocidadMaxima + 
               "\nNumero de Carreras: " + numeroCarreras;
    }

    @Override
    public String calcularRendimiento() {
        return "Velocista " + nombre + " - Vel. Max: " + velocidadMaxima + " km/h";
    }

    @Override
    public String calcularRendimiento(int etapas, double distancia) {
        String resultado = "";
        for (int i = 1; i <= etapas; i++) {
            if (distancia / i > velocidadMaxima) {
                resultado += "Etapa " + i + ": Por encima de su velocidad maxima\n";
            } else {
                resultado += "Etapa " + i + ": Dentro de su capacidad\n";
            }
        }
        return resultado;
    }

    public String getEspecialidad() { return especialidad; }
    public void setEspecialidad(String especialidad) { this.especialidad = especialidad; }
    public double getVelocidadMaxima() { return velocidadMaxima; }
    public void setVelocidadMaxima(double velocidadMaxima) { this.velocidadMaxima = velocidadMaxima; }
    public int getNumeroCarreras() { return numeroCarreras; }
    public void setNumeroCarreras(int numeroCarreras) { this.numeroCarreras = numeroCarreras; }
}