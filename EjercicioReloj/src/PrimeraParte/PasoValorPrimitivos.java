package PrimeraParte;

public class PasoValorPrimitivos {
    public static void main(String[] args) {
        int edadSofia = 25;
        cambiarEdadSofia(edadSofia);
        System.out.println("La edad de sofia es " + edadSofia);
    }

    private static void cambiarEdadSofia(int edad) {
        edad = 37;
    }
}
