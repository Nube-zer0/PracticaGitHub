package Array;

public class PasoValorPrimitivo {
    public static void main(String[] args) {
        Persona persona1 = new  Persona();
        persona1.nombre = "Elena";
        int edadSofia=25;
        cambiarEdadSofia(edadSofia);
        System.out.println("Edad Sofia: "+edadSofia);
    }

    public static void cambiarEdadSofia(int edadSofia){
        edadSofia=27;
    }

}
