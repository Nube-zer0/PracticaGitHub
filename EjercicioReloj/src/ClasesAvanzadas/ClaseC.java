package ClasesAvanzadas;

public class ClaseC extends ClaseB {
    ClaseC(){
        System.out.println("En constructor C");
    }
    ClaseC(String mensaje){
        System.out.println(mensaje);
    }
    ClaseC(int numero){
        super(numero);
        System.out.println(numero);
    }
}
