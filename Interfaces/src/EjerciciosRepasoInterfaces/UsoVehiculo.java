package EjerciciosRepasoInterfaces;

public class UsoVehiculo {
    public static void main(String[] args) {
        Coche coche = new Coche();
        Bicicleta bicicleta = new Bicicleta();
        bicicleta.arrancar();
        bicicleta.acelerar(30);
        bicicleta.detener();
        coche.arrancar();
        coche.acelerar(80);
        coche.detener();
    }
}
