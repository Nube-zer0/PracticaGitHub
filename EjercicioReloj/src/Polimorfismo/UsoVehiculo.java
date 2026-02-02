package Polimorfismo;

public class UsoVehiculo {
    public static void main(String[] args) {
        Moto moto = new Moto();
        moto.conducir();
        Coche coche = new Coche();
        coche.conducir();
    }
}
