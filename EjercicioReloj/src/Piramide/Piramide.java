package Piramide;

import java.util.Scanner;

public class Piramide {
    public static void main(String[] args) {
        piramideAsteriscos(5);
    }
    public static void piramideAsteriscos(int n){
        Scanner sc = new Scanner(System.in);
        System.out.println(" ".repeat(n)+"*");

    }
}