package Interfaces;

public class Coches implements IPito, IVolante {
    public void Pitar() {
        System.out.println("Pitando, pitando");
    }
    public void girar() {
        System.out.println("Girando, girando");
    }
}
