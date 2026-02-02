package ExcepcionePractica.Ejercicio1;

public class Cuenta {
    String titular;
    int NdeCuenta;
    double cantidad;

    public Cuenta(String titular, int NdeCuenta, double cantidad) {
        this.titular = titular;
        this.NdeCuenta = NdeCuenta;
        this.cantidad = cantidad;
    }

    public Cuenta(String titular, double cantidad) {
        this.titular = titular;
        this.cantidad = cantidad;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public int getNdeCuenta() {
        return NdeCuenta;
    }

    public void setNdeCuenta(int ndeCuenta) {
        NdeCuenta = ndeCuenta;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public String toString() {
        return "La cuenta con numero: "+NdeCuenta+" tiene como titular a " +titular+" con un \n" +
                "saldo disponible de "+Math.round(cantidad * 100.0) / 100.0+" euros";
    }
    public void ingresar(double cantidad) {
        if (this.cantidad <= 0) {
            System.out.println(CantidadIncorrecta.class);
        }else {
           this.cantidad += cantidad;
            System.out.println("Se han ingresado correctamente los "+cantidad+"€");
        }
    }
    public void retirar(double cantidad) {
        if (this.cantidad < cantidad) {
            System.out.println(CantidadIncorrecta.class);
        } else  {
            this.cantidad -= cantidad;
            System.out.println("Se han retirado correctamente los "+cantidad+"€");
        }
    }
}
