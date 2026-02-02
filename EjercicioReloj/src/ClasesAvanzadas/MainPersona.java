package ClasesAvanzadas;

public class MainPersona {
    public static void main(String[] args) {
        Persona padre = new Persona();
        Persona hijo1 = new Persona(null, "Javier", "Fernandez");
        Persona hijo2 = new Persona(null, "Maria", "Fernandez");

        Persona hijo = new Persona(padre, "Arturo", "Fernandez");
        Persona nieto = new Persona(padre, "Nico", "Fernandez");

        System.out.println(nieto.getNombre() + " " + nieto.getApellido() + " es hijo de " + nieto.getPadre().getApellido());

    }
}
