package modelo;

public class Competidor {
    protected String nombre;
    protected int edad;
    protected String pais;
    protected int rankingMundial;
    protected double estatura;
    protected double peso;
    protected int puntos;

    public Competidor(String nombre, int edad, String pais, int rankingMundial, double estatura, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.pais = pais;
        this.rankingMundial = rankingMundial;
        this.estatura = estatura;
        this.peso = peso;
        this.puntos = 0;
    }

    public void actualizarRanking(int puntosObtenidos) {
        this.puntos += puntosObtenidos;
        this.rankingMundial = rankingMundial - (puntosObtenidos / 10);
    }

    public String calcularRendimiento() {
        return "Rendimiento base de " + nombre + " - Puntos: " + puntos;
    }

    public String calcularRendimiento(int etapas, double distancia) {
        double promedio = distancia / etapas;
        return "Rendimiento de " + nombre + " en " + etapas + 
               " etapas - Promedio por etapa: " + promedio + " km";
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + "\nEdad: " + edad + 
               "\nPais: " + pais + "\nRanking: " + rankingMundial + 
               "\nEstatura: " + estatura + "\nPeso: " + peso + 
               "\nPuntos: " + puntos;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public int getRankingMundial() { return rankingMundial; }
    public void setRankingMundial(int rankingMundial) { this.rankingMundial = rankingMundial; }
    public double getEstatura() { return estatura; }
    public void setEstatura(double estatura) { this.estatura = estatura; }
    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }
    public int getPuntos() { return puntos; }
    public void setPuntos(int puntos) { this.puntos = puntos; }
}