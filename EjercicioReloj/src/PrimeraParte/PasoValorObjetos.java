package PrimeraParte;

public class PasoValorObjetos {
    public static void main(String... hazloMejor) {
        Persona p1 = new Persona();
        p1.nombre = "Elena";
        System.out.println(p1.nombre);
        transformarNombre(p1);
        System.out.println("Después de pasarle el método transformarNombre... ");
        System.out.println("El nombre es " + p1.nombre);
    }
    static void transformarNombre(Persona p) {
        p.nombre = "Sofía";
    }
}
