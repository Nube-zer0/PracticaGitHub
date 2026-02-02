package Polimorfismo2;

public class Circulo extends Figuras{
    double radio;
    Circulo(double radio){
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI*Math.pow(radio,2);
    }
}
