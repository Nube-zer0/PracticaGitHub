package EjerciciosRepasoInterfaces;

public class Cuadrado implements FiguraGeometrica {
    int lado;

    public Cuadrado(int lado) {
        this.lado = lado;
    }

    public double calcularArea(){
        return (double)lado*lado;
    }
    public double calcularPerimetro(){
        return (double)lado+lado+lado+lado;
    }
}
