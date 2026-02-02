package Polimorfismo2;

public class Rectangulo extends Figuras{
    double base;
    double altura;
    Rectangulo(double base, double altura){
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return Math.pow(base,2)*altura;
    }
}
