package ClasesAvanzadas;

public class UsoAmbas {
    public static void main(String[] args) {
        Universidad u = new Universidad("URJC");
        Alumnos alu = new Alumnos("Sonia");
        System.out.println(alu.getNombre()+" es alumn@ de la universidad "+u.getNombre());
    }
}
