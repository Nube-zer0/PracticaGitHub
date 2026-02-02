package Polimorfismo2;

public class UsoFiguras {
    public static void main(String[] args) {
        Circulo circulo = new Circulo(5);
        Rectangulo rectangulo = new Rectangulo(5,10);

        System.out.println("Area: "+circulo.calcularArea());
        System.out.println("Area: "+rectangulo.calcularArea());
        circulo.mostrar();
        rectangulo.mostrar();
    }
}
