public class bait {
    public static void main(String[] args) {

        String nombre="Jorge";
        String apellido="Mateo";
        System.out.println("Tu nombre en mayusculas es: " + nombre.toUpperCase());
        System.out.println("Tu nombre y apellido es: " + nombre.concat(" " +apellido));
        System.out.println("El nombre empieza por: " + nombre.charAt(0));
        System.out.println("El apellido empieza por: " + apellido.charAt(0));
    }
}
