package Polimorfismo;

public abstract class Vehiculo {
    String marca;
    public abstract void conducir();
    public void frenar(){
        System.out.println("Frenando");
    };
}
