package ExcepcionePractica.Ejercicio1;

public class UsoCuenta {
    public static void main(String[] args) {
        Cuenta cuenta = new Cuenta("Jorge", 12345, 1000.32);
        System.out.println(cuenta);
        cuenta.ingresar(1000);
        cuenta.retirar(100);
        System.out.println(cuenta);
    }
}
