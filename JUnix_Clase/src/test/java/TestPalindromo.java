import org.junit.Test;
import org.junit.jupiter.api.Assertions;

public class TestPalindromo {
    @Test
    public void testPalindromo() {
        Palindromo pal = new Palindromo();

        Assertions.assertTrue(pal.palindromo("ana"), "No es palindromo");
        Assertions.assertTrue(pal.palindromo("reconocer"), "No es palindromo");
        Assertions.assertFalse(pal.palindromo("hola"), "No es palindromo");
        Assertions.assertTrue(pal.palindromo("oso"), "No es palindromo");
    }
}
