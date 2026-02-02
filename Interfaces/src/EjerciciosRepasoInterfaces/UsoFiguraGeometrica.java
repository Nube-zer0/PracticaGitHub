package EjerciciosRepasoInterfaces;

public class UsoFiguraGeometrica {
    public static void main(String[] args) {
        Cuadrado cuadrado = new Cuadrado(5);
        Circulo ciculo = new Circulo(3);
        System.out.println("Area del cuadrado: " + cuadrado.calcularArea());
        System.out.println("Perímetro del cuadrado: " + cuadrado.calcularPerimetro());
        System.out.println("Area del circulo: " + cuadrado.calcularArea());
        System.out.println("Perímetro del circulo: " + cuadrado.calcularPerimetro());
    }
}
