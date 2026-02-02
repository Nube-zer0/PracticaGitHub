package Final1;

public class UsoMoneda {
    public static void main(String[] args) {
        Euro euro = new Euro("Euro");
        Dolar dolar = new Dolar("Dolar");
        dolar.mostrarNombre();
        euro.mostrarNombre();
        System.out.println(euro.convertirADolar(10));
        System.out.println(dolar.convertirAEuros(10));
    }
}
