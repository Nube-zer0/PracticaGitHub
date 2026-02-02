package Polimorfismo;

public interface MedioTransporte {
    default public void getImfo(){
        System.out.println("Interfaz medio de transporte");
    }
}
