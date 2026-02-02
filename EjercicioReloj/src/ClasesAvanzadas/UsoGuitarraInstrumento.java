package ClasesAvanzadas;

public class UsoGuitarraInstrumento {
    public static void main(String[] args) {
        Instrumento i1 =new Instrumento() {
            @Override
            public void tocar() {}
        };
        Guitarra guitarra = new Guitarra();
        guitarra.tocar();
    }
}
