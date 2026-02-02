package EjerciciosRepasoInterfaces;

public class Bicicleta implements InterfazVehiculo{
    public Bicicleta() {
    }
    public void arrancar() {
        System.out.println("Arrancando la bicicleta");
    }
    public void detener() {
        System.out.println("Deteniendo la bicicleta");
    }
    public void acelerar(int velocidad) {
        System.out.println("Acelerando la bicicleta, va a: " + velocidad + "Km/h");
    }
}
