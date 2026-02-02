package Repaso;

public class Coches {

    //Variables
    private String[] usos = {"Nuevo", "Semi-nuevo", "Usado"};
    private int uso;
    private String NumBastidor;
    String Marca;
    String Modelo;
    double precio;
    int velocidad;

    //Constructor
    public Coches(String modelo, String marca, int uso, String numBastidor, double precio, int velocidad) {
        Modelo = modelo;
        Marca = marca;
        NumBastidor = numBastidor;
        this.uso = uso;
        this.precio = precio;
        this.velocidad = velocidad;
    }

    //Getters
    public String getUso() {
        return usos[uso];
    }

    public String getNumBastidor() {
        return NumBastidor;
    }

    public String getMarca() {
        return Marca;
    }

    public String getModelo() {
        return Modelo;
    }

    public double getPrecio() {
        return precio;
    }

    public int getVelocidad() {
        return velocidad;
    }

    //Setters
    public void setNumBastidor(String numBastidor) {
        NumBastidor = numBastidor;
    }

    public void setMarca(String marca) {
        Marca = marca;
    }

    public void setModelo(String modelo) {
        Modelo = modelo;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }

    public boolean setUso(int uso) {
        if (uso >= 0 && uso < usos.length) {
            this.uso = uso;
            return true;
        }
        return false;
    }

    //Sobreescribir
    @Override
    public String toString() {
        return "Coche: Marca--"+Marca+" Modelo--"+Modelo+" Número de Bastidor--"+NumBastidor+" Precio--"+precio+"€"+" Velocidad--"+velocidad+"Km/h"+" Uso--"+usos[uso];
    }
}