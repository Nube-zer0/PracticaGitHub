public class Texto {
    public int Vocales (String valor) {
        int vocales = 0;
        for (int i = 0; i < valor.length(); i++) {
            if (valor.charAt(i) == 'a' || valor.charAt(i) == 'e' || valor.charAt(i) == 'i' || valor.charAt(i) == 'o'  || valor.charAt(i) == 'u') {
                vocales++;
            }
        }
        return vocales;
    }
}
