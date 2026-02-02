package Final1;

public final class Euro extends Moneda {
    String nombre = "Euros";

    public Euro(String nombre) {
        super(nombre);
    }


    double convertirADolar(double cantidad) {
        return cantidad * 1.10;
    }
    @Override
    public void mostrarNombre() {
        System.out.println("Monedas: " + nombre);
    }

}
