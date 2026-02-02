package PrimeraParte;

public class FactorialRecursivo {
    public static long factorialRecursivo(long numero){
        if (numero <= 1)
            return 1;
        return numero * factorialRecursivo(numero - 1);
    }
    public static void main(String[] args) {
        System.out.print("El factorial de 5 es " + factorialRecursivo(5));
    }
}
