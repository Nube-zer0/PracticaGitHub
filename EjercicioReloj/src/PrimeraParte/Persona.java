package PrimeraParte;

import java.time.LocalDate;

public class Persona {
    LocalDate currentDate = LocalDate.now();
    final int anyo_actual = currentDate.getYear();

    public String nombre;
    public int edad;
    public String anyo_nacimiento;

    public String obtenerAnyo(int edad) {
        String anyo;
        anyo = String.valueOf(anyo_actual-edad);
        return anyo;
    }
}
