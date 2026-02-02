package Saludar;
import java.util.Scanner;
public class MenuSaludos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Saludos saludo = new Saludos();

        int entrada;
        boolean status = true;
        while(status){

            System.out.println("Esto es un menú para saludar en varios idiomas, elije uno: ");
            System.out.println("1. Inglés");
            System.out.println("2. Francés");
            System.out.println("3. Español");
            System.out.println("4. Salir");

            entrada = sc.nextInt();

            if(entrada==1){
                System.out.println(saludo.ingles());
                status = false;
            }
            if(entrada==2){
                System.out.println(saludo.frances());
                status = false;
            }
            if(entrada==3){
                System.out.println(saludo.espanyol());
                status = false;
            }
            if(entrada==4){
                System.out.println("Has salido del menú.");
                status = false;
            }
        }
    }
}
