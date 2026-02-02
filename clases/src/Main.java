import java.util.Scanner;

/**
 * @author JorgeMateoC
 * @version 1.0
 */
public  class Main {
    public static void main(String[] args) {
        Integer a=6;
        Integer b=7;
        int c=8;
        int t=7;
        int tlf;
        int h=1;
        int y=2;
            System.out.println("a vale:" +a);
            System.out.println("b vale:" +b);
            System.out.println("c vale:" +c);
            System.out.println(a.toString()+2);
            System.out.println("mateo"+2);
            System.out.println(a.equals(b));
            System.out.println(a.compareTo(b));
            a=b;
            System.out.println(+b.floatValue());
            System.out.println("a vale:" +a);
            System.out.println("b vale:" +b);
            System.out.println("c vale:" +c);
            Scanner sc=new Scanner(System.in);
            System.out.print("Dime tu telefono: ");
            tlf = sc.nextInt();
            System.out.println("Tu telefono es: " +tlf+"\b\b"+"**");
            System.out.println("Mi nombre es: \\\\Arturo Rodríguez Añez\\\\");//Soy un comentario
            System.out.println(h*y);
            System.out.println(h+b);
            System.out.println("La suma es de H y Y: "+ h+y);
            t++;
            System.out.println(t);
            System.out.println(t++);
            System.out.println(t);
            Integer i=5;
            System.out.println(i instanceof Integer);
            System.out.println(5<<1);
            System.out.println(5<<2);
            System.out.println(7&2);
            System.out.println(7|2);
            System.out.println(7^3);
            System.out.println(~4);
            System.out.println(~5);
            System.out.println(t=t+4);
            System.out.println(t+=4);
    }
}