package Polimorfismo3;

public class UsoDispositivos {
    public static void main(String[] args) {
        Telefono telefono = new Telefono();
        Computadora computadora = new Computadora();
        telefono.apagar();
        computadora.apagar();
        telefono.encender();
        computadora.encender();
    }
}
