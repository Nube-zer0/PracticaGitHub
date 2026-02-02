import org.junit.Test;
import org.junit.jupiter.api.Assertions;

public class Test_Calculadora {
    @Test
    public void testSumar(){
        Calculadora cal = new Calculadora();

        Assertions.assertEquals(cal.sumar(1,2), 3);
        Assertions.assertInstanceOf(Integer.class, cal.sumar(2,3));
        Assertions.assertTrue(cal.sumar(1,2)<5);
        Assertions.assertInstanceOf(Integer.class, cal.sumar(2,3));
    }
    @Test
    public void testRestar(){
        Calculadora cal = new Calculadora();

        Assertions.assertEquals(cal.restar(1,2), -1);
        Assertions.assertInstanceOf(Integer.class, cal.restar(2,3));
        Assertions.assertTrue(cal.restar(1,2)<5);
        Assertions.assertInstanceOf(Integer.class, cal.restar(2,3));
    }
    @Test
    public void testMultiplicar(){
        Calculadora cal = new Calculadora();

        Assertions.assertEquals(cal.multiplicar(1,2), 2);
        Assertions.assertInstanceOf(Integer.class, cal.multiplicar(2,3));
        Assertions.assertTrue(cal.multiplicar(1,2)<5);
        Assertions.assertInstanceOf(Integer.class, cal.multiplicar(2,3));
    }
    @Test
    public void testDividir(){
        Calculadora cal = new Calculadora();

        Assertions.assertEquals(cal.dividir(6,2), 3);
        Assertions.assertInstanceOf(Integer.class, cal.dividir(2,3));
        Assertions.assertTrue(cal.dividir(1,2)<5);
        Assertions.assertInstanceOf(Integer.class, cal.dividir(2,3));
    }


}
