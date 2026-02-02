package Array;

public class Arrays {
    public static void main(String[] args) {
        int [] lista = new int[5];
        lista[0]=4;
        lista[1]=6;
        lista[2]=8;
        lista[3]=9;
        lista[4]=10;

        System.out.println(lista[0]);
        System.out.println(lista[1]);
        System.out.println(lista[2]);
        System.out.println(lista[3]);
        System.out.println(lista[4]);

        for (int i = 0; i < lista.length; i++){
            System.out.println(lista[i]);
        }
    }
}
