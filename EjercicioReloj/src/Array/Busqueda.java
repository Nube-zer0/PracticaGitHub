package Array;
import java.util.Arrays;
public class Busqueda {
    public static void main(String[] args) {
        String[] Palabras ={"Raton","Arturo","Teclado","Boli"};
        String[] desorden = Arrays.copyOf(Palabras, Palabras.length);
        String[] orden = Palabras.clone();
        System.out.println(Arrays.toString(Palabras));
        java.util.Arrays.sort(Palabras);
        System.out.println(Arrays.toString(Palabras));
        int posicion = java.util.Arrays.binarySearch(Palabras, "Boli");
        if(posicion<0){
            System.out.println("No existe la palabra en la lista.");
        }
        else{
            System.out.println("La palabra en la lista es: "+posicion);
        }
        System.out.println(Arrays.toString(desorden));
        System.out.println(Arrays.toString(Palabras));
        System.out.println(Arrays.toString(orden));
    }
}