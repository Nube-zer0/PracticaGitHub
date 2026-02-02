package ClasesAvanzadas;

public class ClaseB extends ClaseA{
    ClaseB(){
        System.out.println("En constructor B");
    }
    ClaseB(String mensaje){
        System.out.println(mensaje);
    }
    ClaseB(int numero){
        super(numero);
        System.out.println(numero);
    }
}
