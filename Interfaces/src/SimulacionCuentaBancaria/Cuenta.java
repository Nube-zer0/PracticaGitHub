package SimulacionCuentaBancaria;

public abstract class Cuenta {
    public String titular;
    public double saldo;
    int numeroCuenta;
    int intereses;

    public Cuenta(double saldo, String titular) {
        this.saldo = saldo;
        this.titular = titular;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public int getIntereses() {
        return intereses;
    }

    public void setIntereses(int intereses) {
        this.intereses = intereses;
    }

    //Sin terminar
    public void simularRetiradasDinero(int numOperaciones){
        for (int i = 0; i < numOperaciones; i++) {
            if (saldo > 0) {
                System.out.println("Te queda de saldo: " + saldo);
                double numAleatorio = Math.random() * 100;
                if(numAleatorio > saldo){
                    do {
                        numAleatorio = numAleatorio / 2;
                    }while (numAleatorio > saldo); {}
                }
                else  { System.out.println("Puedes retirar de tu cuenta: " + saldo); }
            }
        }
    }

    public final void mostrarInfo(){
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
        System.out.println("Numero de cuenta: " + numeroCuenta);
    }
}
