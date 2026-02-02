package EjerciciosRepasoInterfaces;

public class Coche implements InterfazVehiculo{
    public Coche() {
    }
    public void arrancar() {
        System.out.println("Arrancando");
    }
    public void detener() {
        System.out.println("Deteniendo");
    }
    public void acelerar(int velocidad) {
        System.out.println("Acelerando, va a: " + velocidad + "Km/h");
    }
}
