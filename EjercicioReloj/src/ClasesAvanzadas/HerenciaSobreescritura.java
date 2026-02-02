package ClasesAvanzadas;

public class HerenciaSobreescritura {
    public static void main(String[] args) {
        C objeto = new C();
        System.out.println("Acceso desde el exterior");
        System.out.println("Campo de c2 de c "+objeto.c2);
        System.out.println("Campo de c1 de c "+objeto.c1);
        System.out.println("Campo de c1 de b "+((B)objeto).c1);
        System.out.println("Campo de c1 de a "+((A)objeto).c1);
        objeto.verCampoSubclase();
    }
}
