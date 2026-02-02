package Final1;

public final class Dolar extends  Moneda{
    public Dolar(String nombre) {
        super(nombre);
    }
    String nombre = "Dolares";
    double convertirAEuros(double cantidad){
        return cantidad*0.91;
    }

    @Override
    public void mostrarNombre() {
        System.out.println("Monedas: " + nombre);
    }
}
