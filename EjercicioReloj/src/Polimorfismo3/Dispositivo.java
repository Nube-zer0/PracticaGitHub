package Polimorfismo3;

public abstract class Dispositivo {
    String nombre;
    public abstract void encender();
    public void apagar(){
        System.out.println("Dispositivo apagado");
    };
}