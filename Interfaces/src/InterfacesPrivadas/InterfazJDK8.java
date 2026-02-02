package InterfacesPrivadas;

public interface InterfazJDK8 {
    default void method1() {
        System.out.println("Empezando el método");
        System.out.println("Haciendo algo");
        System.out.println("Este es el método 1");
    }
    default void method2() {
        System.out.println("Empezando el método");
        System.out.println("Haciendo algo");
        System.out.println("Este es el método 2");
    }
}
