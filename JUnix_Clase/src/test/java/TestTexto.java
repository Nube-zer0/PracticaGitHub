import org.junit.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TestTexto {
    Texto texto = new Texto();

    @Test
    public void Texto() {
        assertEquals(texto.Vocales("hola"), 2, "La cuenta no es correcta");

        assertEquals(texto.Vocales("murcielago"), 5, "La cuenta no es correcta");

        assertEquals(texto.Vocales("bbb"), 0, "La cuenta no es correcta");

        assertEquals(texto.Vocales(""), 0, "La cuenta no es correcta");

    }
}
