public class Palindromo {
    public boolean palindromo(String texto) {
        String palabra = "";

        for (int i = texto.length() - 1; i >= 0; i--) {
            palabra +=  texto.charAt(i);
        }

        return texto.equals(palabra);
    }
}
