package EjerciciosRepasoInterfaces;

public class UsoCalculadora {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();

        System.out.println(calculadora.sumar(1, 1));
        System.out.println(calculadora.restar(2, 2));
        System.out.println(calculadora.multiplicar(2, 2));
        System.out.println(calculadora.dividir(3, 3));
    }
}
