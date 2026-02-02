package ClasesAvanzadas;

public class C extends B {
    char c1= 'a';
    void verCampoSubclase(){
        System.out.println("Acceso desde la clase C");
        System.out.println("Campo de c2 de c "+c2);
        System.out.println("Campo de c1 de c "+c1);
        System.out.println("Campo de c1 de c "+this.c1);
        System.out.println("Campo de c1 de b "+super.c1);
        System.out.println("Campo de c1 de b "+((B)this).c1);
        System.out.println("Campo de c1 de a "+((A)this).c1);
    }
}
