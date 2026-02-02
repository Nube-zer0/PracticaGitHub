package InterfacesPrivadas;

public interface InterfazJDK9 {
    default void method1() {
        printLines();
        System.out.println("Este es el método 1");
    }
    default void method2() {
        printLines();
        System.out.println("Este es el método 2");
    }
        private void printLines() {
        System.out.println("Esmpezando el método");
        System.out.println("Haciendo algo");
        }
}
