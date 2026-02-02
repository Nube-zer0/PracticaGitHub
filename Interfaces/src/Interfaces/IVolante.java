package Interfaces;

public interface IVolante {
    public void girar();
    default public void imprimirUbicacion(){
        System.out.println("Implementación por defecto volante");
    }
    public static void resumirMetodoInterfazVolante(){
        System.out.println("Método girar y método imprimirUbicación");
    }
}
