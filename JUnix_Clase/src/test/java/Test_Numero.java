import org.junit.Test;
import org.junit.jupiter.api.Assertions;

public class Test_Numero {
    @Test
    public void Test_Numero() {
        Numero num = new Numero();
        Assertions.assertTrue(num.esPar(4), "El número no es par");
        Assertions.assertTrue(num.esPar(0), "El número no es par");
        Assertions.assertFalse(num.esPar(7), "El número no es par");
        Assertions.assertTrue(num.esPar(2), "El número no es par");
    }
}
