package InterfacesPrivadas;

public class ClaseJDK8 implements InterfazJDK9{

    public static void main(String[] args) {
        System.out.println("Hacer uso de una interfaz");
        ClaseJDK8 obj = new ClaseJDK8();
        obj.method1();
        System.out.println("*************************");
        obj.method2();
    }
}
